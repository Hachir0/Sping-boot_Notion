document.addEventListener("DOMContentLoaded", () => {
    const body = document.body;

    // создаём кнопку, если её нет в HTML
    let toggleBtn = document.getElementById("themeToggle");
    if (!toggleBtn) {
        toggleBtn = document.createElement("button");
        toggleBtn.id = "themeToggle";
        toggleBtn.className = "theme-toggle";
        toggleBtn.textContent = "🌙";
        document.body.appendChild(toggleBtn);
    }

    // применяем сохранённую тему   
    if (localStorage.getItem("theme") === "dark") {
        body.classList.add("dark");
        toggleBtn.textContent = "☀️";
    }

    // обработчик клика
    toggleBtn.addEventListener("click", () => {
        body.classList.toggle("dark");
        const isDark = body.classList.contains("dark");
        toggleBtn.textContent = isDark ? "☀️" : "🌙";
        localStorage.setItem("theme", isDark ? "dark" : "light");
    });
});
