# 🚀 FacilPass

- ✅ Repositorio

https://github.com/RolandMartinez/fullpass

✨**Tecnologías usadas**

- ✅ Appium
- ✅ Selenium
- ✅ Java
- ✅ POM
- ✅ Device Fisico



> ✨ Proyecto de Automatizacion Mobile con tecnologias de appium , con un dispositivo fisico 

### 🔥 Demo / Captura impresionante
- ✅  En esta ruta  C:\facilpass\FacilPass\src\test\resources\Video Ejecucion Movil Dispositivo Fisico 
    encontraran evidencias de ejecucion y un video en formato mp4 con la ejecucion de un dispositivo fisico


## 📋 Tabla de contenido
- [Características](#características)
- [Observaciones](#Observaciones)
- [Clonacion](#Clonacion)
- [Ejecucion](#Ejecucion)
- [Propuesta](#CI/CD)
- [Json](#MapeoObjetos)
- 


## ✨ Características
- ✅ Proyecto Maven con patron de diseño POM



## 🚀 Observaciones
✅ Si se desea ejecutar este proyecto se debe cambiar la configuracion del dispositivo
- deviceName
      Se genera con el comando adb device
- platformVersion
    Version del dispositivo que se esta ejecutando 

- ## ✨ Clonacion
- ✅ Se debe ingresar al repositorio  https://github.com/RolandMartinez/fullpass 
- ✅ Ingresar a la opcion Clone
- ✅ una vez alli debes copiar la URL https://github.com/RolandMartinez/fullpass.git
- ✅ ir a una carpeta  en tu escritorio
- ✅ abrir la terminar e ingresar el siguiente comando 
- ✅ git clone https://github.com/RolandMartinez/fullpass.git una vez finalice ya tendras tu proyecto en tu maquina local

## ✨ Ejecucion
- ✅  para ejecutar debes configurar appium en la terminal adjunto imagenes en las evidencias realizar la configuracion
propuesta en las observaciones una vez este esa configuracion es solo ingresar al runner y ejecutar 
- ten presente que el dispositivo fisico debe estar conectado y debe cumplir dos condiciones

- ✅ opciones de desarrollador habilitado

- ✅ modo debug activado

## ✨ CI/CD
La estrategia es la configuracion del YML donde los reportes sean legibles y de facil entendimiento lo pasos para crearla son estos
- ✅ Creacion del yml
- ✅ subida al repositorio
- ✅ Configuracion del entorno
- ✅ Instalacion de dependencias (facilidad del reporte)
- ✅ Ejecución de pruebas con generación automática de reportes (Html)
- ✅ Publicación de reportes como artefactos descargables y visibles directamente en la interfaz de la herramienta (GitHub Actions)



```Json de Mapeo de objetos en appium
{
  "platformName": "Android",
  "appium:platformVersion": "16",
  "appium:deviceName": "RFCWC0YZ7BV",
  "appium:automationName": "UiAutomator2",
  "appium:ensureWebviewsHavePages": true,
  "appium:newCommandTimeout": 3600,
  "browserName": "Chrome",
  "appium:connectHardwareKeyboard": false,
  "appium:chromedriverExecutable": "C:\\facilpass\\chromedriver-win64\\chromedriver.exe",
  "appium:chromeOptions": {
    "androidPackage": "com.android.chrome",
    "args": [
      "--disable-site-isolation-trials",
      "https://www.saucedemo.com"
    ]
  }
}
