package com.student.dao;


import java.util.List;


import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import com.student.dto.StudentInformation;
/*Remove all .begin(), .commit(), .clear(), .close() calls.
 * Annotate the class with @Transactional.
 * 
 */
@Transactional
@Repository
public class StudentDAO {

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    private EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }

    public String studentRegistration(StudentInformation studentInformation) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        em.persist(studentInformation);
        em.getTransaction().commit();
        em.close();
        return "<center><h1>Registration successful</h1></center>";
    }
    public boolean studentLogin(String email, String password) {
        EntityManager em = getEntityManager();
        String select = "select stu from StudentInformation stu where stu.email = ?1 and stu.password = ?2";
        List<StudentInformation> list = em.createQuery(select)
                                          .setParameter(1, email)
                                          .setParameter(2, password)
                                          .getResultList();
        em.close();
        return !list.isEmpty();
    }

    public List<StudentInformation> studentDetails() {
        EntityManager em = getEntityManager();
        List<StudentInformation> list = em.createQuery("select stu from StudentInformation stu", StudentInformation.class)
                                          .getResultList();
        em.close();
        return list;
    }
}
