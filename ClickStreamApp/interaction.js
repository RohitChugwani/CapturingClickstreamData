let userId = localStorage.getItem("userId");
let sessionId = localStorage.getItem("sessionId");

// Make sure these exist
if (!userId || !sessionId) {
    alert("User not logged in. Redirecting...");
    window.location.href = "login.html";
}

// Load YouTube IFrame API
let tag = document.createElement('script');
tag.src = "https://www.youtube.com/iframe_api";
let firstScriptTag = document.getElementsByTagName('script')[0];
firstScriptTag.parentNode.insertBefore(tag, firstScriptTag);

let player;

function onYouTubeIframeAPIReady() {
    player = new YT.Player('youtube-player', {
        events: {
            'onStateChange': onPlayerStateChange
        }
    });
}

// Log interactions
function logInteraction(action) {
    let data = {
        userId: userId,
        sessionId: sessionId,
        action: action,
        timestamp: new Date().toISOString()
    };

    console.log("Logging interaction:", data); // This should appear in console

    fetch("http://localhost:8080/interaction/record", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    })
    .then(res => res.json())
    .then(response => console.log("Interaction stored:", response))
    .catch(err => console.error("Error logging interaction:", err));
}

// Detect video state changes
function onPlayerStateChange(event) {
    if (event.data === YT.PlayerState.PLAYING) {
        logInteraction("Video Started");
    } else if (event.data === YT.PlayerState.PAUSED) {
        logInteraction("Video Paused");
    } else if (event.data === YT.PlayerState.ENDED) {
        logInteraction("Video Ended");
    }
}

// Button to go to quiz
document.getElementById("goToQuizBtn").addEventListener("click", () => {
    logInteraction("Navigated to Quiz");
    window.location.href = "quiz.html";
});
