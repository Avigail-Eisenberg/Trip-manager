const BASE_URL = "http://localhost:8080/api";

var map;
var markers = [];
var currentTeacherLocation = null;
var loggedInTeacher = null;

function clearForm() {
    var inputs = document.querySelectorAll("input");
    for (var i = 0; i < inputs.length; i++) {
        inputs[i].value = "";
    }
}

function formatId(id) {
    if (id === null) return "";
    var idStr = String(id).trim();
    
    if (idStr.length > 9) {
        return idStr.substring(0, 9);
    }
    
    return idStr.padStart(9, '0');
}

function login() {
    var idStr = formatId(document.getElementById("teacherId").value);
    var id = document.getElementById("teacherId").value;
    fetch(BASE_URL + "/login", {
        method: "POST",
        headers: { "Content-Type": "text/plain" },
        body: id
    })
    .then(function(res) { return res.json(); })
    .then(function(data) {
        if (data != null) {
            loggedInTeacher = data;
            document.getElementById("loginPage").style.display = "none";
            document.getElementById("dashboard").style.display = "block";
            document.getElementById("menuTitle").innerHTML = "Hello "+ loggedInTeacher.firstName +" "+ loggedInTeacher.lastName ;
        

            if (map !== undefined && map !== null) { map.remove(); }

            map = L.map('map').setView([31.7683, 35.2137], 10);
            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                attribution: 'Map data © OpenStreetMap contributors'
            }).addTo(map);

            loadMapLocations();
            setInterval(loadMapLocations, 60000); 
        } else {
            document.getElementById("loginMessage").innerText = "ID does not exist";
        }
    });
}

function showSection(sectionId) {
    document.getElementById("studentForm").style.display = "none";
    document.getElementById("teacherForm").style.display = "none";
    document.getElementById(sectionId).style.display = "block";
}

function registerStudent() {
    var idStr = formatId(document.getElementById("teacherId").value);
    document.getElementById("content").innerHTML = "";
    var student = {
        firstName: document.getElementById("studentFirstName").value,
        lastName: document.getElementById("studentLastName").value,
        idNumber: document.getElementById("studentId").value,
        classNum: parseInt(document.getElementById("studentClass").value)
    };
    fetch(BASE_URL + "/addStudent", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(student)
    })
    .then(function(res) { return res.text(); })
    .then(function(msg) { alert(msg); clearForm(); });
}

function registerTeacher() {
    var idStr = formatId(document.getElementById("teacherId").value);
    document.getElementById("content").innerHTML = "";
    var teacher = {
        firstName: document.getElementById("teacherFirstName").value,
        lastName: document.getElementById("teacherLastName").value,
        idNumber: document.getElementById("newTeacherId").value,
        classNum: parseInt(document.getElementById("teacherClass").value)
    };
    fetch(BASE_URL + "/addTeacher", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(teacher)
    })
    .then(function(res) { return res.text(); })
    .then(function(msg) { alert(msg); clearForm(); });
}

function getClassStudents() {
    document.getElementById("content").innerHTML = "";
    fetch(BASE_URL + "/class/" + loggedInTeacher.classNum)
    .then(function(res)  {
        if (!res.ok) {
            throw new Error("class does not exist");
        }
        return res.json();
    })
    .then(function(data)  {
        document.getElementById("content").innerHTML = data.length === 0 ? 
            "<p>no student in class/p>" : "<pre>" + JSON.stringify(data, null, 2) + "</pre>";
            document.getElementById("content").scrollIntoView();
    })
    .catch(err => {
        document.getElementById("content").innerHTML = "<p> ERROR: " + err.message + "</p>";
    });
}

function getLocationById() {
    var idStr = formatId(document.getElementById("teacherId").value);
    document.getElementById("content").innerHTML = "";
    const id = prompt("הכנסי תעודת זהות");
    fetch(BASE_URL + "/allLocations")
    .then(res => res.json())
    .then(data => {
        const result = data.filter(loc => String(loc.id || loc.ID) === id);
        document.getElementById("content").innerHTML = "<pre>" + JSON.stringify(result, null, 2) + "</pre>";
    });
}

function getLocationsByClass() {
    document.getElementById("content").innerHTML = "";
    fetch(BASE_URL + "/allLocations")
    .then(res => res.json())
    .then(data => {
        document.getElementById("content").innerHTML = "<pre>" + JSON.stringify(data, null, 2) + "</pre>";
    });
}

function getAllRegistered() {
    document.getElementById("content").innerHTML = "";
    Promise.all([
        fetch(BASE_URL + "/allTeachers").then(res => res.json()),
        fetch(BASE_URL + "/allStudents").then(res => res.json())
    ])
    .then(([teachers, students]) => {
        document.getElementById("content").innerHTML = "<h3>Teachers</h3><pre>" + JSON.stringify(teachers, null, 2) + 
            "</pre><h3>Students</h3><pre>" + JSON.stringify(students, null, 2) + "</pre>";
    });
}
function dmsToDecimal(degrees, minutes, seconds) {
    return Number(degrees) + (Number(minutes) / 60) + (Number(seconds) / 3600);
}

function calculateAirDistance(lat1, lon1, lat2, lon2) {
    var dLat = Math.abs(lat2 - lat1);
    var dLon = Math.abs(lon2 - lon1);
    var distanceInDegrees = Math.sqrt((dLat * dLat) + (dLon * dLon));
    return distanceInDegrees * 111;
}

function loadMapLocations() {
    if (!map) return;

    for (var i = 0; i < markers.length; i++) {
        map.removeLayer(markers[i]);
    }
    markers = [];

    fetch(BASE_URL + "/allLocations")
    .then(function(response) { return response.json(); })
    .then(function(data) {
        for (var j = 0; j < data.length; j++) {
            var loc = data[j];
            if (String(loc.id || loc.ID) === loggedInTeacher.id) {
                var tLat = dmsToDecimal(loc.Coordinates.Latitude.Degrees, loc.Coordinates.Latitude.Minutes, loc.Coordinates.Latitude.Seconds);
                var tLng = dmsToDecimal(loc.Coordinates.Longitude.Degrees, loc.Coordinates.Longitude.Minutes, loc.Coordinates.Longitude.Seconds);
                currentTeacherLocation = { lat: tLat, lng: tLng };
            }
        }
        data.forEach(function(item) {
            var lat = dmsToDecimal(item.Coordinates.Latitude.Degrees, item.Coordinates.Latitude.Minutes, item.Coordinates.Latitude.Seconds);
            var lng = dmsToDecimal(item.Coordinates.Longitude.Degrees, item.Coordinates.Longitude.Minutes, item.Coordinates.Longitude.Seconds);
            var itemId = String(item.id || item.ID);

            var marker = L.marker([lat, lng]).addTo(map);
            marker.bindTooltip(itemId, { permanent: true, direction: 'top' });
            markers.push(marker);

            if (itemId !== loggedInTeacher.id && currentTeacherLocation) {
                var dist = calculateAirDistance(currentTeacherLocation.lat, currentTeacherLocation.lng, lat, lng);
                if (dist > 3.0) {
                    console.warn("student " + itemId + " is too far by " + dist.toFixed(2) + "km");
                }
            }
        });
    });
}

