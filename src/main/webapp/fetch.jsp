<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<button onClick='fetchit()'>Async</button>'
<p id="output" ></p>

<script>
async function fetchit ()
{
	const op=document.getElementById('output');
	op.innerHTML="OK....";
	try
	{
	const res=await fetch ('AsyncServlet');
	const dd=await res.text();
	op.innerHTML=dd;
	}
	catch(error)
	{
		op.innerHTML="EROR";
	}
}
</script>
</body>
</html>