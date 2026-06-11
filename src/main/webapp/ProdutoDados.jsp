<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.cadastroee.Produto"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Dados do Produto</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body class="container">
        <h2 class="mt-3">Dados do Produto</h2>
        <%
            Produto produto = (Produto) request.getAttribute("produto");
            String acao = request.getParameter("acao");
            Integer id = null;
            String nome = "";
            String preco = "";
            String quantidade = "";
            if (produto != null) {
                id = produto.getId();
                nome = produto.getNome();
                preco = String.valueOf(produto.getPreco());
                quantidade = String.valueOf(produto.getQuantidade());
                acao = "alterar";
            } else {
                acao = "incluir";
            }
        %>
        <form action="ServletProdutoFC" method="post" class="form">
            <input type="hidden" name="acao" value="<%= acao %>">
            <input type="hidden" name="id" value="<%= id != null ? id : "" %>">
            <div class="mb-3">
                <label class="form-label">Nome</label>
                <input type="text" name="nome" value="<%= nome %>" class="form-control">
            </div>
            <div class="mb-3">
                <label class="form-label">Preço</label>
                <input type="text" name="preco" value="<%= preco %>" class="form-control">
            </div>
            <div class="mb-3">
                <label class="form-label">Quantidade</label>
                <input type="text" name="quantidade" value="<%= quantidade %>" class="form-control">
            </div>
            <button type="submit" class="btn btn-primary">Salvar</button>
        </form>
    </body>
</html>
