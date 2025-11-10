package com.example.repo;

import com.example.model.Employee;
import com.example.model.PerformanceReview;
import com.example.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class ReviewRepository {

    public PerformanceReview save(PerformanceReview r) {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            if (r.getId() == null)
                em.persist(r);
            else
                r = em.merge(r);
            em.getTransaction().commit();
            return r;
        } finally {
            em.close();
        }
    }

    public List<PerformanceReview> findByEmployeeId(Long employeeId) {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            TypedQuery<PerformanceReview> q = em.createQuery(
                    "SELECT r FROM PerformanceReview r JOIN FETCH r.employee WHERE r.employee.id = :id ORDER BY r.reviewDate DESC",
                    PerformanceReview.class);
            q.setParameter("id", employeeId);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Employee findEmployeeById(Long id) {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            return em.find(Employee.class, id);
        } finally {
            em.close();
        }
    }

    public java.util.List<PerformanceReview> findAll() {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            TypedQuery<PerformanceReview> q = em.createQuery(
                    "SELECT r FROM PerformanceReview r JOIN FETCH r.employee ORDER BY r.reviewDate DESC",
                    PerformanceReview.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}
