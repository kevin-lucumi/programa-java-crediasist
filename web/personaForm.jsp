<%@page import="modelo.Persona"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Persona</title>
</head>
<body>
<%
    Persona p = (Persona) request.getAttribute("persona");
    String accionForm = (String) request.getAttribute("accionForm");
    boolean esEditar = "actualizar".equals(accionForm);
%>

<h1><%= esEditar ? "Editar persona" : "Nueva persona" %></h1>

<form action="PersonaServlet" method="post">
    <input type="hidden" name="accionForm" value="<%= accionForm %>">
    <% if (esEditar) { %>
        <input type="hidden" name="id" value="<%= p.getId() %>">
    <% } %>

    Nombre: <input type="text" name="nombre" value="<%= p.getNombre() != null ? p.getNombre() : "" %>" required><br>
    Apellidos: <input type="text" name="apellidos" value="<%= p.getApellidos() != null ? p.getApellidos() : "" %>" required><br>
    Tipo de documento: <input type="text" name="tipoDocumento" value="<%= p.getTipoDocumento() != null ? p.getTipoDocumento() : "" %>" required><br>
    Número de documento: <input type="text" name="numeroDocumento" value="<%= p.getNumeroDocumento() != null ? p.getNumeroDocumento() : "" %>" required><br>
    Correo <input type="text" name="correo" value="<%= p.getCorreoElectronico()!= null ? p.getCorreoElectronico() : "" %>"><br>
    Celular: <input type="text" name="celular" value="<%= p.getCelular()!= null ? p.getCelular() : "" %>"><br>
    Ciudad: <input type="text" name="ciudad" value="<%= p.getCiudad() != null ? p.getCiudad() : "" %>" required><br>
    Dirección: <input type="text" name="direccion" value="<%= p.getDireccion() != null ? p.getDireccion() : "" %>"><br><br>

    <input type="submit" value="<%= esEditar ? "Actualizar" : "Guardar" %>">
    <a href="PersonaServlet?accion=listar">Cancelar</a>
</form>

</body>
</html>
