CONNECTLY — JAVA CHAT APPLICATION
=================================

WHAT THIS PROJECT IS
A small real-time chat website. The website uses HTML/CSS for its appearance,
Java + Spring Boot for the server, and WebSocket messaging so messages appear
without refreshing the page.

WHAT YOU NEED
1. Java Development Kit (JDK) 17 or newer
2. Apache Maven
3. Internet connection for the first run (Maven downloads project libraries)

HOW TO OPEN
1. Extract the ZIP file.
2. Open the extracted folder named CONNECTLY_Chat_Application in VS Code.
3. Open Terminal > New Terminal.
4. Check Java: type  java -version  and press Enter.
5. Check Maven: type  mvn -version  and press Enter.
6. If both commands work, start the app by typing:
      mvn spring-boot:run
7. Wait until the terminal says the application has started.
8. Open Chrome and visit:
      http://localhost:8080

HOW TO TEST THE CHAT
1. Enter a display name and join.
2. Open a second browser window (or an Incognito window) and visit
   http://localhost:8080 again.
3. Join with a different display name.
4. Send messages from either window. They should appear in both.

IMPORTANT
- Keep the terminal running while you use the website.
- To stop the server, click inside the terminal and press Ctrl + C.
- This is a classroom/demo project. It does not have user accounts, a database,
  message history, private chats, or production security.
- The first run needs internet access so Maven can download dependencies.
- Do not delete or rename files inside src/main/java or src/main/resources.

IF A COMMAND DOES NOT WORK
If 'java' or 'mvn' is not recognised, the required program is not installed
or is not added to PATH. Send a photo of the exact message before changing
settings. Do not install random files or change system settings without checking.

PROJECT STRUCTURE
pom.xml
src/main/java/com/connectly/ChatApplication.java
src/main/java/com/connectly/config/WebSocketConfig.java
src/main/java/com/connectly/controller/ChatController.java
src/main/java/com/connectly/model/ChatMessage.java
src/main/resources/application.properties
src/main/resources/static/index.html
