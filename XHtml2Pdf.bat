@echo off
rem Convert an XHTML file to PDF.
rem Usage: XHtml2Pdf.bat <input.html> <output.pdf> [absolute base path]

setlocal
set "JAR=%~dp0XHtml2Pdf.jar"

if not exist "%JAR%" (
    echo Jar not found: "%JAR%"
    echo Place the jar in the same folder as this .bat file.
    exit /b 1
)

java -jar "%JAR%" %*
exit /b %ERRORLEVEL%
