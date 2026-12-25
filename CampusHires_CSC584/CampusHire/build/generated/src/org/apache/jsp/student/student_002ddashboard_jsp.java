package org.apache.jsp.student;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class student_002ddashboard_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");

    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String fullName = (String) session.getAttribute("fullName");
    if (fullName == null || fullName.isEmpty()) {
        fullName = "Student";
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Siswa-Gigs | Student Dashboard</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <style>\n");
      out.write("            body { font-family: Arial, sans-serif; margin: 20px; }\n");
      out.write("            table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }\n");
      out.write("            td, th { border: 1px solid black; padding: 10px; }\n");
      out.write("            .header { background-color: #eeeeee; }\n");
      out.write("            .kpi { text-align: center; background-color: #f9f9f9; width: 33%; }\n");
      out.write("        </style>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <table>\n");
      out.write("            <tr class=\"header\">\n");
      out.write("                <td><b>STUDENT DASHBOARD</b> (Welcome, ");
      out.print( fullName );
      out.write(")</td>\n");
      out.write("                <td align=\"right\">\n");
      out.write("                    <a href=\"");
      out.print( request.getContextPath() );
      out.write("/StudentServlet?action=dashboard\">Dashboard</a> | \n");
      out.write("                    <a href=\"");
      out.print( request.getContextPath() );
      out.write("/StudentServlet?action=jobs\">Browse Jobs</a> | \n");
      out.write("                    <a href=\"");
      out.print( request.getContextPath() );
      out.write("/LogoutServlet\">Logout</a>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("        </table>\n");
      out.write("\n");
      out.write("        <h3>1. Overview Summary</h3>\n");
      out.write("        <table>\n");
      out.write("            <tr>\n");
      out.write("                <td class=\"kpi\">\n");
      out.write("                    <b>Total Net Wages Earned</b><br><br>\n");
      out.write("                    <font size=\"5\">RM 342.00</font>\n");
      out.write("                </td>\n");
      out.write("                <td class=\"kpi\">\n");
      out.write("                    <b>Total Completed Gigs</b><br><br>\n");
      out.write("                    <font size=\"5\">6 Tasks (28 Hours)</font>\n");
      out.write("                </td>\n");
      out.write("                <td class=\"kpi\">\n");
      out.write("                    <b>Pending Applications</b><br><br>\n");
      out.write("                    <font size=\"5\">2 Applications</font>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("        </table>\n");
      out.write("\n");
      out.write("        <h3>2. Campus Hiring Analytics</h3>\n");
      out.write("        <table>\n");
      out.write("            <tr class=\"header\">\n");
      out.write("                <th width=\"50%\">Peak Hiring Periods (By Semester Week)</th>\n");
      out.write("                <th width=\"50%\">Most Demanded Skill Sets</th>\n");
      out.write("            </tr>\n");
      out.write("            <tr>\n");
      out.write("                <td>\n");
      out.write("                    <ul>\n");
      out.write("                        <li>Orientation Week (Week 1): <b>85 Jobs</b></li>\n");
      out.write("                        <li>Convocation Week (Week 8): <b>72 Jobs</b></li>\n");
      out.write("                        <li>Mid-Semester (Week 7): <b>30 Jobs</b></li>\n");
      out.write("                    </ul>\n");
      out.write("                </td>\n");
      out.write("                <td>\n");
      out.write("                    <ul>\n");
      out.write("                        <li>Event Crew &amp; Ushering: <b>42%</b></li>\n");
      out.write("                        <li>IT, Photography &amp; Media: <b>28%</b></li>\n");
      out.write("                        <li>Admin &amp; Library Support: <b>18%</b></li>\n");
      out.write("                        <li>F&amp;B / Campus Retail: <b>12%</b></li>\n");
      out.write("                    </ul>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("        </table>\n");
      out.write("\n");
      out.write("        <h3>3. Recent Wage &amp; Deduction Breakdown</h3>\n");
      out.write("        <table>\n");
      out.write("            <tr class=\"header\">\n");
      out.write("                <th>Job Title</th>\n");
      out.write("                <th>Hours Logged</th>\n");
      out.write("                <th>Hourly Rate</th>\n");
      out.write("                <th>Gross Wage (Hours x Rate)</th>\n");
      out.write("                <th>Platform Fee (5%)</th>\n");
      out.write("                <th>Net Payable Amount</th>\n");
      out.write("            </tr>\n");
      out.write("            <tr>\n");
      out.write("                <td>Convocation Hall Usher</td>\n");
      out.write("                <td>8 hrs</td>\n");
      out.write("                <td>RM 12.00</td>\n");
      out.write("                <td>RM 96.00</td>\n");
      out.write("                <td>RM 4.80</td>\n");
      out.write("                <td><b>RM 91.20</b></td>\n");
      out.write("            </tr>\n");
      out.write("            <tr>\n");
      out.write("                <td>Faculty Data Entry</td>\n");
      out.write("                <td>10 hrs</td>\n");
      out.write("                <td>RM 10.00</td>\n");
      out.write("                <td>RM 100.00</td>\n");
      out.write("                <td>RM 5.00</td>\n");
      out.write("                <td><b>RM 95.00</b></td>\n");
      out.write("            </tr>\n");
      out.write("        </table>\n");
      out.write("    </body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
