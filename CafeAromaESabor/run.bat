@echo off
cd /d "%~dp0"
echo Iniciando a aplicacao CafeAromaESabor...
call mvnw.cmd spring-boot:run
pause

