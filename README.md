# 🚗 Sistema de Gestión de Carros - Hoja de Trabajo 2

![Java](https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=java)
![Swing](https://img.shields.io/badge/GUI-Swing-blue?style=for-the-badge&logo=java)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-green?style=for-the-badge&logo=apachenetbeanside)
![Status](https://img.shields.io/badge/Status-Completado-success?style=for-the-badge)

## 📋 Descripción del Proyecto

Sistema de gestión automotriz desarrollado en Java con interfaz gráfica Swing que permite crear, configurar y controlar vehículos de manera intuitiva. El proyecto implementa conceptos de programación orientada a objetos con una interfaz moderna y profesional.


## 👨‍💻 Información del Desarrollador

**Desarrollado por:** Rodrigo Gerardo Cárdenas Monroy  
**Carné:** 9490-23-25128  
**Clase:** Programación II  
**Proyecto:** Hoja de Trabajo Dos  
**Universidad:** Mariano Gálvez de Guatemala  
**GitHub:** [@rcardenas-2020166](https://github.com/rcardenas-2020166)


## ✨ Características Principales

### 🎯 Funcionalidades Core
- **Creación de Vehículos**: Registro completo con validación de datos
- **Sistema de Enllantado**: Instalación de llantas con feedback visual
- **Control de Encendido**: Arranque del vehículo con validaciones de estado
- **Interfaz Responsiva**: Adaptación automática a diferentes tamaños de pantalla

### 🎨 Experiencia de Usuario
- **Validación en Tiempo Real**: Mensajes de error inmediatos
- **Estados Visuales**: Campos bloqueados con indicadores claros
- **Flujo Intuitivo**: Botones habilitados según el contexto
- **Diseño Moderno**: Interfaz limpia con colores profesionales

### 🔄 Gestión de Estados
- **Flujo Secuencial**: Crear → Enllantar → Encender
- **Persistencia Visual**: Datos visibles en modo no editable
- **Refrescar Inteligente**: Botón que aparece solo cuando es necesario

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17+ | Lenguaje de programación principal |
| **Swing** | Built-in | Framework de interfaz gráfica |
| **GridBagLayout** | Built-in | Sistema de layout responsivo |
| **BorderLayout** | Built-in | Organización de paneles principales |
| **NetBeans** | 12+ | Entorno de desarrollo integrado |

## 🏗️ Arquitectura del Proyecto

```
HojaTrabajoDos/
├── src/
│   └── edu/gt/rodrigocardenas/umg/
│       ├── models/
│       │   ├── Carro.java          # Modelo principal del vehículo
│       │   ├── Motor.java          # Componente motor
│       │   ├── Llantas.java        # Componente llantas
│       │   ├── Puerta.java         # Componente puertas
│       │   └── Ventana.java        # Componente ventanas
│       ├── gui/frames/
│       │   └── NewFrame.java       # Interfaz gráfica principal
│       ├── utils/
│       │   ├── SwingUtils.java     # Utilidades de Swing
│       │   └── UIConstants.java    # Constantes de interfaz
│       ├── enums/
│       │   └── UbicacionPuerta.java # Enumeración para puertas
│       └── Main.java               # Punto de entrada
├── nbproject/                      # Configuración NetBeans
├── test/                          # Tests unitarios
└── README.md                      # Este archivo
```

## 🚀 Instalación y Ejecución

### Prerrequisitos
- **Java JDK 17 o superior**
- **NetBeans IDE 12+ (recomendado)**
- **Sistema operativo**: Windows, macOS, o Linux

### Pasos de Instalación

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/rcardenas-2020166/HojaTrabajoDos.git
   cd HojaTrabajoDos
   ```

2. **Abrir en NetBeans**
   - Abrir NetBeans IDE
   - File → Open Project
   - Seleccionar la carpeta `HojaTrabajoDos`

3. **Compilar y ejecutar**
   ```bash
   # Desde línea de comandos
   javac -d build src/edu/gt/rodrigocardenas/umg/**/*.java
   java -cp build edu.gt.rodrigocardenas.umg.Main
   ```

   O usar el botón **Run** en NetBeans

## 📱 Guía de Uso

### 1. Crear un Vehículo
- Complete todos los campos requeridos:
  - **Placa**: Identificación única del vehículo
  - **Marca**: Fabricante (ej: Toyota, Honda)
  - **Línea**: Modelo específico (ej: Corolla, Civic)
  - **Año**: Año de fabricación (1900-2030)
- Haga clic en **"Crear Auto"**

### 2. Enllantar el Vehículo
- Una vez creado el carro, se habilita **"Enllantar"**
- Los campos se bloquean mostrando la información
- Aparece el botón **"Refrescar"** en el título

### 3. Encender el Vehículo
- Después de enllantar, se habilita **"Encender"**
- El vehículo arranca con confirmación visual

### 4. Crear Nuevo Vehículo
- Use el botón **"Refrescar"** junto al título
- Se limpian todos los campos y se reinicia el flujo

## 🎨 Características de Diseño

### Paleta de Colores
- **Azul Principal**: `#1E88E5` - Botón crear y títulos
- **Verde Éxito**: `#28B463` - Botón encender
- **Naranja Acción**: `#D35400` - Botón enllantar
- **Gris Secundario**: `#6C757D` - Botón refrescar
- **Fondo Suave**: `#F8F9FA` - Área de contenido

### Tipografía
- **Fuente Principal**: Segoe UI
- **Títulos**: Bold 28px
- **Campos**: Regular 16px
- **Errores**: Regular 12px

## 🔧 Funcionalidades Técnicas

### Validaciones Implementadas
```java
// Validación de año numérico
if (anio < 1900 || anio > 2030) {
    throw new IllegalArgumentException("El año debe estar entre 1900 y 2030");
}

// Validación de campos obligatorios
if (placa == null || placa.trim().isEmpty()) {
    throw new IllegalArgumentException("La placa no puede estar vacía");
}
```

### Estados de la Aplicación
- **Inicial**: Solo "Crear Auto" disponible
- **Carro Creado**: "Enllantar" habilitado, campos bloqueados
- **Carro Enllantado**: "Encender" habilitado
- **Modo Refrescar**: Botón visible para reiniciar

### Responsive Design
```java
// Adaptación automática del layout
if (width < 800) {
    buttonPanel.setLayout(new GridLayout(3, 1, 0, 10)); // Vertical
} else {
    buttonPanel.setLayout(new GridLayout(1, 3, 15, 0)); // Horizontal
}
```

## 🧪 Testing

El proyecto incluye validaciones automáticas:
- Campos obligatorios
- Formato de año numérico
- Rangos de valores válidos
- Estados de flujo de trabajo


## 📝 Licencia

Este proyecto es desarrollado con fines educativos para la Universidad Mariano Gálvez de Guatemala.

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para cambios importantes:
1. Fork el proyecto
2. Cree una rama para su feature (`git checkout -b feature/AmazingFeature`)
3. Commit sus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abra un Pull Request

## 📊 Estadísticas del Proyecto

- **Líneas de código**: ~600
- **Clases principales**: 6
- **Componentes Swing**: 15+
- **Tiempo de desarrollo**: 2 semanas
- **Patrones implementados**: MVC, Observer

---

⭐ **¿Te gustó el proyecto? ¡Dale una estrella en GitHub!**

---
