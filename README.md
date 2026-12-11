# Gaudí Android App

Aplicación Android en Java dedicada a la figura de **Antoni Gaudí** (1852-1926). Reúne su biografía y sus obras principales en cuatro secciones, con una navegación que se adapta a la orientación del dispositivo.

## Secciones

- **Vida:** biografía del arquitecto.
- **Sagrada Familia:** su obra más conocida.
- **Otras obras:** otros edificios y proyectos destacados.
- **Legado:** su influencia en la arquitectura.

## Características

- **Navigation Component** con un único `NavController` que cambia los fragments dentro de un contenedor.
- **Navegación adaptativa:**
  - En vertical, barra de navegación inferior (`BottomNavigationView`).
  - En horizontal (layout `w600dp`), menú lateral (`DrawerLayout` + `NavigationView`) con cabecera personalizada.
- **Toolbar** con menú de opciones (alta, baja y modificación) que muestra mensajes con `Toast`.
- View Binding y recursos separados para cada orientación.

## Tecnologías

Java · Android SDK (minSdk 26) · Material Components · Jetpack Navigation · Fragments · Gradle

## Cómo ejecutarlo

1. Clona el repositorio:
   ```bash
   git clone https://github.com/estebanmartagon47/gaudi-android-app.git
   ```
2. Ábrelo con Android Studio y espera a que Gradle sincronice.
3. Ejecútalo en un emulador o en un móvil con Android 8.0 o superior.
4. Gira el dispositivo para ver el cambio entre barra inferior y menú lateral.

## Estructura

```
app/src/main/
├── java/com/esteban/gaudiapp/
│   ├── MainActivity.java            # Toolbar, navegación y menú de opciones
│   ├── VidaFragment.java
│   ├── SagradaFamiliaFragment.java
│   ├── OtrasObrasFragment.java
│   └── LegadoFragment.java
└── res/
    ├── layout/                      # Actividad, contenedor y fragments
    ├── menu/                        # Barra inferior, menú lateral y opciones
    └── navigation/mobile_navigation.xml
```

## Autor

Esteban Martagón Ávalos
