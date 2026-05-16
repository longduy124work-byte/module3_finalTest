package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ProductService;

import java.io.IOException;

@WebServlet(name = "deleteProduct", value = "/delete-product")
public class DeleteProduct extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        ProductService productService =
                (ProductService) getServletContext().getAttribute("productService");

        productService.deleteProduct(id);
        resp.sendRedirect(req.getContextPath() + "/product");
    }
}
