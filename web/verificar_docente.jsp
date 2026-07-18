<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Verificar correo</title>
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
                <div class="card-header"><i class="bi bi-envelope-check me-2"></i>Verifica tu correo</div>
                <div class="card-body">
                    <p class="texto-info">Te enviamos un código de 6 dígitos. Revisa la consola del servidor
                        (el envío de correo está en modo de prueba) y cópialo aquí. El código vence en
                        <strong>120 segundos</strong>.</p>

                    <% if (request.getAttribute("error") != null) { %>
                    <p class="msg-error"><%= request.getAttribute("error")%></p>
                    <% } %>
                    <% if (request.getAttribute("mensaje") != null) { %>
                    <p class="msg-ok"><%= request.getAttribute("mensaje")%></p>
                    <% } %>

                    <p class="temporizador">Tiempo restante: <span id="reloj">02:00</span></p>

                    <form method="post" action="SVerificarDocente">
                        <div class="mb-3">
                            <label class="form-label">Código de 6 dígitos</label>
                            <input type="text" class="form-control" name="tfCodigo" placeholder="Código de 6 dígitos" maxlength="6" required />
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary-formal">Verificar</button>
                        </div>
                    </form>

                    <form method="post" action="SVerificarDocente" class="mt-3">
                        <input type="hidden" name="accion" value="Reenviar" />
                        <div class="d-grid">
                            <button type="submit" class="btn btn-outline-formal" id="btnReenviar" disabled>Reenviar código</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <script>
            let segundos = 120;
            const reloj = document.getElementById('reloj');
            const btnReenviar = document.getElementById('btnReenviar');

            const intervalo = setInterval(function () {
                segundos--;
                if (segundos <= 0) {
                    segundos = 0;
                    clearInterval(intervalo);
                    btnReenviar.disabled = false;
                    reloj.textContent = "El código venció";
                } else {
                    const m = String(Math.floor(segundos / 60)).padStart(2, '0');
                    const s = String(segundos % 60).padStart(2, '0');
                    reloj.textContent = m + ":" + s;
                }
            }, 1000);
        </script>
    </body>
</html>
