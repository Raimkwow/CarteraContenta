@echo off
setlocal
cd /d "%~dp0"
title CarteraContenta - Demo
echo Iniciando CarteraContenta...
echo.
call mvn javafx:run
echo.
echo La aplicacion se ha cerrado. Pulsa una tecla para salir.
pause >nul
