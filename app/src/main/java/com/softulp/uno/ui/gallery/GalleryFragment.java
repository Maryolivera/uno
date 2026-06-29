package com.softulp.uno.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.softulp.uno.databinding.FragmentGalleryBinding;
import com.softulp.uno.modelo.Producto;

import java.util.ArrayList;

// Fragment que muestra la lista de productos
public class GalleryFragment extends Fragment {

    // Permite acceder a los componentes del XML
    private FragmentGalleryBinding binding;

    // ViewModel que administra los datos
    private GalleryViewModel mv;

    // Adapter que conecta los datos con el RecyclerView
    private ListaAdapter la;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        // Crea u obtiene el ViewModel
        mv = new ViewModelProvider(this).get(GalleryViewModel.class);

        // Conecta este Fragment con su archivo XML
        binding = FragmentGalleryBinding.inflate(inflater, container, false);

        // Obtiene la vista principal del Fragment
        View root = binding.getRoot();


        // Configura el RecyclerView para mostrar una columna
        binding.rvLista.setLayoutManager(
                new GridLayoutManager(getContext(), 1)
        );

        // Crea un Adapter vacío al iniciar
        la = new ListaAdapter(
                new ArrayList<>(),
                getLayoutInflater(),
                getContext()
        );

        // Asocia el Adapter vacío al RecyclerView
        binding.rvLista.setAdapter(la);


        // Observa la lista del ViewModel
        // Si la lista cambia se ejecuta onChanged()
        mv.getMLista().observe(
                getViewLifecycleOwner(),
                new Observer<ArrayList<Producto>>() {

                    @Override
                    public void onChanged(ArrayList<Producto> productos) {

                        // Crea un nuevo Adapter con los productos recibidos
                        la = new ListaAdapter(
                                productos,
                                getLayoutInflater(),
                                getContext()
                        );

                        // Actualiza el RecyclerView con los nuevos datos
                        binding.rvLista.setAdapter(la);
                    }
                }
        );

        // Le pide al ViewModel que cargue los productos
        mv.cargarLista();

        // Devuelve la vista para mostrarla en pantalla
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

        // Libera el binding para evitar pérdidas de memoria
        binding = null;
    }
}