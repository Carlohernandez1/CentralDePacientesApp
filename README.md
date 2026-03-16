📘 Central de Pacientes
Sistema que administra la información de pacientes atendidos en distintas clínicas de la ciudad.
Permite registrar, consultar, actualizar, eliminar y listar pacientes utilizando una estructura de datos basada en listas simplemente enlazadas.

🎯 Objetivo
Brindar una forma organizada y eficiente de gestionar los datos de pacientes mediante operaciones básicas sobre una estructura lineal enlazada, acorde a los requerimientos del proyecto.

▶️ Cómo ejecutar la aplicación

Abra el proyecto en su entorno de desarrollo.
Ubique el archivo:

src/com/clinica/central/app/CentralDePacientesApp.java


Ejecute el método main.
En la consola aparecerá el menú principal del sistema.


🧩 Menú de interacción
Al ejecutar la aplicación, se mostrará lo siguiente:
=== Central de Pacientes ===
1. Registrar paciente
2. Buscar por ID
3. Actualizar paciente
4. Eliminar por ID
5. Listar todos
0. Salir

🔹 Opción 1 — Registrar paciente
El sistema solicitará:
ID:
Nombre:
Edad:
Clínica:

Tras ingresar los datos, el paciente quedará almacenado en la lista enlazada.

🔹 Opción 2 — Buscar por ID
Permite consultar un paciente escribiendo su identificador único.
Si existe, mostrará algo como:
Patient{id='101', nombre='Ana', edad=30, clinica='Clínica Norte'}


🔹 Opción 3 — Actualizar paciente
El sistema solicitará el ID del paciente y luego permitirá actualizar solo los datos que desee.
Cualquier campo puede dejarse vacío para no modificarlo.

🔹 Opción 4 — Eliminar paciente
Escriba el ID y, si existe, su registro será eliminado de la lista enlazada.

🔹 Opción 5 — Listar todos
Muestra todos los pacientes registrados, por ejemplo:
Listado de pacientes:
Patient{id='101', nombre='Ana', edad=30, clinica='Clínica Norte'}
Patient{id='102', nombre='Carlos', edad=45, clinica='Clínica Sur'}
Total: 2


🔹 Opción 0 — Salir
Finaliza la ejecución del sistema.

📑 Documentación incluida
En la carpeta docs/ se encuentran:

informe_tecnico.md — descripción del diseño y decisiones del sistema.
diagrama_plantuml.puml — diagrama de clases final del proyecto.


🗂️ Repositorio del proyecto
https://github.com/Carlohernandez1/CentralDePacientesApp
