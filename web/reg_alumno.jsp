<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Crear cuenta de alumno</title>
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
                <div class="card-header"><i class="bi bi-person-plus me-2"></i>Crear cuenta de alumno</div>
                <div class="card-body">
                    <p class="texto-info">Tu docente debe haberte dado de alta antes de crear tu cuenta.
                        Solo necesitas tu correo y una contraseña; tus datos personales se tomarán
                        automáticamente del registro que hizo tu docente.</p>

                    <% if (request.getAttribute("error") != null) { %>
                    <p class="msg-error"><%= request.getAttribute("error")%></p>
                    <% } %>

                    <form method="post" action="SRegistroAlumno">
                        <div class="mb-3">
                            <label class="form-label">Correo</label>
                            <input type="email" class="form-control" name="tfCorreo" placeholder="Correo"
                                   value="<%= request.getAttribute("correo") != null ? request.getAttribute("correo") : ""%>" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Contraseña</label>
                            <input type="password" class="form-control" name="tfPassword" placeholder="Contraseña" minlength="6" required />
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary-formal">Crear cuenta</button>
                        </div>
                    </form>

                    <p class="texto-enlace">¿Ya tienes cuenta? <a href="login_usuario.jsp">Inicia sesión</a></p>
                </div>
            </div>
        </div>
    </body>
</html>
