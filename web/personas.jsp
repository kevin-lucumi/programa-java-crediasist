<%@page import="java.util.List"%>
<%@page import="modelo.Persona"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Personas</title>
</head>
<body>
    <h1>Personas</h1>

    <a href="PersonaServlet?accion=nuevo">Agregar persona</a>
    <br><br>

    <table border="1" cellpadding="5">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Apellidos</th>
            <th>Tipo Doc</th>
            <th>Número Doc</th>
            <th>Celular</th>
            <th>Correo Elec</th>
            <th>Ciudad</th>
            <th>Dirección</th>
            <th>Acciones</th>
        </tr>
        <%
            List<Persona> lista = (List<Persona>) request.getAttribute("listaPersonas");
            if (lista != null) {
                for (Persona per : lista) {
        %>
        <tr>
            <td><%= per.getId() %></td>
            <td><%= per.getNombre() %></td>
            <td><%= per.getApellidos() %></td>
            <td><%= per.getTipoDocumento() %></td>
            <td><%= per.getNumeroDocumento() %></td>
            <td><%= per.getCelular() %></td>
            <td><%= per.getCorreoElectronico() %></td>
            <td><%= per.getCiudad() %></td>
            <td><%= per.getDireccion() %></td>
            
            <td>
                <a href="PersonaServlet?accion=editar&id=<%= per.getId() %>">Editar</a> |
                <a href="PersonaServlet?accion=eliminar&id=<%= per.getId() %>"
                   onclick="return confirm('¿Seguro que deseas eliminar esta persona?');">
                   Eliminar
                </a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
</body>
</html>