@echo off
echo Indo para o repositorio...
cd /d "%~dp0MVM_Variedades"

echo Adicionando arquivos...
git add .

echo Criando commit...
git commit -m "att"

echo Enviando para a master...
git push origin master

echo.
echo Concluído!
pause
