@echo off
echo Adicionando arquivos...
git add .

echo.
echo Criando commit...
git commit -m "Atualização automática"

echo.
echo Enviando para a branch master...
git push origin master

echo.
echo Concluído!
pause