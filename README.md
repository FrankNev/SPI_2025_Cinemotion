# Cinemotion — Sistema de Gestión de Cartelera y Autogestión de Entradas

> Trabajo Práctico Final — Seminario de Práctica de Informática  
> Universidad Siglo 21 | Alumno/Autor: Franco Neville

---

## Descripción

**Cinemotion** 🎬 es un sistema de escritorio desarrollado en Java que resuelve dos problemas centrales de la empresa:

- **Para los clientes**: elimina las largas filas, y los tiempos de espera asociados a ellas, permitiéndoles consultar la cartelera y comprar entradas de forma autónoma.
- **Para los empleados**: moderniza la gestión de películas y funciones, automatizando tareas redundantes como el control manual de ocupación y la disposición manual de películas y funciones en cartelera.

El sistema diferencia entre dos tipos de usuario (Cliente y Administrador) y adapta la interfaz según el rol detectado al iniciar sesión.

---

## Funcionalidades principales

### Cliente
- Registro con nombre de usuario y contraseña
- Consulta de cartelera con pósters de películas
- Selección de película, fecha, formato (2D / 3D / XD) y horario
- Visualización de disponibilidad de funciones en tiempo real
- Resumen de compra con cálculo de total
- Confirmación o cancelación de la compra
- La ocupación se actualiza automáticamente con cada compra confirmada

### ️Administrador (Encargado de Cartelera)
- Acceso a todas las funciones del cliente
- Alta, modificación y baja de películas

---

## ️Arquitectura

El sistema sigue el patrón **MVC (Modelo - Vista - Controlador)**:

```
src/main/
├── java/
│   ├── app/                    # Clase Main (punto de entrada JavaFX)
│   ├── Controlador/            # Controladores de cada pantalla
│   │   ├── ControladorLogin
│   │   ├── ControladorRegistro
│   │   ├── ControladorCartelera
│   │   ├── ControladorFunciones
│   │   └── ControladorCompra
│   └── Modelo/
│       ├── Entidades/          # Clases del dominio
│       │   ├── Pelicula
│       │   ├── Funcion
│       │   ├── FuncionHorario
│       │   ├── Formato
│       │   ├── Horario
│       │   ├── Usuario
│       │   └── Compra
│       ├── Dao/                # Acceso a datos (JDBC)
│       │   ├── ConexionABaseDeDatos
│       │   ├── PeliculaDAO
│       │   ├── FuncionDAO
│       │   └── UsuarioDAO
│       └── Util/
│           └── AlertaUtil
└── resources/
    └── vista/fxml/             # Archivos de interfaz (JavaFX FXML)
        ├── Login.fxml
        ├── Registro.fxml
        ├── Cartelera.fxml
        ├── Funciones.fxml
        └── ResumenCompra.fxml
```

---

## ️Tecnologías utilizadas

| Tecnología | Uso |
| :--- | :--- |
| Java | Lógica de negocio y backend |
| JavaFX + FXML | Interfaz gráfica de usuario |
| JDBC | Conexión con la base de datos |
| MySQL | Persistencia de datos |
| Maven | Gestión de dependencias y build |
| dotenv-java | Carga de variables de entorno desde `.env` |

---

## ️Requisitos previos

- **Java JDK 17** o superior
- **Apache NetBeans** (recomendado) o cualquier IDE compatible con Maven
- **MySQL Server** corriendo localmente (O en la nube si prefiere configurarlo)
- **Maven** (incluido en NetBeans)

---

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/FrankNev/SPI_2025_Cinemotion.git
cd SPI_2025_Cinemotion
```

### 2. Crear la base de datos

Ejecutar el script SQL incluido en la raíz del proyecto en tu cliente MySQL (MySQL Workbench, DBeaver, etc.):

```bash
# Desde MySQL Workbench o similar, ejecutar:
BDD_Sem. Practica_2025.sql
```

Este script crea todas las tablas e inserta datos de prueba iniciales.

### 3. Configurar las variables de entorno

Copiar el archivo de ejemplo y completar con tus datos:

```bash
cp .env.example .env
```

Editar el archivo `.env` con los datos de tu servidor MySQL local:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=bdd_spi_2025
DB_USER=tu_usuario
DB_PASSWORD=tu_contraseña
```


### 4. Compilar y ejecutar

Desde **Apache NetBeans**:
1. Abrir el proyecto (`File → Open Project`)
2. Click derecho sobre el proyecto → `Clean and Build`
3. Click en `Run` 

Desde **línea de comandos**:
```bash
mvn clean javafx:run
```

---

## Usuarios de prueba

Los siguientes usuarios se insertan automáticamente al ejecutar el script SQL:

| Tipo | Usuario | Contraseña |
| :--- | :--- | :--- |
| Administrador | `admin_cinemotion` | `admin456` |
| Cliente | `user_test_cliente` | `pass1234` |

---

## ️Estructura de la base de datos

El sistema utiliza 5 tablas relacionadas y 1 tabla independiente:

```
Pelicula ──< Funcion ──< FuncionHorario >── Formato
                                    └───── Horario
Usuario (tabla independiente)
```

- **Pelicula**: datos de cada película (título, duración, director, género, póster)
- **Funcion**: fecha de proyección asociada a una película
- **Formato**: tipo de proyección (2D, 3D, XD) y precio de entrada
- **Horario**: horario concreto de inicio
- **FuncionHorario**: evento concreto de proyección (combinación de función, formato y horario) con ocupación y disponibilidad
- **Usuario**: datos de clientes y administradores

---

## Demo en video (3 min)

Ver el sistema funcionando en el siguiente enlace:

[![Ver Demo](https://img.shields.io/badge/▶%20Ver%20demo-YouTube-red?style=for-the-badge&logo=youtube)](https://youtu.be/4IGFKicaO8I)

---

*Desarrollado como Trabajo Práctico Final — Seminario de Práctica de Informática, Universidad Siglo 21 — 2025*
