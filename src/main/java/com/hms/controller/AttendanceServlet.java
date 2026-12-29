package com.hms.controller;
import com.hms.dao.AttendanceDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
@WebServlet("/attendance")
public class AttendanceServlet extends HttpServlet {
 private final AttendanceDAO dao=new AttendanceDAO();
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  String date=req.getParameter("date");if(date==null||date.isBlank())date=LocalDate.now().toString();
  req.setAttribute("date",date);req.setAttribute("students",dao.getDaily(date));req.setAttribute("history",dao.history(date));req.setAttribute("percentages",dao.percentages());
  req.getRequestDispatcher("/WEB-INF/views/attendance.jsp").forward(req,resp);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws IOException{
  req.setCharacterEncoding("UTF-8");String date=req.getParameter("date");String[] mobiles=req.getParameterValues("mobileNo");String[] statuses=req.getParameterValues("attendanceStatus");
  boolean ok=mobiles!=null&&statuses!=null&&mobiles.length==statuses.length&&dao.save(date,mobiles,statuses);
  req.getSession().setAttribute("attendanceMessage",ok?"Attendance saved successfully.":"Unable to save attendance. Please check the date and try again.");
  resp.sendRedirect(req.getContextPath()+"/attendance?date="+date);
 }
}
