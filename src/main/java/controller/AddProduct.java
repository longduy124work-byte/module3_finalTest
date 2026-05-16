package controller;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ProductService;

import java.io.IOException;

@WebServlet(name="add-product", value="/add-product")
public class AddProduct extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));
        if (price <= 10000000) {
            throw new RuntimeException("Price must be greater than 10,000,000");
        }
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        String color = req.getParameter("color");
        int categoryId = Integer.parseInt(req.getParameter("category"));
        ProductService productService = (ProductService) getServletContext().getAttribute("productService");
        productService.addProduct(name, price, quantity, color, categoryId);
        resp.sendRedirect(req.getContextPath() + "/product");
    }

}
