<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String tipoSel = (String) request.getAttribute("tipoSel");
    if (tipoSel == null) {
        tipoSel = "Docente";
    }
    Boolean docenteExisteAttr = (Boolean) request.getAttribute("docenteExiste");
    boolean docenteExiste = docenteExisteAttr != null && docenteExisteAttr;
    if (docenteExiste) {
        tipoSel = "Alumno";
    }
    boolean esAlumno = "Alumno".equals(tipoSel);
%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Crear cuenta</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>
        <nav class="navbar navbar-formal">
            <div class="container">
                <a class="navbar-brand" href="SIndex"><i class="bi bi-mortarboard-fill me-2"></i>Sistema de Calificaciones</a>
            </div>
        </nav>

        <div class="container">
            <div class="card card-formal">
                <div class="card-header"><i class="bi bi-person-plus me-2"></i>Crear cuenta</div>
                <div class="card-body">

                    <% if (docenteExiste) { %>
                    <p class="texto-info">
                        <i class="bi bi-info-circle me-1"></i>El registro de docente ya no está disponible
                        (ya existe una cuenta de docente en el sistema). Solo se puede crear cuenta de alumno.
                    </p>
                    <% } else { %>
                    <div class="btn-group w-100 mb-4" role="group">
                        <button type="button" class="btn btn-tipo-toggle <%= !esAlumno ? "active" : ""%>" data-tipo="Docente">
                            <i class="bi bi-person-badge me-1"></i>Soy docente
                        </button>
                        <button type="button" class="btn btn-tipo-toggle <%= esAlumno ? "active" : ""%>" data-tipo="Alumno">
                            <i class="bi bi-mortarboard me-1"></i>Soy alumno
                        </button>
                    </div>
                    <% } %>

                    <% if (request.getAttribute("error") != null) { %>
                    <p class="msg-error"><%= request.getAttribute("error")%></p>
                    <% } %>

                    <p id="ayudaAlumno" class="texto-info" style="display:<%= esAlumno ? "block" : "none"%>;">
                        Tu docente debe haberte dado de alta antes de crear tu cuenta. Solo necesitas tu
                        correo y una contraseña; tus datos personales se toman automáticamente del
                        registro que hizo tu docente.
                    </p>

                    <form method="post" action="SRegistro" id="formRegistro">
                        <input type="hidden" name="tipo" id="tfTipo" value="<%= tipoSel%>" />

                        <div id="camposDocente" style="display:<%= esAlumno ? "none" : "block"%>;">
                            <div class="mb-3">
                                <label class="form-label">Nombre(s)</label>
                                <input type="text" class="form-control" name="tfNombres" placeholder="Nombre(s)"
                                       value="<%= request.getParameter("tfNombres") != null ? request.getParameter("tfNombres") : ""%>" />
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Apellido paterno</label>
                                <input type="text" class="form-control" name="tfApellidoP" placeholder="Apellido paterno"
                                       value="<%= request.getParameter("tfApellidoP") != null ? request.getParameter("tfApellidoP") : ""%>" />
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Apellido materno</label>
                                <input type="text" class="form-control" name="tfApellidoM" placeholder="Apellido materno"
                                       value="<%= request.getParameter("tfApellidoM") != null ? request.getParameter("tfApellidoM") : ""%>" />
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Correo</label>
                            <input type="email" class="form-control" name="tfCorreo" placeholder="Correo"
                                   value="<%= request.getParameter("tfCorreo") != null ? request.getParameter("tfCorreo") : ""%>" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Contraseña</label>
                            <input type="password" class="form-control" name="tfPassword" placeholder="Contraseña" minlength="6" required />
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary-formal">Crear cuenta</button>
                        </div>
                    </form>

                    <p class="texto-enlace mt-3">¿Ya tienes cuenta? <a href="SLogin">Inicia sesión</a></p>
                </div>
            </div>
        </div>

        <script>
            const botones = document.querySelectorAll('.btn-tipo-toggle');
            const camposDocente = document.getElementById('camposDocente');
            const ayudaAlumno = document.getElementById('ayudaAlumno');
            const tfTipo = document.getElementById('tfTipo');
            const nombres = document.querySelector('[name="tfNombres"]');
            const apellidoP = document.querySelector('[name="tfApellidoP"]');
            const apellidoM = document.querySelector('[name="tfApellidoM"]');

            function aplicarTipo(tipo) {
                const esAlumno = tipo === 'Alumno';
                camposDocente.style.display = esAlumno ? 'none' : 'block';
                ayudaAlumno.style.display = esAlumno ? 'block' : 'none';
                tfTipo.value = tipo;
                [nombres, apellidoP, apellidoM].forEach(campo => {
                    campo.required = !esAlumno;
                });
                botones.forEach(b => b.classList.toggle('active', b.dataset.tipo === tipo));
            }

            botones.forEach(boton => {
                boton.addEventListener('click', () => aplicarTipo(boton.dataset.tipo));
            });

            aplicarTipo(tfTipo.value);
        </script>
    </body>
</html>
