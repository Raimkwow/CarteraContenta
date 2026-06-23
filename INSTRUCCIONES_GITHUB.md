# Subir CarteraContenta a GitHub

## Opción recomendada con Git instalado

1. Crear un repositorio vacío en GitHub llamado `CarteraContenta`.
2. No marcar la opción de crear README, `.gitignore` o licencia, porque este proyecto ya los incluye.
3. Abrir PowerShell dentro de esta carpeta.
4. Ejecutar:

```powershell
git add .
git commit -m "Initial CarteraContenta project"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/CarteraContenta.git
git push -u origin main
```

Sustituye `TU_USUARIO` por tu usuario real de GitHub.

## Si GitHub pide contraseña

GitHub no acepta la contraseña normal de la cuenta para `git push`. Hay que iniciar sesión desde el navegador, usar Git Credential Manager o crear un token personal de acceso.

## Antes de publicar

- Comprobar que no existe `config/database.properties`.
- Comprobar que solo se sube `config/database.example.properties`.
- No subir ejecutables, ZIP ni carpetas `target`.
- Mantener el repositorio como público si se quiere usar como portfolio.
