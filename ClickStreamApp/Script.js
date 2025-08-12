const form = document.getElementById("registerForm");
const message = document.getElementById("message");

form.addEventListener("submit", async (e) => {
  e.preventDefault();

  const name = document.getElementById("name").value;
  const email = document.getElementById("email").value;
  const password = document.getElementById("password").value;

  const userData = {
    name: name,
    email: email,
    password: password,
  };

  try {
    const response = await fetch("http://localhost:8080/user/add", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(userData),
    });
    console.log(response)
    if (response.ok) {
      message.style.color = "green";
      message.textContent = "Registration successful!";
      window.location.href = "login.html";
    } else {
      const err = await response.text();
      message.style.color = "red";
      message.textContent = "Registration failed: " + err;
    }
  } catch (error) {
    message.style.color = "red";
    message.textContent = "Error: " + error.message;
  }
});
