package com.example.demo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.json.JSONObject;

public class ServletJason extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Leer el cuerpo de la petición (JSON)
        StringBuilder sb = new StringBuilder();
        String linea;
        BufferedReader reader = request.getReader();
        while ((linea = reader.readLine()) != null) {
            sb.append(linea);
        }

        // Convertir el cuerpo a objeto JSON
        JSONObject entrada = new JSONObject(sb.toString());
        String dato = entrada.getString("dato");

        // Crear la respuesta JSON
        JSONObject salida = new JSONObject();
        salida.put("mensaje", "Recibido correctamente: " + dato);

        // Configurar cabeceras
        response.setContentType("application/json; charset=UTF-8");

        // Enviar respuesta
        PrintWriter out = response.getWriter();
        out.print(salida.toString());
        out.flush();
    }
}
