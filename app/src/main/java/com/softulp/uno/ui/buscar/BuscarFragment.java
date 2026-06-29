package com.softulp.uno.ui.buscar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.softulp.uno.R;
import com.softulp.uno.databinding.FragmentBuscarBinding;

public class BuscarFragment extends Fragment {

    private FragmentBuscarBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentBuscarBinding.inflate(inflater, container, false);

        View root = binding.getRoot();

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String codigo = binding.edtCodigo.getText().toString();

                Bundle args = new Bundle();
                args.putString("codigo", codigo);

                NavHostFragment.findNavController(BuscarFragment.this)
                        .navigate(R.id.action_nav_buscar_to_detalleFragment, args);

                binding.edtCodigo.setText("");
            }
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}