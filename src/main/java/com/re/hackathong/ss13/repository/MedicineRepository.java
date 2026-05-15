package com.re.hackathong.ss13.repository;

import com.re.hackathong.ss13.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class MedicineRepository {

    private SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines() {

        Session session = sessionFactory.openSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);

        // truyền parameter an toàn
        query.setParameter("currentDate", LocalDate.now());

        List<Medicine> medicines = query.getResultList();

        session.close();

        return medicines;
    }
}