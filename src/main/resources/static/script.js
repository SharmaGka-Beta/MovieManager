window.onload = async function () {
    await loadMovies();
    await loadGenres();
};
let editingId = null;

function displayMovies(movies) {

    const div = document.getElementById("movies");
    div.innerHTML = "";

    if (movies.length === 0) {
        div.innerHTML = "<p>No movies found.</p>";
        return;
    }

    for (const movie of movies) {
        div.innerHTML += `
            <div class="movie">

                <div class="movie-content">

                    <img
                        class="poster"
                        src="${movie.poster}"
                        alt="${movie.mname}">

                    <div class="movie-info">
                        <h3>${movie.mname}</h3>
                        <p>Lead: ${movie.lead}</p>
                        <p>Runtime: ${movie.runtime} min</p>
                        <p>Release: ${movie.release}</p>
                        <p>Genre: ${movie.genre}</p>
                    </div>

                </div>

                <div class="movie-buttons">

                    <button onclick='editMovie(${JSON.stringify(movie)})'>
                        Edit
                    </button>

                    <button onclick="deleteMovie(${movie.id})">
                        Delete
                    </button>
                </div>
            </div>
        `;
    }
}

async function loadGenres() {

    const response = await fetch("/movies/genres");
    const genres = await response.json();

    const select = document.getElementById("genreFilter");

    for (const genre of genres) {

        const option = document.createElement("option");

        option.value = genre;
        option.textContent = genre;

        select.appendChild(option);
    }
}


function editMovie(movie) {

    editingId = movie.id;

    document.getElementById("mname").value = movie.mname;
    document.getElementById("lead").value = movie.lead;
    document.getElementById("runtime").value = movie.runtime;
    document.getElementById("release").value = movie.release;
    document.getElementById("genre").value = movie.genre;
    document.getElementById("poster").value = movie.poster;

    document.getElementById("submitButton").innerText = "Update Movie";

    showForm();
}

async function deleteMovie(id) {

    if (!confirm("Delete this movie?"))
        return;

    const response = await fetch(`/movies/${id}`, {
        method: "DELETE"
    });

    if (response.ok) {
        showToast("Deleted Successfully")
        loadMovies();
    }
    else {
        showToast("Could not delete movie.");
    }
}

async function addMovie() {

    const movie = {
        mname: document.getElementById("mname").value,
        lead: document.getElementById("lead").value,
        runtime: Number(document.getElementById("runtime").value),
        release: document.getElementById("release").value,
        genre: document.getElementById("genre").value,
        poster: document.getElementById("poster").value
    };

    let response;


    if (editingId == null) {

        response = await fetch("/movies/add", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(movie)
        });

    } 
    else {

        response = await fetch(`/movies/${editingId}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(movie)
        });

    }

    const message = await response.text();

    showToast(message);

    if (response.ok) {
        hideForm();
        document.getElementById("submitButton").innerText = "Add Movie";
        await loadMovies();
    }
}

function showForm() {
    document.getElementById("modal").style.display = "flex";
}

function hideForm() {

    editingId = null;

    clearForm();

    document.getElementById("submitButton").innerText = "Add Movie";
    document.getElementById("modal").style.display = "none";
}

function clearForm() {
    document.getElementById("mname").value = "";
    document.getElementById("lead").value = "";
    document.getElementById("runtime").value = "";
    document.getElementById("release").value = "";
    document.getElementById("genre").value = "";
    document.getElementById("poster").value = "";
}


async function filterByGenre() {

    console.log("Genre changed");

    const genre = document.getElementById("genreFilter").value;

    if (genre === "") {
        loadMovies();
        return;
    }

    const response = await fetch(`/movies/genre/${encodeURIComponent(genre)}`);
    const movies = await response.json();

    displayMovies(movies);
}


async function loadMovies(){

    const response = await fetch("/movies");
    const movies = await response.json();


    displayMovies(movies)
}

async function searchMovies() {

    const query = document.getElementById("searchBox").value;

    const response = await fetch(
        `/movies/search?q=${encodeURIComponent(query)}`
    );

    const movies = await response.json();

    displayMovies(movies);
}

function showToast(message) {

    const toast = document.getElementById("toast");

    toast.textContent = message;
    toast.classList.add("show");

    setTimeout(() => {
        toast.classList.remove("show");
    }, 2000);
}

document.addEventListener("keydown", function (event) {

    if (event.key === "Escape") {

        const modal = document.getElementById("modal");

        if (modal.style.display === "flex") {
            hideForm();
        }
    }
});