package com.softulp.uno.ui.buscar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.softulp.uno.databinding.FragmentDetalleBinding;
import com.softulp.uno.modelo.Producto;

import java.text.DecimalFormat;

public class DetalleFragment extends Fragment {

    // Permite acceder a los controles del layout
    private FragmentDetalleBinding binding;

    // ViewModel encargado de buscar el producto
    private DetalleViewModel mv;

    // Formato para mostrar el precio
    private DecimalFormat formato = new DecimalFormat("#,##0.00");

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        // Obtiene el ViewModel
        mv = new ViewModelProvider(this).get(DetalleViewModel.class);

        // Infla el layout
        binding = FragmentDetalleBinding.inflate(inflater, container, false);

        View root = binding.getRoot();

        // Recupera el código recibido desde BuscarFragment
        Bundle args = getArguments();

        String codigo = args.getString("codigo");

        // Observa el producto encontrado
        mv.getMProducto().observe(
                getViewLifecycleOwner(),
                new Observer<Producto>() {
                    @Override
                    public void onChanged(Producto producto) {

                        binding.tvCodigo.setText(producto.getCodigo());
                        binding.tvDescripcion.setText(producto.getDescripcion());
                        binding.tvPrecio.setText("$ " + formato.format(producto.getPrecio()));
                    }
                }
        );

        // Observa los mensajes del ViewModel
        mv.getMMensaje().observe(
                getViewLifecycleOwner(),
                new Observer<String>() {
                    @Override
                    public void onChanged(String mensaje) {

                        binding.tvCodigo.setText("");
                        binding.tvDescripcion.setText(mensaje);
                        binding.tvPrecio.setText("");
                    }
                }
        );

        // Solicita al ViewModel buscar el producto
        mv.buscarProducto(codigo);

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}