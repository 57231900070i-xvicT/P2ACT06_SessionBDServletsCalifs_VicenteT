<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Iniciar sesión</title>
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
                <div class="card-header"><i class="bi bi-person-badge me-2"></i>Iniciar sesión</div>
                <div class="card-body">

                    <% if (request.getAttribute("error") != null) { %>
                    <p class="msg-error"><%= request.getAttribute("error")%></p>
                    <% } %>
                    <% if (request.getAttribute("mensaje") != null) { %>
                    <p class="msg-ok"><%= request.getAttribute("mensaje")%></p>
                    <% } %>

                    <form method="post" action="SLogin">
                        <div class="mb-3">
                            <label class="form-label">Correo</label>
                            <input type="email" class="form-control" name="tfCorreo" placeholder="Correo" required />
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Contraseña</label>
                            <input type="password" class="form-control" name="tfPassword" placeholder="Contraseña" required />
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary-formal">Entrar</button>
                        </div>
                    </form>

                    <p class="texto-enlace">¿No tienes cuenta? <a href="SRegistro">Regístrate</a></p>
                    <p class="texto-enlace"><a href="SIndex">Volver al inicio</a></p>
                </div>
            </div>
        </div>
    </body>
</html>
