<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>用户注册</title>
</head>
<body>
<h2>用户注册</h2>
<div style="color: red;">${requestScope.errorMsg}</div>

<form action="register" method="post">
  用户名: <input type="text" name="username"><br><br>
  密码: <input type="password" name="password"><br><br>
  确认密码: <input type="password" name="confirmPassword"><br><br>
  <input type="submit" value="注册">
</form>
<a href="login.jsp">已有账号？去登录</a>
</body>
</html>