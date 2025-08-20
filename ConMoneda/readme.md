💰 Conversor de Monedas Alura
Un conversor de monedas simple pero potente desarrollado en Java que utiliza la API de ExchangeRate-API para obtener tasas de cambio en tiempo real.

🚀 Características
Conversión entre múltiples monedas (USD, ARS, BRL, COP)

Interfaz de línea de comandos intuitiva

Tasas de cambio actualizadas en tiempo real

Manejo de errores robusto

Fácil de extender con nuevas monedas

📋 Requisitos Previos
Java JDK 11 o superior

VS Code con Extension Pack for Java

Cuenta en ExchangeRate-API (gratuita)

Conexión a internet para obtener tasas de cambio

🛠️ Instalación y Configuración
Clona o descarga este proyecto

bash
git clone <url-del-repositorio>
cd ConversorMoneda
Configura tu API Key

Regístrate en ExchangeRate-API

Obtén tu API key gratuita

En el archivo src/ConversorApp.java, reemplaza "TU_API_KEY" con tu key real:

java
private static final String API_KEY = "tu_api_key_aqui";
Ejecuta la aplicación

Abre el proyecto en VS Code

Ejecuta el archivo ConversorApp.java (clic en "Run" o F5)

🎮 Uso
Al ejecutar la aplicación, verás un menú con opciones:

text
✅ Conversor de Monedas Alura
1) USD → ARS (Peso Argentino)
2) ARS → USD
3) USD → BRL (Real Brasileño)
4) BRL → USD
5) USD → COP (Peso Colombiano)
6) Salir
Elija una opción: 
Selecciona una opción (1-5) para convertir monedas

Ingresa la cantidad a convertir cuando se te solicite

Verás el resultado de la conversión inmediatamente

El programa continuará hasta que selecciones la opción 6 (Salir)