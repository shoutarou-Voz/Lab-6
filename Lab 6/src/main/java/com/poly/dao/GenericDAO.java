package com.poly.dao;

import java.util.List;

import com.poly.util.JpaUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

public abstract class GenericDAO<T, ID> {
    protected EntityManager em;
    private Class<T> entityClass;

    public GenericDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    protected void open() {
        if (em == null || !em.isOpen()) {
            em = JpaUtil.getEntityManager();
        }
    }

    protected void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }

    public T findById(ID id) {
        open();
        T entity = em.find(entityClass, id);
        close();
        return entity;
    }

    public List<T> findAll() {
        open();
        TypedQuery<T> query = em.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass);
        List<T> list = query.getResultList();
        close();
        return list;
    }

    public void save(T entity) {
        open();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(entity);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            close();
        }
    }

    public void update(T entity) {
        open();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(entity);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            close();
        }
    }

    public void delete(T entity) {
        open();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.remove(em.contains(entity) ? entity : em.merge(entity));
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            close();
        }
    }
}