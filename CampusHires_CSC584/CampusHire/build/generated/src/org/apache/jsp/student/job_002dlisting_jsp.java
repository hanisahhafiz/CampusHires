package org.apache.jsp.student;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class job_002dlisting_jsp extends org.apache.jasper.runtime.HttpJspBase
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
    String keyword = (request.getAttribute("keyword") == null) ? "" : (String) request.getAttribute("keyword");
    String category = (request.getAttribute("category") == null) ? "all" : (String) request.getAttribute("category");

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Siswa-Gigs | Browse Jobs</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <style>\n");
      out.write("            body { font-family: Arial, sans-serif; margin: 20px; }\n");
      out.write("            table { width: 100%; border-collapse: collapse; margin-bottom: 15px; }\n");
      out.write("            td, th { border: 1px solid black; padding: 10px; }\n");
      out.write("            .header { background-color: #eeeeee; }\n");
      out.write("        </style>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <table>\n");
      out.write("            <tr class=\"header\">\n");
      out.write("                <td><b>SISWA-GIGS - AVAILABLE JOBS</b></td>\n");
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
      out.write("        <form action=\"");
      out.print( request.getContextPath() );
      out.write("/StudentServlet\" method=\"GET\">\n");
      out.write("            <input type=\"hidden\" name=\"action\" value=\"jobs\">\n");
      out.write("            <table>\n");
      out.write("                <tr>\n");
      out.write("                    <td>\n");
      out.write("                        <b>Search Keyword:</b> <input type=\"text\" name=\"keyword\" value=\"");
      out.print( keyword );
      out.write("\" placeholder=\"e.g. Photographer\">\n");
      out.write("                        <b>Skill Category:</b> \n");
      out.write("                        <select name=\"category\">\n");
      out.write("                            <option value=\"all\" ");
      out.print( "all".equals(category) ? "selected" : "" );
      out.write(">All Categories</option>\n");
      out.write("                            <option value=\"IT\" ");
      out.print( "IT".equals(category) ? "selected" : "" );
      out.write(">IT &amp; Media</option>\n");
      out.write("                            <option value=\"Admin\" ");
      out.print( "Admin".equals(category) ? "selected" : "" );
      out.write(">Admin Support</option>\n");
      out.write("                            <option value=\"Event\" ");
      out.print( "Event".equals(category) ? "selected" : "" );
      out.write(">Event Crew</option>\n");
      out.write("                        </select>\n");
      out.write("                        <input type=\"submit\" value=\"Filter Jobs\">\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("            </table>\n");
      out.write("        </form>\n");
      out.write("\n");
      out.write("        <table>\n");
      out.write("            <tr class=\"header\">\n");
      out.write("                <th>Job ID</th>\n");
      out.write("                <th>Job Title</th>\n");
      out.write("                <th>Category</th>\n");
      out.write("                <th>Employer</th>\n");
      out.write("                <th>Hourly Rate</th>\n");
      out.write("                <th>Duration</th>\n");
      out.write("                <th>Action</th>\n");
      out.write("            </tr>\n");
      out.write("            <tr>\n");
      out.write("                <td>J001</td>\n");
      out.write("                <td>Event Photographer</td>\n");
      out.write("                <td>IT &amp; Media</td>\n");
      out.write("                <td>Student Affairs (HEP)</td>\n");
      out.write("                <td>RM 15.00 / hr</td>\n");
      out.write("                <td>4 Hours</td>\n");
      out.write("                <td><a href=\"");
      out.print( request.getContextPath() );
      out.write("/StudentServlet?action=details&jobId=J001\">View Details</a></td>\n");
      out.write("            </tr>\n");
      out.write("            <tr>\n");
      out.write("                <td>J002</td>\n");
      out.write("                <td>Library Book Cataloging</td>\n");
      out.write("                <td>Admin Support</td>\n");
      out.write("                <td>Main Campus Library</td>\n");
      out.write("                <td>RM 10.00 / hr</td>\n");
      out.write("                <td>10 Hours</td>\n");
      out.write("                <td><a href=\"");
      out.print( request.getContextPath() );
      out.write("/StudentServlet?action=details&jobId=J002\">View Details</a></td>\n");
      out.write("            </tr>\n");
      out.write("            <tr>\n");
      out.write("                <td>J003</td>\n");
      out.write("                <td>Tech Symposium Usher</td>\n");
      out.write("                <td>Event Crew</td>\n");
      out.write("                <td>FSKM Dean Office</td>\n");
      out.write("                <td>RM 12.00 / hr</td>\n");
      out.write("                <td>6 Hours</td>\n");
      out.write("                <td><a href=\"");
      out.print( request.getContextPath() );
      out.write("/StudentServlet?action=details&jobId=J003\">View Details</a></td>\n");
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
