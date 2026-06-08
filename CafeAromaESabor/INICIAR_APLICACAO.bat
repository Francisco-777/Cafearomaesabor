@echo off
echo ====================================
echo Iniciando Aplicacao Cafe Aroma e Sabor
echo ====================================
echo.
echo A aplicacao abira em: http://localhost:9090
echo.
echo Aguarde alguns segundos ate estar totalmente iniciada...
echo.

cd /d "%~dp0"
call mvnw spring-boot:run

pause

