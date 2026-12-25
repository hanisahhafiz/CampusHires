/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Nur Fadhilah
 */
public class StudentServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if user is logged in and is a Student
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String role = (String) session.getAttribute("role");
        if (!"Student".equalsIgnoreCase(role)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Determine what action the student requested
        String action = request.getParameter("action");
        if (action == null) {
            action = "dashboard";
        }

        if (action.equals("dashboard")) {
            request.getRequestDispatcher("/student/student-dashboard.jsp").forward(request, response);
        } else if (action.equals("jobs")) {
            // Later: call JobDAO to get jobs (with optional keyword/category filter)
            String keyword = request.getParameter("keyword");
            String category = request.getParameter("category");
            request.setAttribute("keyword", keyword);
            request.setAttribute("category", category);
            request.getRequestDispatcher("/student/job-listing.jsp").forward(request, response);
        } else if (action.equals("details")) {
            // Later: call JobDAO to get job details by jobId
            String jobId = request.getParameter("jobId");
            request.setAttribute("jobId", jobId);
            request.getRequestDispatcher("/student/job-details.jsp").forward(request, response);
        } else if (action.equals("apply")) {
            // Later: call ApplicationDAO to check duplicate and save application
            request.setAttribute("message", "Application submitted successfully!");
            request.getRequestDispatcher("/student/student-dashboard.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/student/student-dashboard.jsp").forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
