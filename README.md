# Taller de nivelacion P1 a P2

**Curso:** Programación II  
**Autor:** kevin david cuero Anchico
**Institución Universitaria Antonio José Camacho**  

---
## solucioin taller

## ¿Qué es un markdown?
**Markdown** es un lenguaje de marcado ligero que permite dar formato a texto de forma sencilla usando caracteres especiales. Es ampliamente usado en README.md de GitHub, wikis y documentación técnica.

---

## Git:

### 1. ¿Qué es un repositorio en Git y cómo se diferencia de un proyecto “normal”?
Un **repositorio en Git** es una carpeta que contiene los archivos del proyecto junto con un historial de versiones administrado por Git.  
La diferencia con un proyecto “normal” es que el repositorio permite rastrear cambios, recuperar versiones anteriores y trabajar de forma colaborativa.

---

### 2. Tres áreas principales de Git
1. **Working Directory (directorio de trabajo):** donde editamos archivos.  
2. **Staging Area / Index (área de preparación):** donde añadimos archivos con `git add` antes de confirmar cambios.  
3. **Repository (repositorio local):** almacena los commits confirmados de forma permanente.  

---

### 3. Representación interna de los cambios
Git utiliza objetos:
- **Blob:** representa el contenido de un archivo.  
- **Tree:** estructura de directorios y blobs.  
- **Commit:** referencia a un árbol con autor, fecha y mensaje.  
- **Tag:** etiqueta que marca un commit importante.  

---

### 4. Creación de un commit
Se crea con:
```bash
git add archivo.java
git commit -m "Mensaje del commit"
```
Un commit almacena:
- Autor y fecha.  
- Hash único (SHA-1).  
- Referencia al commit anterior.  
- El snapshot de los cambios.  

---

### 5. Diferencia entre `git pull` y `git fetch`
- **git fetch:** descarga cambios remotos sin aplicarlos.  
- **git pull:** descarga y mezcla automáticamente los cambios en tu rama actual.  

---

### 6. ¿Qué es un branch (rama)?
Un **branch** es un puntero a un commit específico.  
Git los gestiona como referencias que avanzan conforme se crean nuevos commits.  

---

### 7. Merge y conflictos
- Un **merge** combina ramas:
```bash
git merge rama
```
- **Conflictos:** ocurren si dos ramas modifican la misma parte de un archivo.  
- **Solución:** editar el archivo, elegir el contenido correcto y ejecutar:
```bash
git add archivo
git commit
```

---

### 8. Área de staging
`git add` mueve los cambios desde el **working directory** al **staging area**.  
Si se omite este paso, esos cambios no entran en el commit.  

---

### 9. Archivo `.gitignore`
Es un archivo donde se definen patrones de archivos que Git **debe ignorar**, por ejemplo:
```
*.class
node_modules/
.env
```

---

### 10. Diferencia entre `git commit --amend` y un nuevo commit
- **--amend:** modifica el último commit (mensaje o archivos).  
- **Nuevo commit:** crea un registro adicional en el historial.  

---

### 11. Git Stash
`git stash` guarda temporalmente cambios sin necesidad de hacer commit.  
Se usa cuando se debe cambiar de rama sin perder el trabajo en curso.  

---

### 12. Deshacer cambios
- `git reset`: borra commits y retrocede el historial.  
- `git revert`: crea un commit que revierte cambios.  
- `git checkout`: cambia de rama o restaura archivos.  

---

### 13. Configuración de remotos
- **origin:** remoto principal.  
- **upstream:** remoto original (usado en forks).  
Comandos útiles:
```bash
git remote add origin <url>
git remote -v
git fetch upstream
```

---

### 14. Inspección del historial
- `git log`: muestra la lista de commits.  
- `git diff`: muestra diferencias entre versiones.  
- `git show`: detalles de un commit específico.  

---

## Programación

### 15. Tipos de datos primitivos
- Enteros: `byte`, `short`, `int`, `long`.  
- Decimales: `float`, `double`.  
- Carácter: `char`.  
- Booleano: `boolean` (true/false).  

---

### 16. Estructuras de control
- **if / else:** decisiones.  
- **switch:** múltiples opciones.  
- **while / do-while:** bucles condicionales.  
- **for:** bucles con contador.  

---

### 17. Importancia de nombres significativos
Los nombres claros hacen que el código sea entendible y fácil de mantener.  
Ejemplo malo: `x`, `y`. Ejemplo bueno: `precioProducto`, `calcularTotal()`.  

---

### 18. Programación Orientada a Objetos (POO)
Paradigma de programación que organiza el software en **objetos** que contienen datos (atributos) y comportamientos (métodos).  

---

### 19. Cuatro pilares de la POO
1. **Abstracción** → simplificar lo complejo mostrando solo lo esencial.  
2. **Encapsulamiento** → proteger datos internos.  
3. **Herencia** → reutilizar código de clases padres.  
4. **Polimorfismo** → un método puede comportarse de distintas formas.  

---

### 20. Herencia en Java
Permite que una clase hija herede atributos y métodos de una clase padre:  
```java
class Animal {
    void hacerSonido() { System.out.println("Sonido genérico"); }
}

class Perro extends Animal {
    void hacerSonido() { System.out.println("Guau guau"); }
}
```

---

### 21. Modificadores de acceso
los **modificadores de acceso** son palabras claves que se utlizan para controlar la visibilidad y el alcance de clases, metodos, contructores y campos (variables) dentro de un programa.
- **public:** accesible desde cualquier clase.  
- **private:** accesible solo dentro de la misma clase.  
- **protected:** accesible en la clase y sus subclases.  
- **default (sin modificador):** accesible dentro del mismo paquete.  

---

### 22. Variables de entorno
Son valores definidos en el sistema operativo que afectan la ejecución de programas.  
Ejemplo: `JAVA_HOME` (ruta de instalación de Java), `PATH`.  
Son importantes porque permiten ejecutar Java y otras herramientas desde cualquier ubicación sin configuraciones manuales.  

---
