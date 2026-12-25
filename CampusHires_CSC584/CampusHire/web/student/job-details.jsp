<%-- 
    Document   : job-details
    Created on : Dec 25, 2026, 12:48:57 PM
    Author     : Nur Fadhilah
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String jobId = (request.getAttribute("jobId") == null) ? "J001" : (String) request.getAttribute("jobId");
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Siswa-Gigs | Job Details</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body { font-family: Arial, sans-serif; margin: 20px; }
            table { width: 650px; border-collapse: collapse; margin: auto; margin-bottom: 15px; }
            td, th { border: 1px solid black; padding: 10px; }
            .header { background-color: #eeeeee; }
            .calc { background-color: #f9f9f9; }
        </style>
    </head>
    <body>
        <table>
            <tr class="header">
                <th colspan="2">Job Details &amp; Application Form</th>
            </tr>
            <tr>
                <td width="30%"><b>Job ID:</b></td>
                <td><%= jobId %></td>
            </tr>
            <tr>
                <td><b>Job Title:</b></td>
                <td>Event Photographer</td>
            </tr>
            <tr>
                <td><b>Employer:</b></td>
                <td>Student Affairs Department (HEP)</td>
            </tr>
            <tr>
                <td><b>Location &amp; Date:</b></td>
                <td>Dewan Canselor | 30 November 2026</td>
            </tr>
            <tr>
                <td><b>Description:</b></td>
                <td>Assist in taking event photos and short video clips during Campus Innovation Day.</td>
            </tr>
            <tr class="calc">
                <td><b>Estimated Wage Calculation:</b></td>
                <td>
                    Hourly Rate: RM 15.00 x 4 Hours = <b>RM 60.00 (Gross)</b><br>
                    Platform Processing Fee (5%): <b>- RM 3.00</b><br>
                    Final Payable Net Amount: <b>RM 57.00</b>
                </td>
            </tr>
        </table>

        <form action="<%= request.getContextPath() %>/StudentServlet" method="POST">
            <input type="hidden" name="action" value="apply">
            <input type="hidden" name="jobId" value="<%= jobId %>">
            <table>
                <tr class="header">
                    <th colspan="2">Apply for This Job</th>
                </tr>
                <tr>
                    <td width="30%"><b>Applicant Note:</b></td>
                    <td>
                        <textarea name="notes" rows="4" cols="45" placeholder="State your availability or relevant skills..." required></textarea>
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Submit Application">
                        <a href="<%= request.getContextPath() %>/StudentServlet?action=jobs"><button type="button">Cancel / Back</button></a>
                    </td>
                </tr>
            </table>
        </form>
    </body>
</html>