document.addEventListener("DOMContentLoaded", function () {

    console.log("Application météo initialisée !");

    // Date et heure locales
    const dateElement = document.getElementById("currentDateTime");

    function updateDateTime() {

        if (!dateElement) {
            return;
        }

        const now = new Date();

        const options = {
            weekday: "long",
            year: "numeric",
            month: "long",
            day: "numeric",
            hour: "2-digit",
            minute: "2-digit",
            second: "2-digit"
        };

        const formattedDate = new Intl.DateTimeFormat(
            "fr-FR",
            options
        ).format(now);

        // Première lettre en majuscule
        dateElement.textContent =
            formattedDate.charAt(0).toUpperCase()
            + formattedDate.slice(1);
    }

    // Affichage initial
    updateDateTime();

    // Actualisation chaque seconde
    setInterval(updateDateTime, 1000);


    // Année dynamique dans le footer
    const yearElement = document.getElementById("currentYear");

    if (yearElement) {
        yearElement.textContent = new Date().getFullYear();
    }

});