<%-- 
    Document   : job-listing
    Created on : Dec 25, 2026, 12:48:30 PM
    Author     : Nur Fadhilah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String keyword = (request.getAttribute("keyword") == null) ? "" : (String) request.getAttribute("keyword");
    String category = (request.getAttribute("category") == null) ? "all" : (String) request.getAttribute("category");
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Siswa-Gigs | Browse Jobs</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 100%; border-collapse: collapse; margin-bottom: 15px; }
            td, th { border: 1px solid black; padding: 10px; }
            .header { background-color: #eeeeee; }
        </style>
    </head>
    <body>
        <table>
            <tr class="header">
                <td><b>SISWA-GIGS - AVAILABLE JOBS</b></td>
                <td align="right">
                    <a href="<%= request.getContextPath() %>/StudentServlet?action=dashboard">Dashboard</a> | 
                    <a href="<%= request.getContextPath() %>/StudentServlet?action=jobs">Browse Jobs</a> | 
                    <a href="<%= request.getContextPath() %>/LogoutServlet">Logout</a>
                </td>
            </tr>
        </table>

        <form action="<%= request.getContextPath() %>/StudentServlet" method="GET">
            <input type="hidden" name="action" value="jobs">
            <table>
                <tr>
                    <td>
                        <b>Search Keyword:</b> <input type="text" name="keyword" value="<%= keyword %>" placeholder="e.g. Photographer">
                        <b>Skill Category:</b> 
                        <select name="category">
                            <option value="all" <%= "all".equals(category) ? "selected" : "" %>>All Categories</option>
                            <option value="IT" <%= "IT".equals(category) ? "selected" : "" %>>IT &amp; Media</option>
                            <option value="Admin" <%= "Admin".equals(category) ? "selected" : "" %>>Admin Support</option>
                            <option value="Event" <%= "Event".equals(category) ? "selected" : "" %>>Event Crew</option>
                        </select>
                        <input type="submit" value="Filter Jobs">
                    </td>
                </tr>
            </table>
        </form>

        <table>
            <tr class="header">
                <th>Job ID</th>
                <th>Job Title</th>
                <th>Category</th>
                <th>Employer</th>
                <th>Hourly Rate</th>
                <th>Duration</th>
                <th>Action</th>
            </tr>
            <tr>
                <td>J001</td>
                <td>Event Photographer</td>
                <td>IT &amp; Media</td>
                <td>Student Affairs (HEP)</td>
                <td>RM 15.00 / hr</td>
                <td>4 Hours</td>
                <td><a href="<%= request.getContextPath() %>/StudentServlet?action=details&jobId=J001">View Details</a></td>
            </tr>
            <tr>
                <td>J002</td>
                <td>Library Book Cataloging</td>
                <td>Admin Support</td>
                <td>Main Campus Library</td>
                <td>RM 10.00 / hr</td>
                <td>10 Hours</td>
                <td><a href="<%= request.getContextPath() %>/StudentServlet?action=details&jobId=J002">View Details</a></td>
            </tr>
            <tr>
                <td>J003</td>
                <td>Tech Symposium Usher</td>
                <td>Event Crew</td>
                <td>FSKM Dean Office</td>
                <td>RM 12.00 / hr</td>
                <td>6 Hours</td>
                <td><a href="<%= request.getContextPath() %>/StudentServlet?action=details&jobId=J003">View Details</a></td>
            </tr>
        </table>
    </body>
</html>