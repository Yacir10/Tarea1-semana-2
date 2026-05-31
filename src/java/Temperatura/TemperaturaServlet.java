/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Temperatura;

import LasTemperatura.java.ConversorTemperatura;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author PC
 */
public class TemperaturaServlet extends HttpServlet {

    
    
    

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
            
        
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
        double valor = Double.parseDouble(request.getParameter("valor"));
        String tipo = request.getParameter("tipoConversion");    
        
        ConversorTemperatura conversor = new ConversorTemperatura();
         double resultado = conversor.convertir(valor, tipo);
        response.setContentType("text/html;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        
         String descripcion = "";    
       

switch(tipo) {
    case "CF":
        descripcion = "Celsius a Fahrenheit";
        break;

    case "FC":
        descripcion = "Fahrenheit a Celsius";
        break;

    case "CK":
        descripcion = "Celsius a Kelvin";
        break;

    case "KC":
        descripcion = "Kelvin a Celsius";
        break;

    default:
        descripcion = "Conversión desconocida";
}
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Resultado</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Valor Ingresado: " + valor + "</h1>");
            out.println("<h1>Tipo de Conversión: " + descripcion + "</h1>");
            out.println("<h1>Resultado: " + resultado + "</h1>");
            out.println("<br>");
            out.println("<a href='/ConversorTemperaturas/index.html'>Volver</a>");
            out.println("</body>");
            out.println("</html>");
    }
    

    
    @Override
    public String getServletInfo() {
        return "Servlet de conversión de temperatura";
    }

}
