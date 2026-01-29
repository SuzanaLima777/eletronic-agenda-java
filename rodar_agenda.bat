@echo off
chcp 65001

echo Compilando arquivos Java...
javac -encoding UTF-8 Main.java Agenda.java model\Contato.java 

if %errorlevel% neq 0 (
    echo Erro na compilacao. Verifique o codigo.
    pause
    exit /b
)

echo Executando a Agenda Eletronica...
java Main

pause