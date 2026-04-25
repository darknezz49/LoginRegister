<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>欢迎页面</title>
</head>
<body>
<h2>欢迎，<span style="color: blue;">${requestScope.username}</span> 登录成功！</h2>
<a href="login.jsp">退出登录</a>
</body>
</html>