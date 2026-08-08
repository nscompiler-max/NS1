async function loadCourses(){
  try {
    const courses = await apiRequest("/api/courses","GET");
    const container = document.getElementById("courseContainer");
    if (!container) return;
    container.innerHTML = "";

    courses.forEach(course => {
      const trackLabel = course.track ? course.track.replaceAll('_', ' ') : 'General';
      const duration = course.durationWeeks ? `${course.durationWeeks} week${course.durationWeeks === 1 ? '' : 's'}` : 'Flexible';

      container.innerHTML += `
        <div class="dashboard-card">
          <h3>${course.title}</h3>
          <p>${course.description || 'No description available.'}</p>
          <p><b>Track:</b> ${trackLabel}</p>
          <p><b>Duration:</b> ${duration}</p>
          <button class="btn btn-primary">Continue Learning</button>
        </div>`;
    });

    container.innerHTML += `
      <div class="dashboard-card">
        <h3>Verilog HDL & ECE VLSI</h3>
        <p>Complete Verilog syllabus covering HDL foundations, RTL, digital design, FSMs, memories, CDC, verification, timing, synthesis, and VLSI projects.</p>
        <p><b>Track:</b> ELECTRONICS / VLSI</p>
        <a class="btn btn-primary" href="verilog-notes.html">Continue Learning</a>
      </div>`;

  } catch (e) {
    const container = document.getElementById("courseContainer");
    if (container) {
      container.innerHTML = "<h3>Unable to load courses.</h3>";
    }
  }
}

loadCourses();

document.getElementById("logoutBtn").onclick = function(){
  localStorage.clear();
};