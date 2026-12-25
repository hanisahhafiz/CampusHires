<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Siswa-Gigs | Register</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-bottom: 15px; }
            td, th { border: 1px solid black; padding: 10px; }
            .header { background-color: #eeeeee; }
            .form-box { width: 60%; margin: 20px auto; }
            .error { color: red; font-weight: bold; }
            small { color: #555555; }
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

        <form action="RegisterServlet" method="POST">
            <table class="form-box">
                <tr class="header">
                    <th colspan="2">New User Registration Form</th>
                </tr>
                <% if (request.getAttribute("errMessage") != null) { %>
                <tr>
                    <td colspan="2" align="center" class="error"><%= request.getAttribute("errMessage") %></td>
                </tr>
                <% } %>
                <tr>
                    <td><b>Account Role:</b></td>
                    <td>
                        <select name="role" required style="width: 98%;">
                            <option value="">-- Select Role --</option>
                            <option value="Student">Student</option>
                            <option value="Employer">Employer / Department</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td><b>Full Name / Dept Name:</b></td>
                    <td><input type="text" name="fullname" required style="width: 95%;"></td>
                </tr>
                <tr>
                    <td><b>Matric No / Staff ID:</b></td>
                    <td>
                        <input type="text" name="user_id" required style="width: 95%;"><br>
                        <small>*Required: 6-10 alphanumeric characters</small>
                    </td>
                </tr>
                <tr>
                    <td><b>Campus Email:</b></td>
                    <td>
                        <input type="email" name="email" required style="width: 95%;"><br>
                        <small>*Must be a valid email format</small>
                    </td>
                </tr>
                <tr>
                    <td><b>Primary Skill Set:</b></td>
                    <td>
                        <select name="skill" style="width: 98%;">
                            <option value="IT & Media">IT & Media</option>
                            <option value="Design & Photography">Design & Photography</option>
                            <option value="Library & Admin">Library & Admin</option>
                            <option value="F&B & Retail">F&B & Retail</option>
                            <option value="Event Crew">Event Crew</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td><b>Password:</b></td>
                    <td>
                        <input type="password" name="password" minlength="6" required style="width: 95%;"><br>
                        <small>*Minimum 6 characters</small>
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Register Account">
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        Already have an account? <a href="login.jsp">Login here</a>
                    </td>
                </tr>
            </table>
        </form>
    </body>
</html>