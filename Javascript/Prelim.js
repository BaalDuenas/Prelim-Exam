// Andrei Lawrence Bael 23-0397-955
// Student Record System - JavaScript Web Version
// Programmer Identifier included per originality requirement

// hardcoded CSV data
const csvData = `
101,John Doe,A
102,Jane Smith,B
103,Bob Johnson,C
`;

let students = [];

// parse CSV into array of objects
function loadCSV() {
    students = [];
    csvData.trim().split("\n").forEach(line => {
        const [id, name, grade] = line.split(",");
        students.push({
            id: id.trim(),
            name: name.trim(),
            grade: grade.trim()
        });
    });
}

// render table rows
function render() {
    const tbody = document.querySelector("#studentTable tbody");
    tbody.innerHTML = "";

    students.forEach((student, index) => {
        tbody.innerHTML += `
            <tr>
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.grade}</td>
                <td>
                    <button onclick="deleteStudent(${index})">Delete</button>
                </td>
            </tr>
        `;
    });
}

// add new student
function addStudent() {
    const id = idInput.value.trim();
    const name = nameInput.value.trim();
    const grade = gradeInput.value.trim();

    if (id && name && grade) {
        students.push({ id, name, grade });
        idInput.value = "";
        nameInput.value = "";
        gradeInput.value = "";
        render();
    }
}

// delete student
function deleteStudent(index) {
    students.splice(index, 1);
    render();
}

// initialize application
loadCSV();
render();
