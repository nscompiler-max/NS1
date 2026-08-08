async function loadProblems(){
  try {
    const problems = await apiRequest("/api/practice","GET");
    const container = document.getElementById("problemContainer");
    if (!container) return;
    container.innerHTML = "";

    problems.forEach(problem => {
      container.innerHTML += `
        <div class="dashboard-card">
          <h3>${problem.title}</h3>
          <p>${problem.category || 'Practice Problem'}</p>
          <p><b>Difficulty :</b> ${problem.difficulty}</p>
          <p>${problem.description || 'No description available.'}</p>
          <a href="problem.html?id=${problem.id}" class="btn btn-primary">
            Solve Problem
          </a>
        </div>`;
    });

  } catch (e) {
    const container = document.getElementById("problemContainer");
    if (container) {
      container.innerHTML = "<h3>No Coding Problems Found.</h3>";
    }
  }
}

loadProblems();

document.getElementById("logoutBtn").onclick = function(){
  localStorage.clear();
};