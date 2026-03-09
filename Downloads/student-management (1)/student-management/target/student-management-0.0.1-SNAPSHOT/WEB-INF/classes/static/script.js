const API_URL = "http://localhost:8080/students";

// Load Students in index.html
if (document.getElementById("studentTable")) {
    fetch(API_URL)
        .then(response => response.json())
        .then(data => {
            let table = document.getElementById("studentTable");
            table.innerHTML = "";

            data.forEach(student => {
                table.innerHTML += `
                    <tr>
                        <td>${student.id}</td>
                        <td>${student.name}</td>
                        <td>${student.email}</td>
                        <td>${student.course}</td>
                        <td>
                            <button onclick="deleteStudent(${student.id})" class="btn">
                                Delete
                            </button>
                        </td>
                    </tr>
                `;
            });
        })
        .catch(error => console.error("Error:", error));
}

// Add Student in add-student.html
if (document.getElementById("studentForm")) {

    document.getElementById("studentForm")
        .addEventListener("submit", function (e) {
            e.preventDefault();

            const student = {
                name: document.getElementById("name").value,
                email: document.getElementById("email").value,
                course: document.getElementById("course").value
            };

            fetch(API_URL, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(student)
            })
            .then(response => response.json())
            .then(() => {
                alert("Student Added Successfully!");
                window.location.href = "index.html";
            })
            .catch(error => console.error("Error:", error));
        });
}

function deleteStudent(id) {
    fetch(API_URL + "/" + id, {
        method: "DELETE"
    })
    .then(() => {
        alert("Student Deleted!");
        location.reload();
    })
    .catch(error => console.error("Error:", error));
}