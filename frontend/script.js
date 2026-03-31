const chatForm = document.getElementById('chat-form');
const messageInput = document.getElementById('message-input');
const chatBody = document.getElementById('chat-body');

// Live Backend URL deployed on Render
const BACKEND_URL = 'https://whatsapp-bot-backend-fiuf.onrender.com/webhook';

chatForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const text = messageInput.value.trim();
    if (!text) return;

    // Display user message
    addMessage(text, 'user-message');
    messageInput.value = '';

    // Show typing indicator
    const typingMsg = document.createElement('div');
    typingMsg.className = 'typing-indicator';
    typingMsg.textContent = 'Chatbot is typing...';
    typingMsg.style.display = 'block';
    chatBody.appendChild(typingMsg);
    scrollToBottom();

    try {
        const response = await fetch(BACKEND_URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ text })
        });

        if (!response.ok) throw new Error('Network error');

        const data = await response.json();
        
        // Remove typing indicator
        chatBody.removeChild(typingMsg);
        
        // Display bot message
        addMessage(data.reply, 'bot-message');
    } catch (error) {
        console.error('Error:', error);
        chatBody.removeChild(typingMsg);
        addMessage('Oops! Could not connect to the backend. Make sure the Spring Boot server is running on port 8080.', 'bot-message');
    }
});

function addMessage(text, className) {
    const msgDiv = document.createElement('div');
    msgDiv.className = `message ${className}`;
    msgDiv.textContent = text;
    chatBody.appendChild(msgDiv);
    scrollToBottom();
}

function scrollToBottom() {
    setTimeout(() => {
        chatBody.scrollTo({
            top: chatBody.scrollHeight,
            behavior: 'smooth'
        });
    }, 10);
}
