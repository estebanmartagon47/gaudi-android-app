package com.esteban.gaudiapp;

import androidx.fragment.app.Fragment;

/**
 * Pantalla «Vida»: infancia, estudios y juventud de Gaudí.
 * Todo el contenido está en fragment_vida.xml.
 */
public class VidaFragment extends Fragment {

    public VidaFragment() {
        // El constructor de Fragment recibe el layout y lo infla al crear la vista
        super(R.layout.fragment_vida);
    }
}