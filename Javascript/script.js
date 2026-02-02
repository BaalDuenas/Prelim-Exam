// Andrei Lawrence Bael | Student ID: 23-0397-955
// Student Record System (JavaScript Web)

// mock CSV-style data
const mockData = [
    ["2023-001", "John", "Doe", 90, 92, 88, 91, 95],
    ["2023-002", "Jane", "Smith", 85, 87, 90, 89, 98],
    ["2023-003", "Mark", "Lee", 78, 80, 82, 79, 90]
];

let students = [];

// load mock data
function loadData() {
    mockData.forEach(row => {
        students.push({
            id: row[0],
            first: row[1],
            last: row[2],
            lab1: row[3],
            lab2: row[4],
            lab3: row[5],
            prelim: row[6],
            attendance: row[7]
        });
    });
}

// render table
function render() {
    const tbody = document.querySelector("#studentTable tbody");
    tbody.innerHTML = "";

    students.forEach((s, index) => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${s.id}</td>
            <td>${s.first}</td>
            <td>${s.last}</td>
            <td>${s.lab1}</td>
            <td>${s.lab2}</td>
            <td>${s.lab3}</td>
            <td>${s.prelim}</td>
            <td>${s.attendance}</td>
            <td><button onclick="deleteStudent(${index})">Delete</button></td>
        `;
        tbody.appendChild(tr);
    });
}

// add student
function addStudent() {
    const values = [
        idInput.value, firstInput.value, lastInput.value,
        lab1Input.value, lab2Input.value, lab3Input.value,
        prelimInput.value, attendanceInput.value
    ];

    if (values.some(v => v === "")) {
        alert("Please fill in all fields.");
        return;
    }

    students.push({
        id: values[0],
        first: values[1],
        last: values[2],
        lab1: values[3],
        lab2: values[4],
        lab3: values[5],
        prelim: values[6],
        attendance: values[7]
    });

    document.querySelectorAll(".form input").forEach(i => i.value = "");
    render();
}

// delete student
function deleteStudent(index) {
    students.splice(index, 1);
    render();
}

// initialize
loadData();
render();
