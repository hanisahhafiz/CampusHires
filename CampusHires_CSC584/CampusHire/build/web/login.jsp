<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Siswa-Gigs | Login</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-bottom: 15px; }
            td, th { border: 1px solid black; padding: 10px; }
            .header { background-color: #eeeeee; }
            .form-box { width: 50%; margin: 20px auto; }
            .error { color: red; font-weight: bold; }
            .success { color: green; font-weight: bold; }
        </style>
    </head>
    <body>
        <!-- Top Navigation Bar -->
        <table>
            <tr class="header">
                <td><b>SISWA-GIGS PORTAL</b></td>
                <td align="right">
                    <a href="index.jsp">Home</a> | 
                    <a href="StudentServlet?action=jobs">Browse Jobs</a> | 
                    <a href="login.jsp">Login</a> | 
                    <a href="register.jsp">Register</a>
                </td>
            </tr>
        </table>

        <form action="LoginServlet" method="POST">
            <table class="form-box">
                <tr class="header">
                    <th colspan="2">User Login</th>
                </tr>
                <% if (request.getAttribute("errMessage") != null) { %>
                <tr>
                    <td colspan="2" align="center" class="error"><%= request.getAttribute("errMessage") %></td>
                </tr>
                <% } %>
                <% if (request.getAttribute("successMessage") != null) { %>
                <tr>
                    <td colspan="2" align="center" class="success"><%= request.getAttribute("successMessage") %></td>
                </tr>
                <% } %>
                <tr>
                    <td><b>Campus Email:</b></td>
                    <td><input type="email" name="email" required style="width: 95%;"></td>
                </tr>
                <tr>
                    <td><b>Password:</b></td>
                    <td><input type="password" name="password" required style="width: 95%;"></td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Login">
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        Don't have an account? <a href="register.jsp">Register here</a>
                    </td>
                </tr>
            </table>
        </form>
    </body>
</html>