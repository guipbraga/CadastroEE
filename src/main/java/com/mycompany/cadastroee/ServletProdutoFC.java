package com.mycompany.cadastroee;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ServletProdutoFC", urlPatterns = {"/ServletProdutoFC"})
public class ServletProdutoFC extends HttpServlet {

    @EJB
    private ProdutoFacadeLocal facade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");
        if (acao == null) acao = "listar";

        String destino;

        switch (acao) {
            case "formIncluir":
            case "formAlterar":
                if (acao.equals("formAlterar")) {
                    Integer id = Integer.parseInt(request.getParameter("id"));
                    Produto produto = facade.buscarPorId(id);
                    request.setAttribute("produto", produto);
                }
                destino = "ProdutoDados.jsp";
                break;

            case "incluir":
                Produto novoProduto = new Produto();
                novoProduto.setNome(request.getParameter("nome"));
                novoProduto.setPreco(Double.parseDouble(request.getParameter("preco")));
                novoProduto.setQuantidade(Integer.parseInt(request.getParameter("quantidade")));
                facade.incluir(novoProduto);
                request.setAttribute("produtos", facade.listarTodos());
                destino = "ProdutoLista.jsp";
                break;

            case "alterar":
                Produto produtoAlterar = new Produto();
                produtoAlterar.setId(Integer.parseInt(request.getParameter("id")));
                produtoAlterar.setNome(request.getParameter("nome"));
                produtoAlterar.setPreco(Double.parseDouble(request.getParameter("preco")));
                produtoAlterar.setQuantidade(Integer.parseInt(request.getParameter("quantidade")));
                facade.alterar(produtoAlterar);
                request.setAttribute("produtos", facade.listarTodos());
                destino = "ProdutoLista.jsp";
                break;

            case "excluir":
                Integer idExcluir = Integer.parseInt(request.getParameter("id"));
                facade.excluir(idExcluir);
                request.setAttribute("produtos", facade.listarTodos());
                destino = "ProdutoLista.jsp";
                break;

            default: // listar
                request.setAttribute("produtos", facade.listarTodos());
                destino = "ProdutoLista.jsp";
                break;
        }

        request.getRequestDispatcher(destino).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}