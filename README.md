# starWarsJwtApi
Repositorio con Api Restful con personajes de Star Wars

#Instrucciones
- git clone https://github.com/Dev-JezEL/starWarsJwtApi.git
- mvn clean install
- Se utiliza un base de datos H2 en memoria

#Peticion de auth generar un JWT
- POST
http://localhost:8080/authenticate
Payload:
{
    "username": "secretKeyStarWarsApi",
    "password": "password"
}

Nota: El username se configura en el archivo properties y/o yaml.
Debe ser el mismo que se envia en la petición al archivo de propiedades configurado.

#Peticion de prueba para configuracion JWT
- GET
http://localhost:8080/hello
Headers: 
Authorization: Bearer ...

#1. Registrar informacion de personajes de Star Wars
- POST
http://localhost:8080/api/v1/starwars/people
Headers: 
Authorization: Bearer ...
- Se agrega el JSON como Payload dentro del Body 
(Compartido en el repositorio personajes_StarWars.json)

#2. Consultar todos los personajes de Star Wars
- GET
http://localhost:8080/api/v1/starwars/people?page=0&size=3
Headers: 
Authorization: Bearer ...

#3. Consultar personajes de Star Wars por identificador
- GET
http://localhost:8080/api/v1/starwars/people/1
Headers: 
Authorization: Bearer ...

#4. Consultar personajes de Star Wars por name, homeworld, gender y hairColor
- GET
http://localhost:8080/api/v1/starwars/search/Leia Organa/Alderaan/Female/Brown
Headers: 
Authorization: Bearer ...

#Se comparte archivos o recursos
-personajes_StarWars.json

#Comentarios finales
Nota: Cada que se detiene el servicio y ejecuta, es necesario cargar los personajes de StarWars ya que como se utiliza una base de datos en memoria esta se limpia y vuelve a generar al reiniciar o iniciar el componente.
Esto no pasaría si utilizas una bd de datos permatente configurando la conexión por ejemplo a un server de mysql.