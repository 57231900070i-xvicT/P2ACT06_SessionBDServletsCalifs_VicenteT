<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registro de docente</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>
        <nav class="navbar navbar-formal">
            <div class="container">
                <a class="navbar-brand" href="index.jsp"><i class="bi bi-mortarboard-fill me-2"></i>Sistema de Calificaciones</a>
            </div>
        </nav>

        <div class="container">
            <div class="card card-formal">
                <div class="card-header"><i class="bi bi-person-plus me-2"></i>Registro de docente</div>
                <div class="card-body">

                    <% if (request.getAttribute("error") != null) { %>
                    <p class="msg-error"><%= request.getAttribute("error")%></p>
                    <% } %>

                    <form method="post" action="SRegistro">
                        <div class="mb-3">
                            <label class="form-label">Nombre(s)</label>
                            <input type="text" class="form-control" name="tfNombres" placeholder="Nombre(s)" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Apellido paterno</label>
                            <input type="text" class="form-control" name="tfApellidoP" placeholder="Apellido paterno" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Apellido materno</label>
                            <input type="text" class="form-control" name="tfApellidoM" placeholder="Apellido materno" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Correo</label>
                            <input type="email" class="form-control" name="tfCorreo" placeholder="Correo" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Contraseña</label>
                            <input type="password" class="form-control" name="tfPassword" placeholder="Contraseña" minlength="6" required />
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary-formal">Registrarme</button>
                        </div>
                    </form>

                    <p class="texto-enlace">¿Ya tienes cuenta? <a href="login_usuario.jsp">Inicia sesión</a></p>
                </div>
            </div>
        </div>
    </body>
</html>
