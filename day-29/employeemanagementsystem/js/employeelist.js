
document.addEventListener("DOMContentLoaded", function () {

    const searchInput = document.getElementById("searchEmployee");
    const tableBody = document.getElementById("employeeTable");
    const noSearchResult = document.getElementById("noSearchResult");

    searchInput.addEventListener("input", function () {

        const searchValue = searchInput.value.trim();

        let regex;

        try {
            regex = new RegExp(searchValue, "i");
        } catch (error) {
            noSearchResult.style.display = "block";
            tableBody.querySelectorAll("tr").forEach(function (row) {
                row.style.display = "none";
            });
            return;
        }

        const rows = tableBody.querySelectorAll("tr");
        let matchFound = false;

        rows.forEach(function (row) {

            const rowText = row.innerText;

            if (regex.test(rowText)) {
                row.style.display = "";
                matchFound = true;
            } else {
                row.style.display = "none";
            }

        });

        noSearchResult.style.display = matchFound ? "none" : "block";

    });

});
