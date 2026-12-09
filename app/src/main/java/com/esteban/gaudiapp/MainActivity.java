package com.esteban.gaudiapp;

// ===== IMPORTS: clases de otras librerías que usamos en esta clase =====
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

// Clase generada por Android Studio a partir de activity_main.xml (View Binding)
import com.esteban.gaudiapp.databinding.ActivityMainBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

/*
 * La pantalla está montada así:
 *   activity_main.xml
 *     └ app_bar_main.xml
 *         ├ Toolbar ................ barra de arriba (título y los tres puntos)
 *         └ content_main.xml
 *             ├ FragmentContainerView .. HUECO donde se cambian los fragmentos
 *             └ BottomNavigationView ... barra de abajo (solo en vertical)
 *   En horizontal (layout w600dp) hay además un DrawerLayout con el
 *   NavigationView, que es el menú lateral, y no hay barra de abajo.
 */
public class MainActivity extends AppCompatActivity {
    private AppBarConfiguration mAppBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ----- 1. CARGAR EL LAYOUT -----

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        //layout en pantalla
        setContentView(binding.getRoot());

        // ----- 2. BARRA SUPERIOR -----
        // La Toolbar de app_bar_main pasa a ser la barra de la app.
        setSupportActionBar(binding.appBarMain.toolbar);

        // ----- 3. EL NAVCONTROLLER -----
        // Buscamos el contenedor de fragmentos de content_main.xml.
        // Es un NavHostFragment que tiene asignado el grafo mobile_navigation
        // (atributo app:navGraph). Al arrancar, abre el startDestination del
        // grafo, que es nav_vida: por eso la primera pantalla es VidaFragment.
        // findFragmentById devuelve un Fragment genérico: el (NavHostFragment) es un cast.
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        assert navHostFragment != null;   // comprobación: el contenedor tiene que existir

        // El NavController es el OBJETO que cambia el fragmento que se ve
        // dentro del hueco, siguiendo el grafo de navegación.
        NavController navController = navHostFragment.getNavController();

        // ----- 4. MENÚ LATERAL (solo en horizontal) -----
        // nav_view solo existe en activity_main.xml (w600dp).
        // En vertical, binding.navView vale null y este bloque NO se ejecuta.
        NavigationView navigationView = binding.navView;
        if (navigationView != null) {
            mAppBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.nav_vida, R.id.nav_sagrada_familia, R.id.nav_otras_obras, R.id.nav_legado)
                    .setOpenableLayout(binding.drawerLayout)
                    .build();

            // El título de la barra cambia solo con el android:label de cada
            // destino del grafo ("Vida", "Legado"...)
            NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);

            // NavigationUI registra un listener en el NavigationView. Al pulsar una
            // opción, coge su id y llama a navController.navigate(id)
            NavigationUI.setupWithNavController(navigationView, navController);
        }

        // ----- 5. MENÚ INFERIOR (solo en vertical) -----

        // Sus botones vienen de menu/bottom_navigation.xml (atributo app:menu).
        BottomNavigationView bottomNavigationView = binding.appBarMain.contentMain.bottomNavView;
        if (bottomNavigationView != null) {
            // Las mismas 4 pantallas de primer nivel, pero sin menú lateral que abrir
            mAppBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.nav_vida, R.id.nav_sagrada_familia, R.id.nav_otras_obras, R.id.nav_legado)
                    .build();
            NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);

            // LISTENER DEL MENÚ INFERIOR
            // Funciona porque cada opción de bottom_navigation.xml tiene el MISMO id
            // que un destino de mobile_navigation.xml
            NavigationUI.setupWithNavController(bottomNavigationView, navController);
        }
    }

    // ===== MENÚ DE OPCIONES  =====

    // Recibe como argumento un objeto Menu vacío y lo rellenamos inflando.
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_opciones, menu);
        return true;
    }

    // Lo llama ANDROID al pulsar una opción de la barra.
    // Recibe como argumento el MenuItem pulsado (@NonNull: nunca es null).
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Variable local con el id de la opción pulsada
        int id = item.getItemId();

        // Comparamos con los ids de menu_opciones.xml.
        if (id == R.id.mAlta) {
            Toast.makeText(this, R.string.mensaje_alta, Toast.LENGTH_SHORT).show();
            return true;   // true = esta pulsación ya está gestionada
        } else if (id == R.id.mBaja) {
            Toast.makeText(this, R.string.mensaje_baja, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.mModificacion) {
            Toast.makeText(this, R.string.mensaje_modificacion, Toast.LENGTH_SHORT).show();
            return true;
        }
        // Si no es ninguna de las tres, que se encargue la clase padre
        return super.onOptionsItemSelected(item);
    }

    // ===== BOTÓN DE LA IZQUIERDA DE LA BARRA (≡) =====

    // Lo llama ANDROID
    // Con la configuración de mAppBarConfiguration, NavigationUI.navigateUp
    // ABRE el menú lateral
    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}