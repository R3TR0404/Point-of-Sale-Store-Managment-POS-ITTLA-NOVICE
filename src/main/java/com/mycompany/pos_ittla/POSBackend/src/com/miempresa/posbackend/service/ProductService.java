//package com.miempresa.posbackend.service;
package com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.service;

//Importamos Librerías para el Servicio.
import com.miempresa.posbackend.dao.impl.ProductDAOImpl;
import com.miempresa.posbackend.model.Product;
import java.util.List;

public class ProductService {
    // Lógica de negocio para Product
    private ProductDAOImpl ProductDAO = new ProductDAOImpl();

    public List<Product> obtenerProductosDisponibles() {
        return ProductDAO.findAll()
                         .stream()
                         .filter(p -> p.getStock() > 0 );
                }
}