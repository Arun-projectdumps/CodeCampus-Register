const endpoints = {
    students: "/api/students",
    dashboard: "/api/students/dsa-dashboard"
};

const sampleStudents = [
    {
        name: "Aarav Mehta",
        email: "aarav.mehta@example.com",
        dob: "2004-07-18",
        gender: "MALE",
        course: "B.Tech CSE",
        favoriteDsaTopic: "GRAPHS",
        problemsSolved: 48
    },
    {
        name: "Ishita Nair",
        email: "ishita.nair@example.com",
        dob: "2005-02-09",
        gender: "FEMALE",
        course: "BCA",
        favoriteDsaTopic: "DYNAMIC_PROGRAMMING",
        problemsSolved: 63
    },
    {
        name: "Rohan Verma",
        email: "rohan.verma@example.com",
        dob: "2003-11-24",
        gender: "MALE",
        course: "B.Tech IT",
        favoriteDsaTopic: "TREES",
        problemsSolved: 31
    }
];

const form = document.getElementById("studentForm");
const requestPreview = document.getElementById("requestPreview");
const responsePreview = document.getElementById("responsePreview");
const studentTableBody = document.getElementById("studentTableBody");
const leaderboardList = document.getElementById("leaderboardList");
const topicDistribution = document.getElementById("topicDistribution");
const statusChip = document.getElementById("statusChip");
const studentCount = document.getElementById("studentCount");
const problemCount = document.getElementById("problemCount");
const averageSolved = document.getElementById("averageSolved");
const topTopic = document.getElementById("topTopic");
const refreshButton = document.getElementById("refreshButton");
const loadSampleButton = document.getElementById("loadSampleButton");
const resetButton = document.getElementById("resetButton");

document.addEventListener("DOMContentLoaded", () => {
    form.addEventListener("submit", handleSubmit);
    refreshButton.addEventListener("click", refreshAll);
    loadSampleButton.addEventListener("click", loadSampleStudent);
    resetButton.addEventListener("click", resetForm);
    refreshAll();
});

async function handleSubmit(event) {
    event.preventDefault();
    const fields = form.elements;

    const payload = {
        name: fields.name.value.trim(),
        email: fields.email.value.trim(),
        dob: fields.dob.value,
        gender: fields.gender.value,
        course: fields.course.value.trim(),
        favoriteDsaTopic: fields.favoriteDsaTopic.value,
        problemsSolved: Number(fields.problemsSolved.value)
    };

    requestPreview.textContent = JSON.stringify(payload, null, 2);
    setStatus("Submitting...", "");

    try {
        const data = await requestJson(endpoints.students, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        });

        responsePreview.textContent = JSON.stringify(data, null, 2);
        setStatus("Registration stored", "success");
        resetForm();
        await refreshAll();
    } catch (error) {
        responsePreview.textContent = JSON.stringify(error.body ?? { message: error.message }, null, 2);
        setStatus(error.message || "Something went wrong", "error");
    }
}

async function refreshAll() {
    setStatus("Refreshing data...", "");

    try {
        const [students, dashboard] = await Promise.all([
            requestJson(endpoints.students),
            requestJson(endpoints.dashboard)
        ]);

        renderStudents(students);
        renderDashboard(dashboard);
        setStatus("Live data synced", "success");
    } catch (error) {
        setStatus("Could not load API data", "error");
        responsePreview.textContent = JSON.stringify(error.body ?? { message: error.message }, null, 2);
    }
}

async function requestJson(url, options = {}) {
    const response = await fetch(url, options);
    const rawText = await response.text();
    let data = {};

    if (rawText) {
        try {
            data = JSON.parse(rawText);
        } catch (error) {
            data = { rawText };
        }
    }

    if (!response.ok) {
        const error = new Error(`${response.status} ${response.statusText}`);
        error.body = data;
        throw error;
    }

    return data;
}

function renderStudents(students) {
    if (!students.length) {
        studentTableBody.innerHTML = `
            <tr>
                <td colspan="6" class="empty-state">No students yet. Add one from the form.</td>
            </tr>
        `;
        return;
    }

    studentTableBody.innerHTML = students.map((student) => `
        <tr>
            <td>#${student.id}</td>
            <td>${escapeHtml(student.name)}</td>
            <td>${escapeHtml(student.course)}</td>
            <td>${formatTopic(student.favoriteDsaTopic)}</td>
            <td>${student.problemsSolved}</td>
            <td>${escapeHtml(student.email)}</td>
        </tr>
    `).join("");
}

function renderDashboard(dashboard) {
    studentCount.textContent = dashboard.totalStudents;
    problemCount.textContent = dashboard.totalProblemsSolved;
    averageSolved.textContent = dashboard.averageProblemsSolved.toFixed(1);
    topTopic.textContent = formatTopic(dashboard.mostPopularTopic);

    renderLeaderboard(dashboard.topProblemSolvers);
    renderTopicDistribution(dashboard.topicDistribution, dashboard.totalStudents);
}

function renderLeaderboard(entries) {
    if (!entries.length) {
        leaderboardList.innerHTML = `<p class="empty-state">Leaderboard will appear once students are registered.</p>`;
        return;
    }

    leaderboardList.innerHTML = entries.map((entry, index) => `
        <article class="leaderboard-item">
            <div class="leaderboard-top">
                <div class="leaderboard-top">
                    <span class="rank-badge">${index + 1}</span>
                    <div>
                        <strong>${escapeHtml(entry.name)}</strong>
                        <div class="leaderboard-meta">${escapeHtml(entry.course)} | ${formatTopic(entry.favoriteDsaTopic)}</div>
                    </div>
                </div>
                <span class="leaderboard-score">${entry.problemsSolved} solved</span>
            </div>
        </article>
    `).join("");
}

function renderTopicDistribution(distribution, totalStudentsRegistered) {
    const entries = Object.entries(distribution || {});
    if (!entries.length || totalStudentsRegistered === 0) {
        topicDistribution.innerHTML = `<p class="empty-state">Distribution will appear once data is available.</p>`;
        return;
    }

    topicDistribution.innerHTML = entries.map(([topic, count]) => {
        const width = totalStudentsRegistered === 0 ? 0 : (count / totalStudentsRegistered) * 100;
        return `
            <article class="topic-item">
                <div class="topic-header">
                    <strong>${formatTopic(topic)}</strong>
                    <span>${count} student${count === 1 ? "" : "s"}</span>
                </div>
                <div class="topic-bar">
                    <div class="topic-fill" style="width: ${width}%"></div>
                </div>
            </article>
        `;
    }).join("");
}

function loadSampleStudent() {
    const fields = form.elements;
    const sample = sampleStudents[Math.floor(Math.random() * sampleStudents.length)];
    fields.name.value = sample.name;
    fields.email.value = appendUniqMarker(sample.email);
    fields.dob.value = sample.dob;
    fields.gender.value = sample.gender;
    fields.course.value = sample.course;
    fields.favoriteDsaTopic.value = sample.favoriteDsaTopic;
    fields.problemsSolved.value = sample.problemsSolved;
    setStatus("Sample student loaded", "");
}

function appendUniqMarker(email) {
    const [name, domain] = email.split("@");
    return `${name}+${Date.now()}@${domain}`;
}

function resetForm() {
    const fields = form.elements;
    form.reset();
    fields.gender.value = "MALE";
    fields.favoriteDsaTopic.value = "ARRAYS";
    fields.problemsSolved.value = 0;
}

function setStatus(message, variant) {
    statusChip.textContent = message;
    statusChip.className = "status-chip";
    if (variant) {
        statusChip.classList.add(variant);
    }
}

function formatTopic(topic) {
    if (!topic) {
        return "N/A";
    }

    return topic
        .toLowerCase()
        .split("_")
        .map((part) => part.charAt(0).toUpperCase() + part.slice(1))
        .join(" ");
}

function escapeHtml(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#39;");
}
