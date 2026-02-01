const API = "http://localhost:8080/api/students";

function addStudent() {
    fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            name: document.getElementById("name").value,
            email: document.getElementById("email").value
        })
    }).then(() => {
        document.getElementById("name").value = "";
        document.getElementById("email").value = "";
        loadStudents();
    });
}

function loadStudents() {
    fetch(API)
        .then(res => res.json())
        .then(data => {
            document.getElementById("list").innerHTML =
                data.map(s => `
                    <li>
                        ${s.name} (${s.email})
                        <button onclick="deleteStudent(${s.id})">X</button>
                    </li>
                `).join("");
        });
}

function deleteStudent(id) {
    fetch(`${API}/${id}`, { method: "DELETE" })
        .then(() => loadStudents());
}

loadStudents();
