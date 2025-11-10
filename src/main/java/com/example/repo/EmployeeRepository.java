package com.example.repo;

import com.example.model.Employee;
import com.example.model.Role;
import com.example.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.math.BigDecimal;
import java.util.List;

public class EmployeeRepository {

    public Employee save(Employee e) {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            if (e.getId() == null)
                em.persist(e);
            else
                e = em.merge(e);
            em.getTransaction().commit();
            return e;
        } finally {
            em.close();
        }
    }

    public Employee findById(Long id) {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            return em.find(Employee.class, id);
        } finally {
            em.close();
        }
    }

    public List<Employee> search(String name, Role role, BigDecimal minSalary, BigDecimal maxSalary) {
        EntityManager em = JPAUtil.createEntityManager();
        try {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
            Root<Employee> root = cq.from(Employee.class);

            Predicate p = cb.conjunction();
            if (name != null && !name.trim().isEmpty()) {
                String pattern = "%" + name.trim().toLowerCase() + "%";
                p = cb.and(p, cb.or(
                        cb.like(cb.lower(root.get("firstName")), pattern),
                        cb.like(cb.lower(root.get("lastName")), pattern)));
            }
            if (role != null)
                p = cb.and(p, cb.equal(root.get("role"), role));
            if (minSalary != null)
                p = cb.and(p, cb.ge(root.get("salary"), minSalary));
            if (maxSalary != null)
                p = cb.and(p, cb.le(root.get("salary"), maxSalary));

            cq.select(root).where(p);
            TypedQuery<Employee> q = em.createQuery(cq);
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}
