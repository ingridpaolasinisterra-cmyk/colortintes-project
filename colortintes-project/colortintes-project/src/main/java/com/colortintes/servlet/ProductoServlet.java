package com.colortintes.servlet;
import com.colortintes.dao.ProductoDAO;
import com.colortintes.modelo.Producto;
import javax.servlet.*; import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.*; import java.util.List;
/** Servlet de Productos - GET y POST @author Kimberly Bustos */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {
    private ProductoDAO dao = new ProductoDAO();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accion = req.getParameter("accion");
        if ("eliminar".equals(accion)) {
            dao.eliminar(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect("productos");
        } else {
            req.setAttribute("productos", dao.listarTodos());
            req.getRequestDispatcher("/listar-productos.jsp").forward(req, resp);
        }
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Producto p = new Producto(req.getParameter("nombre"), req.getParameter("marca"),
            req.getParameter("color"), Double.parseDouble(req.getParameter("precio")),
            Integer.parseInt(req.getParameter("categoria")), Integer.parseInt(req.getParameter("proveedor")));
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) { p.setIdProducto(Integer.parseInt(id)); dao.actualizar(p); }
        else { dao.insertar(p); }
        resp.sendRedirect("productos");
    }
}
