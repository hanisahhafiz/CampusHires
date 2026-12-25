<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Siswa-Gigs | Home</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-bottom: 15px; }
            td, th { border: 1px solid black; padding: 10px; }
            .header { background-color: #eeeeee; }
            .banner { background-color: #f9f9f9; text-align: center; padding: 25px; }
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

        <!-- Main Welcome Banner -->
        <table>
            <tr>
                <td class="banner">
                    <h2>Campus Part-Time Micro-Job Portal</h2>
                    <p>Connecting UiTM/Campus students with short-term tasks from departments and vendors.</p>
                    <a href="StudentServlet?action=jobs"><button type="button">View Available Jobs</button></a>
                    <a href="register.jsp"><button type="button">Register New Account</button></a>
                </td>
            </tr>
        </table>

        <!-- Featured Jobs Section -->
        <h3>Latest Campus Gigs</h3>
        <table>
            <tr class="header">
                <th>Job Title</th>
                <th>Department / Vendor</th>
                <th>Hourly Rate (RM)</th>
                <th>Action</th>
            </tr>
            <tr>
                <td>Event Photographer</td>
                <td>Student Affairs (HEP)</td>
                <td>RM 15.00 / hr</td>
                <td><a href="StudentServlet?action=details&jobId=J001">View Details</a></td>
            </tr>
            <tr>
                <td>Library Book Cataloging</td>
                <td>Main Campus Library</td>
                <td>RM 10.00 / hr</td>
                <td><a href="StudentServlet?action=details&jobId=J002">View Details</a></td>
            </tr>
            <tr>
                <td>Cafe Assistant</td>
                <td>Kolej Kediaman Mart</td>
                <td>RM 12.00 / hr</td>
                <td><a href="StudentServlet?action=details&jobId=J003">View Details</a></td>
            </tr>
        </table>

        <!-- Footer -->
        <table>
            <tr class="header">
                <td align="center">
                    CSC584 Group Project - Siswa-Gigs | <a href="login.jsp">Admin / Staff Login</a>
                </td>
            </tr>
        </table>
    </body>
</html>