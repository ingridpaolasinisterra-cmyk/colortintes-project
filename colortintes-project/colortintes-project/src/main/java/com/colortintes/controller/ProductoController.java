package com.colortintes.controller;
import com.colortintes.dao.ProductoDAO;
import com.colortintes.modelo.Producto;
import org.springframework.web.bind.annotation.*;
import java.util.List;
/** REST Controller - Spring Boot @author Kimberly Bustos */
@RestController @RequestMapping("/api/productos") @CrossOrigin(origins = "*")
public class ProductoController {
    private ProductoDAO dao = new ProductoDAO();
    @GetMapping public List<Producto> listar() { return dao.listarTodos(); }
    @GetMapping("/{id}") public Producto buscar(@PathVariable int id) { return dao.buscarPorId(id); }
    @PostMapping public String crear(@RequestBody Producto p) { return dao.insertar(p) ? "Creado" : "Error"; }
    @PutMapping("/{id}") public String actualizar(@PathVariable int id, @RequestBody Producto p) {
        p.setIdProducto(id); return dao.actualizar(p) ? "Actualizado" : "Error"; }
    @DeleteMapping("/{id}") public String eliminar(@PathVariable int id) { return dao.eliminar(id) ? "Eliminado" : "Error"; }
}
