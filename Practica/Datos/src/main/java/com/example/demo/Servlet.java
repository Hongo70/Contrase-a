package com.example.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/miServlet1")

public class Servlet extends HttpServlet {
	
	
	public Servlet() {
	}

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws 
    ServletException, IOException{
		
	//Aqui obtengo los parametros de mi html
    String nombre = req.getParameter("nombre");
    String apellido = req.getParameter("apellido");
    String ano = req.getParameter("ano");
    String mes = req.getParameter("mes");
    String dia = req.getParameter("dia");
    
    
    String nombreJunto = nombre.replaceAll("\\s+" , "");
    String apellidoJunto = apellido.replaceAll("\\s+", " ");
    String dosLetrasNom = nombreJunto.substring(0,2);
    String unaLetraApellido = apellidoJunto.substring(0,1);
    String dosPrimerosNumerosAno = ano.substring(ano.length()-2);
    System.out.println(dosLetrasNom + unaLetraApellido + dosPrimerosNumerosAno + mes + dia);
   
    PrintWriter writer=resp.getWriter();
    String datos = dosLetrasNom + unaLetraApellido + dosPrimerosNumerosAno + mes + dia;
    writer.print(datos);
 
  //Esto sirve para recibir informacion de cualquier sitio
  	resp.setHeader("Access-Control-Allow-Origin", "*");
    resp.setContentType("text/plain; chatsetUTF-8");
}
}