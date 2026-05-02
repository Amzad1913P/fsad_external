package com.klef.fsad.exam;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

@WebServlet("/hospital")
public class HospitalServlet extends HttpServlet {

    // Handle form submission - INSERT
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name        = request.getParameter("name");
        String description = request.getParameter("description");
        String dateStr     = request.getParameter("date");
        String status      = request.getParameter("status");

        Hospital h = new Hospital();
        h.setName(name);
        h.setDescription(description);
        h.setStatus(status);

        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            h.setDate(date);
        } catch (Exception e) {
            h.setDate(new Date());
        }

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(h);
        tx.commit();
        session.close();

        response.sendRedirect("hospital");
    }

    // Load all records - DISPLAY
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Hospital> list = session.createQuery("from Hospital", Hospital.class).list();
        session.close();

        request.setAttribute("hospitals", list);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
