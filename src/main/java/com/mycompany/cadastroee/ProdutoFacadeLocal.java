package com.mycompany.cadastroee;

import jakarta.ejb.Local;
import java.util.List;

@Local
public interface ProdutoFacadeLocal {
    void incluir(Produto produto);
    void alterar(Produto produto);
    void excluir(Integer id);
    Produto buscarPorId(Integer id);
    List<Produto> listarTodos();
}
