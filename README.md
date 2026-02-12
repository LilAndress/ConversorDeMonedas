💱 Conversor de Monedas en Java

Aplicación de consola desarrollada en Java que permite convertir monedas en tiempo real utilizando la API ExchangeRate-API, consumida mediante HttpClient, y procesando la respuesta JSON con la biblioteca Gson.

🚀 Tecnologías utilizadas

Java 17+

HttpClient

HttpRequest

HttpResponse

Gson (Google)

ExchangeRate API

🌎 Monedas disponibles

El programa permite convertir entre las siguientes monedas:

USD - Dólar estadounidense

ARS - Peso argentino

BRL - Real brasileño

COP - Peso colombiano

BOB - Boliviano boliviano

CLP - Peso chileno

📌 Funcionalidades

✔ Menú interactivo en consola
✔ Consumo de API REST en tiempo real
✔ Conversión dinámica de monedas
✔ Filtrado de monedas usando "Currency Code"
✔ Procesamiento de JSON con Gson
✔ Uso de HttpClient, HttpRequest y HttpResponse

🧠 Cómo funciona

El usuario selecciona una opción del menú.

Se realiza una solicitud GET a la API usando HttpClient.

La API responde con un JSON que contiene las tasas de cambio.

Gson convierte el JSON en un objeto Java.

Se obtiene la tasa de cambio desde conversion_rates.

Se calcula y muestra el resultado.
