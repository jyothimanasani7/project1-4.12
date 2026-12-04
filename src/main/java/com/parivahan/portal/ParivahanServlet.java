package com.parivahan.portal;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class ParivahanServlet extends HttpServlet {

    private static final List<ParivahanRecord> records =
            Collections.synchronizedList(new ArrayList<>());

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String serviceType = req.getParameter("serviceType");
        String appId = "PRV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String name = req.getParameter("applicantName");
        String summary;

        if ("Driving Licence".equals(serviceType)) {
            String state = req.getParameter("state");
            String category = req.getParameter("category");
            String vClass = req.getParameter("vehicleClass");
            summary = "State: " + state + " | Category: " + category + " | Class: " + vClass;
        } else if ("Vehicle Registration".equals(serviceType)) {
            String rto = req.getParameter("rto");
            String model = req.getParameter("vehicleModel");
            String fuel = req.getParameter("fuelType");
            summary = "RTO: " + rto + " | Model: " + model + " | Fuel: " + fuel;
        } else {
            String vNo = req.getParameter("vehicleNumber");
            name = (vNo != null) ? vNo.toUpperCase() : "N/A";
            summary = "Vehicle No: " + name + " | Pending Challans: 0 (No Dues)";
        }

        ParivahanRecord record = new ParivahanRecord(appId, serviceType, name, summary);
        records.add(record);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><title>Parivahan Acknowledgement</title>");
            out.println("<style>body{font-family:'Segoe UI',Arial,sans-serif;background:#f0f4f8;padding:40px;}");
            out.println(".card{max-width:600px;margin:auto;background:white;padding:30px;border-radius:8px;border-top:5px solid #138808;box-shadow:0 2px 10px rgba(0,0,0,0.1);}");
            out.println("h2{color:#003366;} a{display:inline-block;margin-top:20px;padding:10px 18px;background:#003366;color:white;text-decoration:none;border-radius:4px;}</style></head><body>");
            out.println("<div class='card'>");
            out.println("<h2>Parivahan Sewa - Acknowledgement</h2>");
            out.println("<p><strong>Reference ID:</strong> " + escapeHtml(appId) + "</p>");
            out.println("<p><strong>Service:</strong> " + escapeHtml(serviceType) + "</p>");
            out.println("<p><strong>Applicant / Vehicle:</strong> " + escapeHtml(name) + "</p>");
            out.println("<p><strong>Details:</strong> " + escapeHtml(summary) + "</p>");
            out.println("<p><strong>Status:</strong> Verified & Recorded</p>");
            out.println("<a href='index.html'>Return to Parivahan Home</a>");
            out.println("</div></body></html>");
        }
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace(""", "&quot;");
    }
}
