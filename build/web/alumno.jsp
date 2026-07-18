<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Alumno"%>
<%@page import="java.util.ArrayList"%>

<%
    ArrayList<Alumno> todos = (ArrayList<Alumno>) request.getAttribute("todos");
    Alumno edit = (Alumno) request.getAttribute("edit");
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Alumnos</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>

        <%@ include file="menu_docente.jspf" %>

        <div class="container">

            <% if (request.getAttribute("mensaje") != null) { %>
            <p class="msg-ok" style="max-width:600px; margin:0 auto 20px;"><%= request.getAttribute("mensaje")%></p>
            <% } %>
            <% if (request.getAttribute("error") != null) { %>
            <p class="msg-error" style="max-width:600px; margin:0 auto 20px;"><%= request.getAttribute("error")%></p>
            <% } %>

            <div class="card card-formal card-formal-wide">
                <div class="card-header">
                    <i class="bi bi-<%= (edit != null) ? "pencil-square" : "person-plus"%> me-2"></i>
                    <%= (edit != null) ? "Modificar alumno" : "Dar de alta un alumno"%>
                </div>
                <div class="card-body">
                    <% if (edit == null) { %>
                    <p class="texto-info">Solo se captura la información académica del alumno. Él mismo
                        creará después su cuenta de acceso con su correo y una contraseña.</p>
                    <% } %>
                    <form method="post" action="SAlumnos">
                        <input type="hidden" name="accion" value="<%= (edit != null) ? "Modificar" : "Agregar"%>" />
                        <% if (edit != null) { %>
                        <input type="hidden" name="tfNL" value="<%= edit.getNL()%>" />
                        <% } %>

                        <div class="row g-3">
                            <div class="col-md-6">
                                <label class="form-label">Nombre(s)</label>
                                <input type="text" class="form-control" name="tfNombres" value="<%= (edit != null) ? edit.getNombres() : ""%>" placeholder="Nombre(s)" required />
                            </div>
                            <div class="col-md-3">
                                <label class="form-label">Apellido paterno</label>
                                <input type="text" class="form-control" name="tfApellidoP" value="<%= (edit != null) ? edit.getApellidoP() : ""%>" placeholder="Apellido paterno" required />
                            </div>
                            <div class="col-md-3">
                                <label class="form-label">Apellido materno</label>
                                <input type="text" class="form-control" name="tfApellidoM" value="<%= (edit != null) ? edit.getApellidoM() : ""%>" placeholder="Apellido materno" required />
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Correo</label>
                                <input type="email" class="form-control" name="tfCorreo" value="<%= (edit != null) ? edit.getCorreo() : ""%>" placeholder="Correo" required />
                            </div>
                        </div>

                        <div class="mt-3">
                            <button type="submit" class="btn btn-primary-formal">
                                <%= (edit != null) ? "Guardar cambios" : "Dar de alta"%>
                            </button>
                            <% if (edit != null) { %>
                            <a href="SAlumnos" class="btn btn-outline-formal">Cancelar</a>
                            <% } %>
                        </div>
                    </form>
                </div>
            </div>

            <div class="tabla-formal-wrap">
                <table class="table tabla-formal align-middle mb-0">
                    <caption>Alumnos registrados</caption>
                    <thead>
                        <tr>
                            <th>NL</th>
                            <th>Nombre</th>
                            <th>Correo</th>
                            <th colspan="2">Opciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Alumno a : todos) {%>
                        <tr>
                            <td><%= a.getNL()%></td>
                            <td><%= a.getNombreCompleto()%></td>
                            <td><%= a.getCorreo()%></td>

                            <td>
                                <a class="btn btn-outline-formal btn-sm" href="SAlumnos?accion=Editar&amp;tfNL=<%= a.getNL()%>">Editar</a>
                            </td>
                            <td>
                                <form method="post" action="SAlumnos" onsubmit="return confirm('¿Eliminar este alumno?');">
                                    <input type="hidden" name="accion" value="Eliminar"/>
                                    <input type="hidden" name="tfNL" value="<%= a.getNL()%>"/>
                                    <button class="btn btn-outline-danger btn-sm" type="submit">Eliminar</button>
                                </form>
                            </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>

        </div>
    </body>
</html>
