<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Alumno"%>
<%@page import="modelo.Calificacion"%>
<%@page import="doa.DAOCalificacion"%>
<%@page import="java.util.ArrayList"%>

<%
    Alumno alumno = (Alumno) session.getAttribute("alumno");
    DAOCalificacion daoCalif = new DAOCalificacion();
    ArrayList<Calificacion> calificaciones = daoCalif.listarPorAlumno(alumno.getNL());
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Mis calificaciones</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>

        <nav class="navbar navbar-expand-lg navbar-formal mb-4">
            <div class="container flex-wrap">
                <span class="navbar-brand"><i class="bi bi-mortarboard-fill me-2"></i>Mis calificaciones</span>
                <div class="d-flex flex-wrap align-items-center gap-3 ms-auto">
                    <span class="texto-sesion small">Sesión: <strong class="text-white"><%= alumno.getNombreCompleto()%></strong></span>
                    <a class="nav-link" href="<%= request.getContextPath()%>/SLogout"><i class="bi bi-box-arrow-right me-1"></i>Cerrar sesión</a>
                </div>
            </div>
        </nav>

        <div class="container">

            <div class="card card-formal card-formal-wide">
                <div class="card-header"><i class="bi bi-person-vcard me-2"></i>Mis datos</div>
                <div class="card-body">
                    <p class="mb-1"><strong>NL:</strong> <%= alumno.getNL()%></p>
                    <p class="mb-1"><strong>Nombre:</strong> <%= alumno.getNombreCompleto()%></p>
                    <p class="mb-0"><strong>Correo:</strong> <%= alumno.getCorreo()%></p>
                </div>
            </div>

            <div class="tabla-formal-wrap">
                <table class="table tabla-formal align-middle mb-0">
                    <caption>Mis calificaciones</caption>
                    <thead>
                        <tr>
                            <th>Materia</th>
                            <th>P1</th>
                            <th>P2</th>
                            <th>P3</th>
                            <th>Promedio</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if (calificaciones.isEmpty()) { %>
                        <tr><td colspan="5">Todavía no estás inscrito en ninguna materia.</td></tr>
                        <% } %>
                        <% for (Calificacion c : calificaciones) { %>
                        <tr>
                            <td><%= c.getNombreMateria()%></td>
                            <td><%= (c.getP1() != null) ? c.getP1() : "-"%></td>
                            <td><%= (c.getP2() != null) ? c.getP2() : "-"%></td>
                            <td><%= (c.getP3() != null) ? c.getP3() : "-"%></td>
                            <td><%= (c.getPromedioFinal() != null) ? c.getPromedioFinal() : "-"%></td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>

        </div>
    </body>
</html>
