<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>用户登录</title>
</head>
<body>
<h2>用户登录</h2>
<div style="color: red;">${requestScope.errorMsg}</div>
<div style="color: green;">${requestScope.successMsg}</div>

<form action="login" method="post">
  用户名: <input type="text" name="username"><br><br>
  密码: <input type="password" name="password"><br><br>
  <input type="submit" value="登录">
</form>
<a href="register.jsp">还没有账号？去注册</a>
</body>
</html>