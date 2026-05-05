package com.example.fase3app.data

import com.example.fase3app.model.Category
import com.example.fase3app.model.ClientProfile
import com.example.fase3app.model.ProjectAction
import com.example.fase3app.model.ProjectPhase
import com.example.fase3app.model.Requirement
import com.example.fase3app.model.Service
import com.example.fase3app.model.User

class AppRepository {

    fun login(email: String, password: String): Boolean {
        return email.isNotBlank() && password.length >= 4
    }

    fun getUser(): User {
        return User(
            name = "Cliente Demo",
            email = "cliente@empresa.com",
            loyaltyLevel = "Alta",
            sector = "Servicios digitales"
        )
    }

    fun getServices(): List<Service> {
        return listOf(
            Service(
                id = 1,
                title = "Consulta de servicios",
                shortDescription = "Visualiza lo que ofrece la empresa.",
                longDescription = "Permite explorar productos y servicios, categorías, beneficios y condiciones de contratación.",
                category = "Funcionalidad",
                estimatedTime = "Media",
                priority = "Alta"
            ),
            Service(
                id = 2,
                title = "Seguimiento de solicitudes",
                shortDescription = "Consulta el estado de tus procesos.",
                longDescription = "Muestra el avance de solicitudes, atención, tiempos estimados y notificaciones asociadas.",
                category = "UX",
                estimatedTime = "Alta",
                priority = "Alta"
            ),
            Service(
                id = 3,
                title = "Notificaciones inteligentes",
                shortDescription = "Recibe avisos y alertas relevantes.",
                longDescription = "Envía avisos automáticos sobre cambios, promociones, recordatorios y eventos importantes de la empresa.",
                category = "Tecnología",
                estimatedTime = "Media",
                priority = "Media"
            ),
            Service(
                id = 4,
                title = "Atención al cliente",
                shortDescription = "Canal directo de soporte.",
                longDescription = "Integra una vía de contacto rápida para resolver dudas, incidencias y solicitudes especiales.",
                category = "Marca",
                estimatedTime = "Baja",
                priority = "Alta"
            )
        )
    }

    fun getMission(): String {
        return "Brindar una solución digital accesible, ágil y confiable que fortalezca la relación entre la empresa y sus clientes."
    }

    fun getVision(): String {
        return "Posicionarnos como una empresa innovadora y referente en experiencia digital dentro de nuestro sector."
    }

    fun getProjectPhases(): List<ProjectPhase> {
        return listOf(
            ProjectPhase(
                title = "Análisis de requerimientos",
                description = "Entrevistas con directivos, personal de servicio y clientes potenciales. Revisión de procesos de la empresa para detectar oportunidades y definir requerimientos alcanzables.",
                estimatedDates = "Semana 1 - Semana 2",
                deliverable = "Listado de requerimientos alcanzables y posibles para el proyecto"
            ),
            ProjectPhase(
                title = "Diseño de solución",
                description = "Clasificación de requerimientos funcionales y de diseño. Elaboración del diagrama de navegación de la app y definición de entradas y salidas.",
                estimatedDates = "Semana 3 - Semana 4",
                deliverable = "Documento de diseño de solución"
            ),
            ProjectPhase(
                title = "Construcción",
                description = "Programación de componentes, pantallas y diseño visual alineado a la identidad gráfica de la empresa. Documentación del código para futuras mejoras.",
                estimatedDates = "Semana 5 - Semana 8",
                deliverable = "Archivos de programación y archivos de diseño editables"
            ),
            ProjectPhase(
                title = "Pruebas",
                description = "Pruebas funcionales en simuladores y revisión de integración entre componentes de la app.",
                estimatedDates = "Semana 9",
                deliverable = "Prototipos funcionales y resultados de pruebas"
            ),
            ProjectPhase(
                title = "Integración",
                description = "Integración final de prototipos funcionales y de diseño en una sola app, validando conexión entre componentes y servicios.",
                estimatedDates = "Semana 10",
                deliverable = "App completa y funcional"
            )
        )
    }

    fun getCategories(): List<Category> {
        return listOf(
            Category(
                name = "Diseño",
                description = "Interfaz visual, colores, experiencia gráfica de la app.",
                priority = "Media",
                complexity = "Media"
            ),
            Category(
                name = "Concepto de marca",
                description = "Identidad, coherencia visual y posicionamiento.",
                priority = "Media",
                complexity = "Baja"
            ),
            Category(
                name = "Funcionalidad",
                description = "Login, navegación, servicios y acciones principales.",
                priority = "Alta",
                complexity = "Alta"
            ),
            Category(
                name = "Tecnología",
                description = "Compatibilidad, rendimiento y seguridad.",
                priority = "Alta",
                complexity = "Alta"
            ),
            Category(
                name = "Experiencia de usuario",
                description = "Fluidez, facilidad de uso y rapidez.",
                priority = "Alta",
                complexity = "Media"
            )
        )
    }

    fun getProjectActions(): List<ProjectAction> {
        return listOf(
            ProjectAction(
                name = "Entrevistar a directivos",
                startDate = "Semana 1",
                endDate = "Semana 1",
                dependency = "Inicio del proyecto",
                complexity = "Media"
            ),
            ProjectAction(
                name = "Entrevistar personal de servicio",
                startDate = "Semana 1",
                endDate = "Semana 2",
                dependency = "Entrevistas iniciales",
                complexity = "Media"
            ),
            ProjectAction(
                name = "Entrevistar clientes potenciales",
                startDate = "Semana 2",
                endDate = "Semana 2",
                dependency = "Definición de perfil de cliente",
                complexity = "Media"
            ),
            ProjectAction(
                name = "Clasificar requerimientos",
                startDate = "Semana 3",
                endDate = "Semana 3",
                dependency = "Análisis de entrevistas",
                complexity = "Alta"
            ),
            ProjectAction(
                name = "Diseñar navegación de la app",
                startDate = "Semana 3",
                endDate = "Semana 4",
                dependency = "Clasificación de requerimientos",
                complexity = "Alta"
            ),
            ProjectAction(
                name = "Programar pantallas y componentes",
                startDate = "Semana 5",
                endDate = "Semana 8",
                dependency = "Documento de diseño",
                complexity = "Alta"
            ),
            ProjectAction(
                name = "Realizar pruebas funcionales",
                startDate = "Semana 9",
                endDate = "Semana 9",
                dependency = "Construcción terminada",
                complexity = "Media"
            ),
            ProjectAction(
                name = "Integración final de la app",
                startDate = "Semana 10",
                endDate = "Semana 10",
                dependency = "Pruebas completas",
                complexity = "Alta"
            )
        )
    }

    fun getRequirements(): List<Requirement> {
        return listOf(
            Requirement(
                title = "Registro e inicio de sesión",
                type = "Funcional",
                description = "Permitir que los usuarios accedan a la app de manera segura.",
                feasibility = "Alcanzable"
            ),
            Requirement(
                title = "Visualización de servicios",
                type = "Funcional",
                description = "Mostrar productos o servicios disponibles con descripción clara.",
                feasibility = "Alcanzable"
            ),
            Requirement(
                title = "Navegación intuitiva",
                type = "Diseño",
                description = "Organizar pantallas y accesos para facilitar el uso.",
                feasibility = "Alcanzable"
            ),
            Requirement(
                title = "Identidad visual coherente",
                type = "Diseño",
                description = "Usar colores, tipografías y estilo alineados a la marca.",
                feasibility = "Posible"
            ),
            Requirement(
                title = "Notificaciones",
                type = "Funcional",
                description = "Informar al usuario sobre cambios, avisos o acciones importantes.",
                feasibility = "Posible"
            )
        )
    }

    fun getClientProfile(): ClientProfile {
        return ClientProfile(
            sector = "Servicios digitales",
            clientType = "Clientes que buscan soluciones rápidas y accesibles desde el móvil",
            purchaseLevel = "Medio - Alto",
            preferences = "Facilidad de uso, rapidez, atención inmediata",
            loyalty = "Alta"
        )
    }
}