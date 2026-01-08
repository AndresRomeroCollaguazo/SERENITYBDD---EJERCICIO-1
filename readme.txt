INSTRUCCIONES DE EJECUCION (Prueba E2E OpenCart)

Que necesitas para ejecutar:
- Java 11 o superior
- Maven 3.9.x
- Google Chrome instalado

Descargas recomendadas (instaladores no incluidos en el repo):
- Java (Temurin): https://adoptium.net/temurin/releases/?version=11
- Maven 3.9.x: https://maven.apache.org/download.cgi
- Google Chrome: https://www.google.com/chrome/

Opcional (para una mejor experiencia):
- Visual Studio Code
- Extension "Extension Pack for Java"
- Extension "Maven for Java"
- Extension "Test Runner for Java"

Como ejecutar paso a paso:
1) Abrir una terminal en la raiz del proyecto.
2) Verificar Java y Maven:
   - java -version
   - mvn -version
3) Ejecutar las pruebas:
   - mvn clean verify
   (Opcional) Script PowerShell:
   - .\scripts\run_tests.ps1
4) Ver el reporte:
   - target\site\serenity\index.html
5) (Opcional) Copiar el reporte a una carpeta facil de compartir:
   - .\scripts\generate_report.ps1
   El reporte quedara en: reports\serenity-latest

Sitio bajo prueba:
- https://opencart.abstracta.us/

Flujo cubierto:
- Agregar dos productos al carrito (MacBook e iPhone)
- Ver el carrito
- Checkout como invitado
- Confirmar compra (Your order has been placed!)

Notas simples:
- El navegador se abre en modo visible para que puedas ver la prueba en ejecucion.
- El certificado HTTPS del sitio no es confiable, pero el navegador esta configurado para continuar.

Solucion de problemas frecuentes:
- Si el navegador no abre:
  * Verifica que Google Chrome este instalado y actualizado.
  * Ejecuta nuevamente: mvn clean verify
- Si el reporte no aparece:
  * Asegurate de que la prueba finalizo sin errores.
  * Abre: target\site\serenity\index.html
  * Si quieres copiar el reporte: .\scripts\generate_report.ps1
- Si el checkout no avanza:
  * Verifica tu conexion a Internet.
  * Vuelve a ejecutar la prueba (el sitio puede estar lento).
