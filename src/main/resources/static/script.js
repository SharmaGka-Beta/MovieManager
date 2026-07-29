window.onload = loadMovies;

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
                <h3>${movie.mname}</h3>
                <p>Lead: ${movie.lead}</p>
                <p>Runtime: ${movie.runtime} min</p>
                <p>Release: ${movie.release}</p>
                <p>Genre: ${movie.genre}</p>

                <button onclick="deleteMovie(${movie.id})">
                    Delete
                </button>
            </div>
        `;
    }
}

async function deleteMovie(id) {

    if (!confirm("Delete this movie?"))
        return;

    const response = await fetch(`/movies/${id}`, {
        method: "DELETE"
    });

    if (response.ok) {
        loadMovies();
    }
    else {
        alert("Could not delete movie.");
    }
}

async function addMovie() {

    const movie = {
        mname: document.getElementById("mname").value,
        lead: document.getElementById("lead").value,
        runtime: Number(document.getElementById("runtime").value),
        release: document.getElementById("release").value,
        genre: document.getElementById("genre").value
    };


    const response = await fetch("/movies/add", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(movie)
    });

    const message = await response.text();

    alert(message);

    if (response.ok) {
        clearForm();
        hideForm();
        await loadMovies();
    }
}

function showForm() {
    document.getElementById("addMovieForm").style.display = "block";
}

function hideForm() {
    document.getElementById("addMovieForm").style.display = "none";
}

function clearForm() {
    document.getElementById("mname").value = "";
    document.getElementById("lead").value = "";
    document.getElementById("runtime").value = "";
    document.getElementById("release").value = "";
    document.getElementById("genre").value = "";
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