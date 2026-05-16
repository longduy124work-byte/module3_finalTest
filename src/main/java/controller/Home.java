package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Category;
import model.Product;
import service.ProductService;

import java.io.IOException;
import java.util.List;

@WebServlet(name="product", value="/product")
public class Home extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        ProductService productService =
                (ProductService) getServletContext().getAttribute("productService");

        String name = req.getParameter("name");
        String priceStr = req.getParameter("price");

        List<Product> products;

        Double price = null;
        if (priceStr != null && !priceStr.isEmpty()) {
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                price = null;
            }
        }

        // 👉 quyết định search hay load all
        if ((name != null && !name.trim().isEmpty()) || price != null) {
            products = productService.searchProducts(name, price);
        } else {
            products = productService.getAllProduct();
        }

        List<Category> categories = productService.getAllCategories();

        req.setAttribute("products", products);
        req.setAttribute("categories", categories);

        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
