package com.softulp.uno.ui.gallery;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

import com.softulp.uno.MainActivity;
import com.softulp.uno.modelo.Producto;

public class GalleryViewModel extends ViewModel {

    // Caja que guarda una lista de productos
    // y avisa cuando la lista cambia
    private MutableLiveData<ArrayList<Producto>> mLista =
            new MutableLiveData<>();


    // Devuelve la lista para que el Fragment pueda observarla
    public LiveData<ArrayList<Producto>> getMLista() {
        return mLista;
    }


    // Carga la lista de productos que está en MainActivity
    public void cargarLista() {

        // Copia los productos de la lista principal
        ArrayList<Producto> stock =
                new ArrayList<>(MainActivity.listaProductos);

        // Guarda la lista en LiveData
        // Esto dispara automáticamente el observe()
        // que está en GalleryFragment
        mLista.setValue(stock);
    }
}