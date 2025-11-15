<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Server-Push Messages:</h2>
    <ul id="messages"></ul>

    <script>
        const eventSource = new EventSource("InputOutput");

        eventSource.onmessage = function(event) {
            const li = document.createElement("li");
            li.textContent = event.data;
            document.getElementById("messages").appendChild(li);
        };

        eventSource.onerror = function() {
            console.log("EventSource failed.");
            eventSource.close();
        };
    </script>
</body>
</html>