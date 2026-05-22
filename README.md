# Docker Final Project

## Descripción

Proyecto de arquitectura de microservicios utilizando:

Java
Python
Node.js
MySQL
Docker
Docker Compose

La solución implementa comunicación entre contenedores usando:
nombres de servicio Docker
IPs fijas
red bridge personalizada

---


# Requisitos

Docker
Docker Compose

---

# Ejecución

Clonar repositorio:

bash
git clone URL_DEL_REPOSITORIO


Entrar al proyecto:

bash
cd docker-final-project


Levantar contenedores:

bash
docker compose up --build



# Endpoints

## Java

txt
http://localhost:8080/students


Obtiene estudiantes desde MySQL.


## Python

txt
http://localhost:5000/stats


Obtiene estadísticas de estudiantes.

---

## Node

txt
http://localhost:3000/report


Genera reporte integrando Java y Python.

---

# Características implementadas

Dockerfiles independientes
Docker Compose
Red bridge personalizada
IPs fijas
Persistencia de datos
Healthchecks
Comunicación entre microservicios
Inicialización automática de MySQL
Volúmenes Docker


# Red Docker

Subnet:
txt
172.20.0.0/16

Gateway:
txt
172.20.0.1


---

# Persistencia

Se utiliza un volumen Docker:

txt
mysql_data


para mantener los datos incluso al reiniciar contenedores.

---

# Autor

Proyecto académico Docker y Microservicios.