<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Async Servlet AJAX Example</title>
    <script>
        function callAsyncServlet() {
            const output = document.getElementById("asyncOutput");
            output.innerHTML = "Processing...";

            // Create AJAX request
            const xhr = new XMLHttpRequest();
            xhr.open("GET", "AsyncServlet", true); // call the servlet at /async
            xhr.onreadystatechange = function() {
                if(xhr.readyState === 4 && xhr.status === 200) {
                    output.innerHTML = xhr.responseText;
                }
            };
            xhr.send();
        }
    </script>
</head>
<body>
    <h2>Async Servlet Example</h2>
    <button onclick="callAsyncServlet()">Call Async Servlet</button>
    <div id="asyncOutput" style="margin-top:20px; font-weight:bold;"></div>
</body>
</html>
