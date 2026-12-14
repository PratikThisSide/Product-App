package com.productapp.controller;

import java.io.IOException;
import java.math.BigDecimal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.productapp.model.Product;
import com.productapp.service.ProductService;
import com.productapp.util.ProductInput;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final ProductService service = new ProductService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("edit".equals(action)) {
            try {
                int id = ProductInput.positiveId(request.getParameter("id"));
                Product product = service.getProductById(id);
                if (product == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                request.setAttribute("product", product);
            } catch (IllegalArgumentException ex) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
        }

        request.setAttribute("products", service.getAllProducts());
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if ("delete".equals(request.getParameter("action"))) {
            try {
                service.deleteProduct(ProductInput.positiveId(request.getParameter("productId")));
                response.sendRedirect("product");
            } catch (IllegalArgumentException ex) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }
            return;
        }

        try {
            String name = ProductInput.requiredName(request.getParameter("productName"));
            BigDecimal price = ProductInput.positivePrice(request.getParameter("price"));
            String idValue = request.getParameter("productId");

            Product product = new Product();
            product.setProductName(name);
            product.setPrice(price);
            if (idValue == null || idValue.trim().isEmpty()) {
                service.addProduct(product);
            } else {
                product.setProductId(ProductInput.positiveId(idValue));
                service.updateProduct(product);
            }
            response.sendRedirect("product");
        } catch (IllegalArgumentException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
