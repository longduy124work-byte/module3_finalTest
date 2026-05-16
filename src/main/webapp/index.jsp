<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Product Management App</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>
<body>
<div class="wrapper">
    <div class="card-custom">

        <div class="card-header-custom">

            <h5>Management Product</h5>

            <button class="btn btn-light"
                    data-bs-toggle="modal"
                    data-bs-target="#addProductModal">
                <i class="bi bi-plus-circle"></i>
                Add Product
            </button>

        </div>

        <div class="content">

            <div class="search-title">
                Find Product
            </div>

            <form action="${pageContext.request.contextPath}/product" method="get">
                <div class="row mb-4">
                    <div class="col-md-3">
                        <label class="form-label">Product Name</label>
                        <input type="text"
                               name="name"
                               class="form-control"
                               placeholder="Enter Product Name">
                    </div>

                    <div class="col-md-2">
                        <label class="form-label">Price</label>
                        <input type="number"
                               name="price"
                               class="form-control"
                               placeholder="Enter Price">
                    </div>

                    <div class="col-md-3">
                        <button type="submit" class="btn btn-primary btn-search">
                            <i class="bi bi-search"></i>
                            Search
                        </button>
                    </div>
                </div>


            </form>
            </div>
            <table class="table table-bordered">
                <thead>
                <tr>
                    <th width="6%">STT</th>
                    <th>Product Name</th>
                    <th width="10%">Price</th>
                    <th width="11%">Quantity</th>
                    <th width="21%">Color</th>
                    <th width="12%">Category</th>
                    <th width="12%">Action</th>
                </tr>
                </thead>
                    <tbody>
                    <c:forEach var="product" items="${products}">
                        <tr>
                            <td class="text-center">${product.id}</td>
                            <td>${product.name}</td>
                            <td>${product.price}</td>
                            <td>${product.quantity}</td>
                            <td>${product.color}</td>
                            <td>${product.category.name}</td>
                            <td class="text-center">
                                <a href="#" class="delete-link" data-bs-toggle="modal"
                                   data-bs-target="#deleteModal"
                                   data-id="${product.id}">
                                    <i class="bi bi-trash"></i>
                                    Delete
                                </a>
                            </td>
                        </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
    <!-- Add Product Modal -->
    <div class="modal fade"
         id="addProductModal"
         tabindex="-1"
         aria-hidden="true">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <!-- Header -->
                <div class="modal-header">
                    <h5 class="modal-title">
                        Add Product
                    </h5>
                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="modal">
                    </button>
                </div>

                <!-- Body -->
                <div class="modal-body">
                    <form action="${pageContext.request.contextPath}/add-product"
                          method="post">

                        <!-- Product Name -->
                        <div class="mb-3">
                            <label class="form-label">
                                Product Name
                            </label>
                            <input type="text"
                                   name="name"
                                   class="form-control"
                                   placeholder="Enter product name">
                        </div>

                        <!-- Price -->
                        <div class="mb-3">

                            <label class="form-label">
                                Price
                            </label>

                            <input type="number"
                                   name="price"
                                   class="form-control"
                                   placeholder="Enter price"
                                   min="10000001">

                        </div>

                        <!-- Quantity -->
                        <div class="mb-3">

                            <label class="form-label">
                                Quantity
                            </label>

                            <input type="number"
                                   name="quantity"
                                   class="form-control"
                                   placeholder="Enter quantity">

                        </div>

                        <!-- Color -->
                        <div class="mb-3">

                            <label class="form-label">
                                Color
                            </label>

                            <select class="form-control" name="color">
                                <option value="">Select Color</option>
                                <option value="Blue">Xanh</option>
                                <option value="Black">Đen</option>
                                <option value="White">Trắng</option>
                                <option value="Yellow">Vàng</option>
                            </select>
                        </div>

                        <!-- Category -->
                        <div class="mb-3">

                            <label class="form-label">
                                Category
                            </label>

                            <select name="category"
                                    class="form-select">

                                <option value="">
                                    Select category
                                </option>
                                <c:forEach var="category" items="${categories}">
                                    <option value="${category.id}">
                                            ${category.name}
                                    </option>
                                </c:forEach>

                            </select>
                        </div>

                        <div class="modal-footer">
                            <button type="button"
                                    class="btn btn-secondary"
                                    data-bs-dismiss="modal">
                                Close
                            </button>

                            <button type="submit"
                                    class="btn btn-primary">
                                Save Product
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <div class="modal fade" id="deleteModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">

                <div class="modal-header">
                    <h5 class="modal-title">Confirm Delete</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>

                <div class="modal-body">
                    Are you sure you want to delete this product?
                </div>

                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
                        Cancel
                    </button>

                    <a id="confirmDeleteBtn" class="btn btn-danger">
                        Delete
                    </a>
                </div>

            </div>
        </div>
    </div>

    <script>
        const deleteModal = document.getElementById('deleteModal');
        const confirmDeleteBtn = document.getElementById('confirmDeleteBtn');

        deleteModal.addEventListener('show.bs.modal', function (event) {
            const button = event.relatedTarget;
            const id = button.getAttribute('data-id');

            confirmDeleteBtn.href = '${pageContext.request.contextPath}/delete-product?id=' + id;
        });
    </script>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>