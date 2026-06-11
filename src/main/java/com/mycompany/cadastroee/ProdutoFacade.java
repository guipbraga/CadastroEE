package com.mycompany.cadastroee;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ProdutoFacade implements ProdutoFacadeLocal {

    @PersistenceContext(unitName = "CadastroEE-ejbPU")
    private EntityManager em;

    @Override
    public void incluir(Produto produto) {
        em.persist(produto);
    }

    @Override
    public void alterar(Produto produto) {
        em.merge(produto);
    }

    @Override
    public void excluir(Integer id) {
        Produto p = em.find(Produto.class, id);
        if (p != null) em.remove(p);
    }

    @Override
    public Produto buscarPorId(Integer id) {
        return em.find(Produto.class, id);
    }

    @Override
    public List<Produto> listarTodos() {
        return em.createQuery("SELECT p FROM Produto p", Produto.class).getResultList();
    }
}