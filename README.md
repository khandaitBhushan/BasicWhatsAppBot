# BasicWhatsAppBot

A complete WhatsApp chatbot backend simulation built with **Java / Spring Boot** paired with a dynamic vanilla **HTML/CSS/JS** frontend UI. 

## 🌐 Live Demos
- **Live Frontend UI**: [https://khandaitbhushan.github.io/BasicWhatsAppBot/frontend/](https://khandaitbhushan.github.io/BasicWhatsAppBot/frontend/)
- **Live Backend API**: [https://whatsapp-bot-backend-fiuf.onrender.com/webhook](https://whatsapp-bot-backend-fiuf.onrender.com/webhook)

## Features
- **Spring Boot Backend**: A REST API `/webhook` endpoint to receive POST requests and simulate WhatsApp interactions.
- **Interactive Conversational Flow**: The bot understands greetings, handles fallback queries, and provides a menu for details like Services and Pricing.
- **Dynamic Frontend**: A sleek, WhatsApp-styled user interface designed to test the bot and display live interactions.
- **Docker Ready**: Includes a `Dockerfile` for seamless one-click container deployment.
- **Stateless Operation (No Database needed)**: This project simulates the webhook layer logic directly, tracking conversation flows without needing a persistent database.

## 🚀 How to Run Locally

### 1. Backend
1. Open the `/backend` folder in an IDE like IntelliJ, Eclipse, or VS Code (with the Java Extension Pack).
2. The IDE will resolve Maven dependencies automatically.
3. Run `ChatbotApplication.java` (inside `src/main/java/com/whatsapp/chatbot/`).
4. The backend server will start on `http://localhost:8080`.

### 2. Frontend
1. Open the `/frontend` folder.
2. Double-click `index.html` to open it in your browser.
3. Type "Hi" to interact with your live backend!

## 🌍 Deployment

### Deploy Backend (Render)
1. Push this repository to GitHub.
2. Create a new "Web Service" on [Render](https://render.com/).
3. Connect your repository.
4. Set the **Root Directory** to `backend`.
5. Select **Docker** as the environment.
6. Render will automatically build the `Dockerfile` and deploy the Java Spring Boot Backend.

### Deploy Frontend (GitHub Pages or Vercel)
1. Once the backend is live on Render, copy its public URL.
2. Inside `frontend/script.js`, replace `http://localhost:8080` with exactly `https://YOUR_NEW_RENDER_URL.onrender.com`.
3. Push the change to GitHub.
4. Go to the repository **Settings > Pages**.
5. Deploy from the `main` branch.
