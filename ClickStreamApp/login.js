document.getElementById("loginForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value.trim();

    try {
        const response = await fetch("http://localhost:8080/user/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email, password })
        });
            //const text = await response.text(); // or .json() if JSON
            //console.log("Backend says:", text);
            const data = await response.json();
            console.log(data)
            localStorage.setItem("userId", data.userId);
            localStorage.setItem("sessionId", data.sessionId);

        console.log("Message:", data.message);
        console.log("User ID:", data.userId);
        console.log("Session ID:", data.sessionId);
        console.log("HTTP Status:", response.status);

        alert(data.message); 
        
            if (response.ok) {
                document.getElementById("message").textContent = data.message;
                document.getElementById("message").style.color = "green";
                console.log("before redirect")
                window.location.href = "interaction.html";
                console.log("after redirect")

            } else {
                document.getElementById("message").textContent = data.message || "Something went wrong.";
                document.getElementById("message").style.color = "red";
            }
        } catch (error) {
            document.getElementById("message").textContent = "Error connecting to server.";
            document.getElementById("message").style.color = "red";
        }
        
});
