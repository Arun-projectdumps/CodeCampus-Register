package com.example.registration.repository;

import com.example.registration.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {

    private final Map<Long, Student> studentStore = new ConcurrentHashMap<>();
    private final Map<String, Long> emailIndex = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public boolean emailExists(String email) {
        return emailIndex.containsKey(email.toLowerCase());
    }

    public Student save(Student student) {
        Long id = sequence.incrementAndGet();
        Student toSave = new Student(
                id,
                student.getName(),
                student.getDob(),
                student.getGender(),
                student.getCourse(),
                student.getEmail().toLowerCase(),
                student.getFavoriteDsaTopic(),
                student.getProblemsSolved()
        );
        studentStore.put(id, toSave);
        emailIndex.put(toSave.getEmail(), id);
        return toSave;
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(studentStore.get(id));
    }

    public List<Student> findAll() {
        return new ArrayList<>(studentStore.values());
    }
}
