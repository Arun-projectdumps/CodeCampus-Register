package com.example.registration.service;

import com.example.registration.dto.DsaDashboardResponse;
import com.example.registration.dto.DsaLeaderboardEntry;
import com.example.registration.dto.StudentRegistrationRequest;
import com.example.registration.exception.DuplicateEmailException;
import com.example.registration.model.DsaTopic;
import com.example.registration.model.Student;
import com.example.registration.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class StudentService {

    private static final DsaTopic DEFAULT_DSA_TOPIC = DsaTopic.ARRAYS;

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student registerStudent(StudentRegistrationRequest request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (studentRepository.emailExists(normalizedEmail)) {
            throw new DuplicateEmailException("email already exists: " + normalizedEmail);
        }

        DsaTopic favoriteDsaTopic = request.getFavoriteDsaTopic() == null
                ? DEFAULT_DSA_TOPIC
                : request.getFavoriteDsaTopic();
        int problemsSolved = request.getProblemsSolved() == null ? 0 : request.getProblemsSolved();

        Student newStudent = new Student(
                null,
                request.getName().trim(),
                request.getDob(),
                request.getGender(),
                request.getCourse().trim(),
                normalizedEmail,
                favoriteDsaTopic,
                problemsSolved
        );
        return studentRepository.save(newStudent);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Student::getId).reversed())
                .toList();
    }

    public DsaDashboardResponse getDsaDashboard() {
        List<Student> students = getAllStudents();
        int totalProblemsSolved = students.stream()
                .mapToInt(Student::getProblemsSolved)
                .sum();
        double averageProblemsSolved = students.isEmpty()
                ? 0.0
                : Math.round((totalProblemsSolved * 10.0) / students.size()) / 10.0;

        Map<String, Long> topicDistribution = new LinkedHashMap<>();
        for (DsaTopic topic : DsaTopic.values()) {
            long count = students.stream()
                    .filter(student -> student.getFavoriteDsaTopic() == topic)
                    .count();
            topicDistribution.put(topic.name(), count);
        }

        String mostPopularTopic = students.isEmpty()
                ? "N/A"
                : topicDistribution.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");

        List<DsaLeaderboardEntry> topProblemSolvers = students.stream()
                .sorted(Comparator.comparingInt(Student::getProblemsSolved).reversed()
                        .thenComparing(Student::getName))
                .limit(5)
                .map(student -> new DsaLeaderboardEntry(
                        student.getName(),
                        student.getCourse(),
                        student.getFavoriteDsaTopic(),
                        student.getProblemsSolved()
                ))
                .toList();

        return new DsaDashboardResponse(
                students.size(),
                totalProblemsSolved,
                averageProblemsSolved,
                mostPopularTopic,
                topicDistribution,
                topProblemSolvers
        );
    }
}
