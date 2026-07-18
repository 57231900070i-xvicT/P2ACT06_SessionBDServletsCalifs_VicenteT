<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Materia"%>
<%@page import="modelo.Calificacion"%>
<%@page import="java.util.ArrayList"%>

<%!
    private String generarSelectCalificacion(String name, Double valor) {
        StringBuilder sb = new StringBuilder();
        sb.append("<select name=\"").append(name).append("\" class=\"form-select form-select-sm select-calificacion\">");
        sb.append("<option value=\"\"").append(valor == null ? " selected" : "").append(">--</option>");
        for (int i = 7; i <= 10; i++) {
            boolean seleccionada = valor != null && valor.intValue() == i;
            sb.append("<option value=\"").append(i).append("\"")
              .append(seleccionada ? " selected" : "")
              .append(">").append(i).append("</option>");
        }
        sb.append("</select>");
        return sb.toString();
    }
%>

<%
    ArrayList<Materia> materias = (ArrayList<Materia>) request.getAttribute("materias");
    ArrayList<Calificacion> calificaciones = (ArrayList<Calificacion>) request.getAttribute("calificaciones");
    Integer idMateriaSel = (Integer) request.getAttribute("idMateriaSel");
    Integer parcialSel = (Integer) request.getAttribute("parcialSel");
    if (parcialSel == null) {
        parcialSel = 1;
    }
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Calificaciones</title>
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
                <div class="card-header"><i class="bi bi-clipboard-data me-2"></i>Generar lista de calificaciones</div>
                <div class="card-body">
                    <form method="get" action="SCalifs" class="row g-3 align-items-end">
                        <div class="col-md-6">
                            <label class="form-label">Materia</label>
                            <select name="tfMateria" class="form-select" required>
                                <option value="">-- Selecciona una materia --</option>
                                <% for (Materia m : materias) { %>
                                <option value="<%= m.getId()%>" <%= (idMateriaSel != null && idMateriaSel == m.getId()) ? "selected" : ""%>>
                                    <%= m.getNombreMateria()%>
                                </option>
                                <% } %>
                            </select>
                        </div>

                        <div class="col-md-3">
                            <label class="form-label">Parcial</label>
                            <select name="tfParcial" class="form-select" required>
                                <option value="1" <%= (parcialSel == 1) ? "selected" : ""%>>Parcial 1</option>
                                <option value="2" <%= (parcialSel == 2) ? "selected" : ""%>>Parcial 2</option>
                                <option value="3" <%= (parcialSel == 3) ? "selected" : ""%>>Parcial 3</option>
                            </select>
                        </div>

                        <div class="col-md-3">
                            <button type="submit" class="btn btn-primary-formal w-100">Ver / seleccionar</button>
                        </div>
                    </form>

                    <% if (idMateriaSel != null) { %>
                    <div class="d-flex gap-2 mt-3">
                        <form method="post" action="SCalifs" class="flex-fill">
                            <input type="hidden" name="accion" value="Generar" />
                            <input type="hidden" name="tfMateria" value="<%= idMateriaSel%>" />
                            <input type="hidden" name="tfParcial" value="<%= parcialSel%>" />
                            <button class="btn btn-outline-formal w-100" type="submit">Generar lista</button>
                        </form>
                        <form method="post" action="SCalifs" class="flex-fill">
                            <input type="hidden" name="accion" value="Actualizar" />
                            <input type="hidden" name="tfMateria" value="<%= idMateriaSel%>" />
                            <input type="hidden" name="tfParcial" value="<%= parcialSel%>" />
                            <button class="btn btn-outline-formal w-100" type="submit">Actualizar lista</button>
                        </form>
                    </div>
                    <% } %>
                </div>
            </div>

            <% if (idMateriaSel != null && calificaciones != null) { %>
            <form method="post" action="SCalifs">
                <input type="hidden" name="accion" value="Guardar" />
                <input type="hidden" name="tfMateria" value="<%= idMateriaSel%>" />
                <input type="hidden" name="tfParcial" value="<%= parcialSel%>" />
                <input type="hidden" name="tfNLs" value="<%
                    StringBuilder nls = new StringBuilder();
                    for (Calificacion c : calificaciones) {
                        if (nls.length() > 0) nls.append(",");
                        nls.append(c.getNLAlumno());
                    }
                    out.print(nls.toString());
                %>" />

                <div class="tabla-formal-wrap">
                    <table class="table tabla-formal align-middle mb-0">
                        <caption>Capturando Parcial <%= parcialSel%> <span class="text-muted small">(escala de 7 a 10)</span></caption>
                        <thead>
                            <tr>
                                <th>NL</th>
                                <th>Alumno</th>
                                <th>P1</th>
                                <th>P2</th>
                                <th>P3</th>
                                <th>Promedio</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if (calificaciones.isEmpty()) { %>
                            <tr><td colspan="6">Todavía no hay alumnos en esta lista. Presiona "Generar lista".</td></tr>
                            <% } %>
                            <% for (Calificacion c : calificaciones) { %>
                            <tr>
                                <td><%= c.getNLAlumno()%></td>
                                <td><%= c.getNombreAlumno()%></td>

                                <td><%= (parcialSel == 1)
                                        ? generarSelectCalificacion("cal_" + c.getNLAlumno(), c.getP1())
                                        : (c.getP1() != null ? c.getP1() : "-")%></td>

                                <td><%= (parcialSel == 2)
                                        ? generarSelectCalificacion("cal_" + c.getNLAlumno(), c.getP2())
                                        : (c.getP2() != null ? c.getP2() : "-")%></td>

                                <td><%= (parcialSel == 3)
                                        ? generarSelectCalificacion("cal_" + c.getNLAlumno(), c.getP3())
                                        : (c.getP3() != null ? c.getP3() : "-")%></td>

                                <td><%= (c.getPromedioFinal() != null) ? c.getPromedioFinal() : "-"%></td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>

                    <% if (!calificaciones.isEmpty()) { %>
                    <div class="text-center mt-4">
                        <button class="btn btn-primary-formal px-4" type="submit">Guardar Parcial <%= parcialSel%></button>
                    </div>
                    <% } %>
                </div>
            </form>
            <% } %>

        </div>
    </body>
</html>
