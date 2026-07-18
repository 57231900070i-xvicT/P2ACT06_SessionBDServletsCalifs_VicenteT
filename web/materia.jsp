<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Materia"%>
<%@page import="java.util.ArrayList"%>

<%
    ArrayList<Materia> todas = (ArrayList<Materia>) request.getAttribute("todas");
    Materia edit = (Materia) request.getAttribute("edit");
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Materias</title>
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

            <div class="card card-formal card-formal-wide">
                <div class="card-header">
                    <i class="bi bi-<%= (edit != null) ? "pencil-square" : "journal-plus"%> me-2"></i>
                    <%= (edit != null) ? "Modificar materia" : "Nueva materia"%>
                </div>
                <div class="card-body">
                    <form method="post" action="SMaterias" class="row g-3 align-items-end">
                        <input type="hidden" name="accion" value="<%= (edit != null) ? "Modificar" : "Agregar"%>" />
                        <% if (edit != null) { %>
                        <input type="hidden" name="tfId" value="<%= edit.getId()%>" />
                        <% } %>

                        <div class="col-md-8">
                            <label class="form-label">Nombre de la materia</label>
                            <input type="text" class="form-control" name="tfNombreMateria"
                                   value="<%= (edit != null) ? edit.getNombreMateria() : ""%>"
                                   placeholder="Nombre de la materia" required />
                        </div>
                        <div class="col-md-4">
                            <button type="submit" class="btn btn-primary-formal w-100">
                                <%= (edit != null) ? "Guardar cambios" : "Agregar"%>
                            </button>
                        </div>
                        <% if (edit != null) { %>
                        <div class="col-12">
                            <a href="SMaterias" class="btn btn-outline-formal btn-sm">Cancelar</a>
                        </div>
                        <% } %>
                    </form>
                </div>
            </div>

            <div class="tabla-formal-wrap">
                <table class="table tabla-formal align-middle mb-0">
                    <caption>Materias</caption>
                    <thead>
                        <tr>
                            <th>Nombre</th>
                            <th colspan="2">Opciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Materia m : todas) {%>
                        <tr>
                            <td><%= m.getNombreMateria()%></td>
                            <td>
                                <a class="btn btn-outline-formal btn-sm" href="SMaterias?accion=Editar&amp;tfId=<%= m.getId()%>">Editar</a>
                            </td>
                            <td>
                                <form method="post" action="SMaterias" onsubmit="return confirm('¿Eliminar esta materia? También se borrarán sus calificaciones.');">
                                    <input type="hidden" name="accion" value="Eliminar"/>
                                    <input type="hidden" name="tfId" value="<%= m.getId()%>"/>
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
