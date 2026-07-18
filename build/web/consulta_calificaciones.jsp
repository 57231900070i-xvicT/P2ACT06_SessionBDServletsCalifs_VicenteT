<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Materia"%>
<%@page import="modelo.Calificacion"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Map"%>

<%!
    private String formatoValor(Double v) {
        if (v == null) {
            return "-";
        }
        double d = v;
        return (d == Math.floor(d)) ? String.valueOf((int) d) : String.valueOf(d);
    }

    private String claseBadgePromedio(Double promedio) {
        if (promedio == null) {
            return "badge-prom badge-prom-sindatos";
        }
        if (promedio >= 9) {
            return "badge-prom badge-prom-alto";
        }
        if (promedio >= 8) {
            return "badge-prom badge-prom-medio";
        }
        if (promedio >= 7) {
            return "badge-prom badge-prom-bajo";
        }
        return "badge-prom badge-prom-reprobado";
    }
%>

<%
    ArrayList<Materia> materias = (ArrayList<Materia>) request.getAttribute("materias");
    Map<Integer, ArrayList<Calificacion>> porAlumno = (Map<Integer, ArrayList<Calificacion>>) request.getAttribute("porAlumno");
    Integer idMateriaSel = (Integer) request.getAttribute("idMateriaSel");
    String vistaSel = (String) request.getAttribute("vistaSel");
    if (vistaSel == null) {
        vistaSel = "todos";
    }
    boolean verP1 = vistaSel.equals("todos") || vistaSel.equals("p1");
    boolean verP2 = vistaSel.equals("todos") || vistaSel.equals("p2");
    boolean verP3 = vistaSel.equals("todos") || vistaSel.equals("p3");
    boolean verProm = vistaSel.equals("todos") || vistaSel.equals("promedio");
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Consultar calificaciones</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>

        <%@ include file="menu_docente.jspf" %>

        <div class="container container-consulta">

            <div class="card card-formal card-formal-wide">
                <div class="card-header"><i class="bi bi-sliders me-2"></i>Filtros</div>
                <div class="card-body">
                    <form method="get" action="SConsultaCalifs" class="row g-3 align-items-end">
                        <div class="col-md-5">
                            <label class="form-label">Materia</label>
                            <select name="tfMateria" class="form-select">
                                <option value="">Todas las materias</option>
                                <% for (Materia m : materias) { %>
                                <option value="<%= m.getId()%>" <%= (idMateriaSel != null && idMateriaSel == m.getId()) ? "selected" : ""%>>
                                    <%= m.getNombreMateria()%>
                                </option>
                                <% } %>
                            </select>
                        </div>

                        <div class="col-md-5">
                            <label class="form-label">Mostrar</label>
                            <select name="tfVista" class="form-select">
                                <option value="todos" <%= vistaSel.equals("todos") ? "selected" : ""%>>Todos los parciales</option>
                                <option value="p1" <%= vistaSel.equals("p1") ? "selected" : ""%>>Solo Parcial 1</option>
                                <option value="p2" <%= vistaSel.equals("p2") ? "selected" : ""%>>Solo Parcial 2</option>
                                <option value="p3" <%= vistaSel.equals("p3") ? "selected" : ""%>>Solo Parcial 3</option>
                                <option value="promedio" <%= vistaSel.equals("promedio") ? "selected" : ""%>>Solo promedio final</option>
                            </select>
                        </div>

                        <div class="col-md-2">
                            <button type="submit" class="btn btn-primary-formal w-100">Filtrar</button>
                        </div>
                    </form>

                    <div class="mt-3">
                        <label class="form-label">Buscar alumno</label>
                        <input type="text" id="txtBuscarAlumno" class="form-control" placeholder="Escribe un nombre para filtrar la lista...">
                    </div>
                </div>
            </div>

            <p class="texto-info">
                <i class="bi bi-lock me-1"></i>Vista de solo lectura &mdash; para capturar o corregir una calificación ve al apartado
                <a href="SCalifs">Calificaciones</a>.
            </p>

            <div class="tabla-formal-wrap tabla-formal-wrap-consulta">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <span class="fw-semibold text-primary-formal"><i class="bi bi-people me-1"></i>Alumnos encontrados: <%= porAlumno.size()%></span>
                </div>

                <% if (porAlumno.isEmpty()) { %>
                <p class="text-muted mb-0">No hay calificaciones registradas todavía con este filtro.</p>
                <% } %>

                <div class="accordion" id="acordeonAlumnos">
                    <% int idx = 0;
                       for (Map.Entry<Integer, ArrayList<Calificacion>> entry : porAlumno.entrySet()) {
                           idx++;
                           int nl = entry.getKey();
                           ArrayList<Calificacion> materiasAlumno = entry.getValue();
                           String nombreAlumno = materiasAlumno.get(0).getNombreAlumno();

                           double sumaProm = 0;
                           int contProm = 0;
                           for (Calificacion c : materiasAlumno) {
                               if (c.getPromedioFinal() != null) {
                                   sumaProm += c.getPromedioFinal();
                                   contProm++;
                               }
                           }
                           Double promedioGeneral = (contProm > 0) ? (sumaProm / contProm) : null;
                    %>
                    <div class="accordion-item item-alumno" data-nombre="<%= nombreAlumno.toLowerCase()%>">
                        <h2 class="accordion-header">
                            <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#alumno<%= idx%>">
                                <span class="badge-nl me-3">NL <%= nl%></span>
                                <span class="flex-grow-1 text-start"><%= nombreAlumno%></span>
                                <span class="<%= claseBadgePromedio(promedioGeneral)%> me-2">
                                    <%= promedioGeneral != null ? formatoValor(promedioGeneral) : "Sin datos"%>
                                </span>
                                <span class="badge-materias"><%= materiasAlumno.size()%> materia<%= materiasAlumno.size() == 1 ? "" : "s"%></span>
                            </button>
                        </h2>
                        <div id="alumno<%= idx%>" class="accordion-collapse collapse" data-bs-parent="#acordeonAlumnos">
                            <div class="accordion-body p-0">
                                <table class="table table-consulta align-middle mb-0">
                                    <thead>
                                        <tr>
                                            <th>Materia</th>
                                            <% if (verP1) { %><th>P1</th><% } %>
                                            <% if (verP2) { %><th>P2</th><% } %>
                                            <% if (verP3) { %><th>P3</th><% } %>
                                            <% if (verProm) { %><th>Promedio</th><% } %>
                                            <th></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <% for (Calificacion c : materiasAlumno) { %>
                                        <tr>
                                            <td><%= c.getNombreMateria()%></td>
                                            <% if (verP1) { %><td><%= formatoValor(c.getP1())%></td><% } %>
                                            <% if (verP2) { %><td><%= formatoValor(c.getP2())%></td><% } %>
                                            <% if (verP3) { %><td><%= formatoValor(c.getP3())%></td><% } %>
                                            <% if (verProm) { %><td><span class="<%= claseBadgePromedio(c.getPromedioFinal())%>"><%= formatoValor(c.getPromedioFinal())%></span></td><% } %>
                                            <td class="text-end">
                                                <a class="link-editar" href="SCalifs?tfMateria=<%= c.getIdMateria()%>&tfParcial=1">
                                                    <i class="bi bi-pencil-square me-1"></i>Editar
                                                </a>
                                            </td>
                                        </tr>
                                        <% } %>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                    <% } %>
                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
        <script>
            const txtBuscar = document.getElementById('txtBuscarAlumno');
            const items = document.querySelectorAll('.item-alumno');

            txtBuscar.addEventListener('input', () => {
                const filtro = txtBuscar.value.trim().toLowerCase();
                items.forEach(item => {
                    const coincide = item.dataset.nombre.includes(filtro);
                    item.style.display = coincide ? '' : 'none';
                });
            });
        </script>
    </body>
</html>
