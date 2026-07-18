<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sistema de Calificaciones</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="estilo/styles.css">
    </head>
    <body>
        <nav class="navbar navbar-formal">
            <div class="container">
                <span class="navbar-brand"><i class="bi bi-mortarboard-fill me-2"></i>Sistema de Calificaciones</span>
            </div>
        </nav>

        <div class="container">
            <div id="bienvenida" class="card mt-5 mx-auto" style="max-width: 900px;">
                <div class="card-body text-center py-5 px-4 px-md-5">
                    <i class="bi bi-bank text-primary-formal" style="font-size: 3rem;"></i>
                    <h1 class="mt-3 mb-2">Bienvenido al Sistema de Calificaciones</h1>
                    <p class="text-muted mb-4 col-lg-8 mx-auto">
                        Plataforma institucional para la administración de materias, el control de alumnos
                        y la captura de calificaciones por parcial, con seguimiento del desempeño académico
                        en un solo lugar.
                    </p>

                    <div class="row g-3 mb-4 text-start">
                        <div class="col-md-4">
                            <div class="p-3 h-100 border rounded-3">
                                <i class="bi bi-journal-check text-primary-formal fs-4"></i>
                                <h6 class="mt-2 mb-1">Gestión de materias</h6>
                                <p class="small text-muted mb-0">Alta, edición y control de asignaturas.</p>
                            </div>
                        </div>
                        <div class="col-md-4">
                            <div class="p-3 h-100 border rounded-3">
                                <i class="bi bi-people text-primary-formal fs-4"></i>
                                <h6 class="mt-2 mb-1">Control de alumnos</h6>
                                <p class="small text-muted mb-0">Registro y verificación de cuentas por correo.</p>
                            </div>
                        </div>
                        <div class="col-md-4">
                            <div class="p-3 h-100 border rounded-3">
                                <i class="bi bi-clipboard-data text-primary-formal fs-4"></i>
                                <h6 class="mt-2 mb-1">Calificaciones</h6>
                                <p class="small text-muted mb-0">Captura y consulta por parcial y materia.</p>
                            </div>
                        </div>
                    </div>

                    <div class="d-grid gap-2 col-md-8 mx-auto">
                        <a class="btn btn-primary-formal btn-lg" href="SLogin">
                            <i class="bi bi-person-badge me-2"></i>Iniciar sesión
                        </a>
                        <a class="btn btn-outline-formal btn-lg" href="SRegistro">
                            <i class="bi bi-person-plus me-2"></i>Crear una cuenta
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
