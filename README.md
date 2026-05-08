# Directorio de Autores - UDB Virtual
**Experiencia de Aprendizaje 2 | Desafio 2 (20%)**
Tecnologia: Java EE - JSF 2.0 - Hibernate - MySQL - Bootstrap

## Division del trabajo

| # | Integrante | Responsabilidad | Estado |
|---|------------|-----------------|--------|
| 1 | Diego | BD + POJOs + Persistencia | Completo |
| 2 | Nelson | AuthorModel + Validador telefono | Pendiente |
| 3 | Jorge | ManagedBean / Controller | Pendiente |
| 4 | Neftali | Vista XHTML + AJAX | Pendiente |
| 5 | Jimmy | Bootstrap + Integracion + Pruebas | Pendiente |

## Paso 1 - Configurar la base de datos

Ejecutar en MySQL Workbench:
- Abrir el archivo authors_db.sql
- Ejecutar todo el script

## Paso 2 - Configurar conexion

Editar context.xml en Web Pages/META-INF/:
- Cambiar username por tu usuario de MySQL
- Cambiar password por tu password de MySQL

## Paso 3 - Abrir el proyecto

- Abrir NetBeans
- File -> Open Project
- Seleccionar la carpeta DirectorioAutores
- Click en Clean and Build

## Instrucciones por integrante

### Nelson - AuthorModel + Validador
- Implementar todos los metodos en model/dao/AuthorModel.java
- Implementar validator/SVPhoneValidator.java
- Regex del telefono salvadoreno: ^[2367]\d{3}-\d{4}$

### Jorge - ManagedBean
- Implementar controller/AuthorBean.java
- Agregar @ManagedBean y @ViewScoped
- Conectar vista con AuthorModel y LiteraryGenreModel

### Neftali - Vista XHTML
- Crear index.xhtml en Web Pages segun el mockup
- Implementar 2 controles AJAX:
  1. Filtro por genero con selectOneMenu
  2. Boton Contar con outputText

### Jimmy - Integracion
- Aplicar Bootstrap al XHTML
- Integrar todos los modulos
- Realizar pruebas del CRUD completo

## Notas importantes
- La unidad de persistencia se llama AuthorsPU - no cambiar
- El telefono usa formato salvadoreno: ####-#### prefijos 2,3,6,7
- Se requieren minimo 2 operaciones AJAX en la vista
