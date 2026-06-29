package com.softulp.uno.ui.buscar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.softulp.uno.MainActivity;
import com.softulp.uno.modelo.Producto;

public class DetalleViewModel extends ViewModel {

    // MutableLiveData que guarda el producto encontrado
    private MutableLiveData<Producto> mProducto;

    // MutableLiveData que guarda los mensajes para mostrar en el Fragment
    private MutableLiveData<String> mMensaje;

    // Devuelve el LiveData del producto
    public LiveData<Producto> getMProducto() {
        if (mProducto == null) {
            mProducto = new MutableLiveData<>();
        }
        return mProducto;
    }

    // Devuelve el LiveData del mensaje
    public LiveData<String> getMMensaje() {
        if (mMensaje == null) {
            mMensaje = new MutableLiveData<>();
        }
        return mMensaje;
    }

    // Busca un producto según el código recibido desde el Fragment
    public void buscarProducto(String codigo) {

        if (codigo.isEmpty()) {
            getMMensaje();
            mMensaje.setValue("Debe ingresar un código");
            return;
        }

        for (Producto producto : MainActivity.listaProductos) {

            if (producto.getCodigo().equals(codigo)) {
                getMProducto();
                mProducto.setValue(producto);
                return;
            }
        }

        getMMensaje();
        mMensaje.setValue("Producto no encontrado");
    }
}