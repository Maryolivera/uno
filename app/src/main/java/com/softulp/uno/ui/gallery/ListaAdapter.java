package com.softulp.uno.ui.gallery;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.softulp.uno.R;
import com.softulp.uno.modelo.Producto;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;

public class ListaAdapter extends RecyclerView.Adapter<ListaAdapter.ViewHolderStock> {

    // Lista de productos que serán mostrados en el RecyclerView.
    private ArrayList<Producto> lista;

    // Objeto utilizado para inflar el layout de cada fila.
    private LayoutInflater li;

    // Contexto de la aplicación.
    private Context context;

    // Formato utilizado para mostrar el precio con dos decimales.
    private DecimalFormat formatoPrecio = new DecimalFormat("#,##0.00");

    public ListaAdapter(ArrayList<Producto> lista, LayoutInflater li, Context context) {

        // Ordenar los productos alfabéticamente por descripción
        // según lo solicitado en el enunciado.
        lista.sort(new Comparator<Producto>() {
            @Override
            public int compare(Producto p1, Producto p2) {
                return p1.getDescripcion().compareToIgnoreCase(p2.getDescripcion());
            }
        });

        this.lista = lista;
        this.li = li;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolderStock onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        // Inflar el layout correspondiente a cada elemento de la lista.
        View itemView = li.inflate(R.layout.lista_adapter_item, parent, false);

        // Retornar el ViewHolder que contendrá las referencias
        // a los controles de la fila.
        return new ViewHolderStock(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderStock holder, int position) {

        // Si la lista está vacía se muestra un mensaje informativo.
        if (lista.isEmpty()) {

            holder.codigo.setText("");
            holder.descrip.setText("No hay productos disponibles.");
            holder.precio.setText("");

        } else {

            // Obtener el producto correspondiente a la posición actual.
            Producto prodActual = lista.get(position);

            // Mostrar código del producto.
            holder.codigo.setText(prodActual.getCodigo());

            // Mostrar descripción del producto.
            holder.descrip.setText(prodActual.getDescripcion());

            // Formatear el precio con dos decimales.
            String precioFormateado =
                    formatoPrecio.format(prodActual.getPrecio());

            // Mostrar precio formateado.
            holder.precio.setText("$ " + precioFormateado);
        }
    }

    @Override
    public int getItemCount() {

        // Si la lista está vacía devuelve 1 para mostrar
        // el mensaje "No hay productos disponibles".
        // En caso contrario devuelve la cantidad de productos.
        return lista.isEmpty() ? 1 : lista.size();
    }

    // Clase ViewHolder.
    // Mantiene las referencias a los controles visuales
    // de cada fila del RecyclerView.
    public static class ViewHolderStock extends RecyclerView.ViewHolder {

        TextView codigo, descrip, precio;

        public ViewHolderStock(@NonNull View itemView) {
            super(itemView);

            // Asociar cada TextView con su componente visual.
            codigo = itemView.findViewById(R.id.tvCodigo);
            descrip = itemView.findViewById(R.id.tvDescripcion);
            precio = itemView.findViewById(R.id.tvPrecio);
        }
    }
}