document.querySelector('form').addEventListener('submit', function(event) {
    event.preventDefault(); // Stops the page from refreshing
    const inputField = document.querySelector('input');
    const messageDisplay = document.getElementById('display');

    if (inputField.value === "") {
        alert("Please enter a plant name!");
    } else {
        messageDisplay.innerText = "Succulent '" + inputField.value + "' added to PhoolPatte Hub inventory!";
        inputField.value = ""; // Clears the box
    }
});