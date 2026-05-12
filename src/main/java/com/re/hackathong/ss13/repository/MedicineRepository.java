package com.re.hackathong.ss13.repository;

import com.re.hackathong.ss13.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines() {
        Session session = sessionFactory.getCurrentSession();

        // 1. Viết câu lệnh HQL (Lưu ý: Medicine là tên Class, expiryDate là tên biến)
        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        // 2. Tạo đối tượng Query
        Query<Medicine> query = session.createQuery(hql, Medicine.class);

        // 3. Truyền tham số an toàn (Named Parameter) để chống SQL Injection
        query.setParameter("today", LocalDate.now());

        // 4. Trả về kết quả
        return query.getResultList();
    }
}