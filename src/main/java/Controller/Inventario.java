package Controller;

import Model.producto;
import java.util.ArrayList;

public class Inventario {
    public ArrayList<producto> lista= new ArrayList<>();
    
    public void agregar(String n, double p, int s){
        lista.add(new producto(n,p,s));
    }
    public producto buscar(int id){
        for (producto p : lista){
            if (p.id == id) return p;
        }
        return null;
    }
    
    public boolean eliminar (int id) {
        return lista.removeIf(p -> p.id ==id);
    }
}
