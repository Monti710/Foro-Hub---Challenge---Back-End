# 📖 ForoHub - API REST Challenge (Alura Latam)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MariaDB](https://img.shields.io/badge/MariaDB-003545?style=for-the-badge&logo=mariadb&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)

**ForoHub** es una API REST diseñada para replicar el funcionamiento de un foro de discusión. Este proyecto fue desarrollado como parte del desafío backend de **Oracle Next Education (ONE)** en conjunto con **Alura Latam**, aplicando las mejores prácticas de desarrollo, seguridad y persistencia de datos.

---

## 🚀 Funcionalidades Principales

* **Gestión de Tópicos (CRUD):** Registro, listado paginado, consulta detallada, actualización y eliminación de hilos de discusión.
* **Autenticación y Seguridad:** Implementación de **Spring Security** con una arquitectura **Stateless**.
* **Token JWT:** Emisión de tokens **JSON Web Token** para el acceso seguro a los endpoints protegidos.
* **Persistencia de Datos:** Uso de **Spring Data JPA** con el motor de base de datos **MariaDB**.
* **Migraciones:** Control de versiones de la base de datos mediante **Flyway**.
* **Validaciones:** Integridad de datos asegurada mediante anotaciones de Bean Validation (`@Valid`).

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3
* **Seguridad:** Spring Security & Auth0 JWT
* **Base de Datos:** MariaDB
* **Gestión de Migraciones:** Flyway
* **Documentación de Formato:** Markdown

---

## 📋 Documentación de Endpoints

### 🔐 Autenticación
| Método | Endpoint | Cuerpo (JSON) | Descripción |
| :--- | :--- | :--- | :--- |
| `POST` | `/login` | `{"login": "usuario", "clave": "123456"}` | Genera el token JWT. |

### 💬 Gestión de Tópicos (Requiere Token Bearer)
| Método | Endpoint | Descripción | Estado HTTP Exitoso |
| :--- | :--- | :--- | :--- |
| `POST` | `/topicos` | Registra un nuevo tópico. | `201 Created` |
| `GET` | `/topicos` | Listado paginado de tópicos. | `200 OK` |
| `GET` | `/topicos/{id}` | Detalle de un tópico específico. | `200 OK` |
| `PUT` | `/topicos/{id}` | Actualización de un tópico. | `200 OK` |
| `DELETE` | `/topicos/{id}` | Eliminación física de un tópico. | `204 No Content` |

---

## ⚙️ Configuración e Instalación

1.  **Clonar el proyecto:**
    ```bash
    git clone [https://github.com/tu-usuario/ForoHub-Challenge.git](https://github.com/tu-usuario/ForoHub-Challenge.git)
    ```

2.  **Configurar Base de Datos:**
    Crea la base de datos `ForoHub` en MariaDB y configura el archivo `src/main/resources/application.properties`:
    ```properties
    spring.datasource.url=jdbc:mariadb://localhost:3306/ForoHub
    spring.datasource.username=tu_usuario
    spring.datasource.password=tu_password
    
    # Secreto para JWT
    api.security.secret=${JWT_SECRET:mi_clave_secreta_123}
    ```

3.  **Ejecutar:**
    Puedes usar tu IDE favorito o ejecutar por terminal:
    ```bash
    mvn spring-boot:run
    ```

---

## 🧪 Pruebas de Usuario

Para interactuar con la API, se debe enviar el token en el encabezado de la solicitud:
1.  Realiza un `POST` a `/login` para recibir el token.
2.  Copia el token y agrégalo en la pestaña **Auth > Bearer Token** de tu cliente REST (Insomnia/Postman).

---

## 👤 Autor
Desarrollado por **Ismael Montiel**.  
*Desafío propuesto por Alura Latam y Oracle.*