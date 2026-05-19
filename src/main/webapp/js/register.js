/**
 * 
 */
document.addEventListener("DOMContentLoaded", function () {

    const form = document.querySelector("form");

    form.addEventListener("submit", function (e) {

        const email =
            document.querySelector('input[name="username"]').value;

        if (!email.endsWith("@gmail.com")) {

            alert("Please enter valid Gmail.");

            e.preventDefault();
        }
    });

});