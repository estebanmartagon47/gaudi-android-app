package com.esteban.gaudiapp;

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

import com.esteban.gaudiapp.databinding.ActivityMainBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    // Destinos «de primer nivel»: en ellos la barra muestra el icono ≡ y no la flecha de volver
    private AppBarConfiguration mAppBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // View Binding: una clase generada con un atributo por cada vista con id del layout
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // La Toolbar de app_bar_main hace de barra superior
        setSupportActionBar(binding.appBarMain.toolbar);

        // El NavController cambia el fragmento que se ve dentro del contenedor
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();

        // Menú LATERAL: solo existe en el layout w600dp (móvil en horizontal)
        NavigationView navigationView = binding.navView;
        if (navigationView != null) {
            mAppBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.nav_vida, R.id.nav_sagrada_familia, R.id.nav_otras_obras, R.id.nav_legado)
                    .setOpenableLayout(binding.drawerLayout)
                    .build();
            NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
            NavigationUI.setupWithNavController(navigationView, navController);
        }

        // Menú INFERIOR: solo existe en el layout normal (móvil en vertical)
        BottomNavigationView bottomNavigationView = binding.appBarMain.contentMain.bottomNavView;
        if (bottomNavigationView != null) {
            mAppBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.nav_vida, R.id.nav_sagrada_familia, R.id.nav_otras_obras, R.id.nav_legado)
                    .build();
            NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
            NavigationUI.setupWithNavController(bottomNavigationView, navController);
        }
    }

    // Crea el menú de opciones (⋮) a partir de menu_opciones.xml
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_opciones, menu);
        return true;
    }

    // Se ejecuta al elegir una opción del menú ⋮: muestra un Toast con la opción elegida
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.mAlta) {
            Toast.makeText(this, R.string.mensaje_alta, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.mBaja) {
            Toast.makeText(this, R.string.mensaje_baja, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.mModificacion) {
            Toast.makeText(this, R.string.mensaje_modificacion, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Botón ≡ de la barra: abre el menú lateral (o vuelve atrás si toca)
    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}