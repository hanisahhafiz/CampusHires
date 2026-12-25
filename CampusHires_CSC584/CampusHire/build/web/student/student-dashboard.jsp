<%-- 
    Document   : student-dashboard
    Created on : Dec 25, 2026, 12:47:59 PM
    Author     : Nur Fadhilah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String fullName = (String) session.getAttribute("fullName");
    if (fullName == null || fullName.isEmpty()) {
        fullName = "Student";
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Siswa-Gigs | Student Dashboard</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }
            td, th { border: 1px solid black; padding: 10px; }
            .header { background-color: #eeeeee; }
            .kpi { text-align: center; background-color: #f9f9f9; width: 33%; }
        </style>
    </head>
    <body>
        <table>
            <tr class="header">
                <td><b>STUDENT DASHBOARD</b> (Welcome, <%= fullName %>)</td>
                <td align="right">
                    <a href="<%= request.getContextPath() %>/StudentServlet?action=dashboard">Dashboard</a> | 
                    <a href="<%= request.getContextPath() %>/StudentServlet?action=jobs">Browse Jobs</a> | 
                    <a href="<%= request.getContextPath() %>/LogoutServlet">Logout</a>
                </td>
            </tr>
        </table>

        <h3>1. Overview Summary</h3>
        <table>
            <tr>
                <td class="kpi">
                    <b>Total Net Wages Earned</b><br><br>
                    <font size="5">RM 342.00</font>
                </td>
                <td class="kpi">
                    <b>Total Completed Gigs</b><br><br>
                    <font size="5">6 Tasks (28 Hours)</font>
                </td>
                <td class="kpi">
                    <b>Pending Applications</b><br><br>
                    <font size="5">2 Applications</font>
                </td>
            </tr>
        </table>

        <h3>2. Campus Hiring Analytics</h3>
        <table>
            <tr class="header">
                <th width="50%">Peak Hiring Periods (By Semester Week)</th>
                <th width="50%">Most Demanded Skill Sets</th>
            </tr>
            <tr>
                <td>
                    <ul>
                        <li>Orientation Week (Week 1): <b>85 Jobs</b></li>
                        <li>Convocation Week (Week 8): <b>72 Jobs</b></li>
                        <li>Mid-Semester (Week 7): <b>30 Jobs</b></li>
                    </ul>
                </td>
                <td>
                    <ul>
                        <li>Event Crew &amp; Ushering: <b>42%</b></li>
                        <li>IT, Photography &amp; Media: <b>28%</b></li>
                        <li>Admin &amp; Library Support: <b>18%</b></li>
                        <li>F&amp;B / Campus Retail: <b>12%</b></li>
                    </ul>
                </td>
            </tr>
        </table>

        <h3>3. Recent Wage &amp; Deduction Breakdown</h3>
        <table>
            <tr class="header">
                <th>Job Title</th>
                <th>Hours Logged</th>
                <th>Hourly Rate</th>
                <th>Gross Wage (Hours x Rate)</th>
                <th>Platform Fee (5%)</th>
                <th>Net Payable Amount</th>
            </tr>
            <tr>
                <td>Convocation Hall Usher</td>
                <td>8 hrs</td>
                <td>RM 12.00</td>
                <td>RM 96.00</td>
                <td>RM 4.80</td>
                <td><b>RM 91.20</b></td>
            </tr>
            <tr>
                <td>Faculty Data Entry</td>
                <td>10 hrs</td>
                <td>RM 10.00</td>
                <td>RM 100.00</td>
                <td>RM 5.00</td>
                <td><b>RM 95.00</b></td>
            </tr>
        </table>
    </body>
</html>