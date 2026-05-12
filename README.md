# 🎯 Proyecto: Práctica Control de Versiones - IntelliJ

## Las 4 operaciones que debes dominar

| # | Operación | Descripción |
|---|-----------|-------------|
| 1 | **Clone**  | Descargar un repositorio remoto a tu máquina |
| 2 | **Commit** | Guardar cambios en el historial local |
| 3 | **Push**   | Subir tus commits al repositorio remoto |
| 4 | **Pull**   | Descargar y fusionar cambios del repositorio remoto |

## 🚀 Pasos para practicar

### 1. CLONE
- Abre IntelliJ → File → New → Project from Version Control
- Pega la URL de tu repositorio GitHub
- Haz clic en Clone

### 2. COMMIT
- Modifica `Calculadora.java` (añade un método nuevo, por ejemplo `modulo`)
- Abre la pestaña "Commit" (Ctrl+K)
- Marca los archivos modificados
- Escribe un mensaje descriptivo
- Haz clic en "Commit"

### 3. PUSH
- Ve a Git → Push (Ctrl+Shift+K)
- Revisa los commits pendientes
- Haz clic en "Push"

### 4. PULL
- Ve a Git → Pull (Ctrl+T)
- Selecciona la rama (normalmente `main`)
- Haz clic en "Pull"

## 📝 Ejercicio sugerido
1. Haz clone de tu repo en GitHub
2. Añade el método `modulo(int a, int b)` en Calculadora.java
3. Añade su test en CalculadoraTest.java
4. Commit con mensaje: "feat: añadir operación módulo"
5. Push al repositorio remoto
6. Desde otro ordenador (o compañero), haz Pull para comprobar
