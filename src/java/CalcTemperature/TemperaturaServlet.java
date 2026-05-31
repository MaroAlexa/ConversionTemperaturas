/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package CalcTemperature;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Jessica
 */
public class TemperaturaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
        
        double Temperatura = Double.parseDouble(request.getParameter("Temperatura"));
        int OpcionConversion = Integer.parseInt(request.getParameter("OpcionConversion"));
        double result ;
         
        switch (OpcionConversion) {
            case 1 -> {result = (Temperatura * 1.8) + 32;}
            case 2 -> {result =  (Temperatura - 32) / 1.8;}
            
            
            case 3 -> {result = Temperatura + 273.15;}
            case 4 -> {result = Temperatura - 273.15;}

            default -> {result = 0;}  
                  }
        
        
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoginServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>El resultado es " + result + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
   
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }

}