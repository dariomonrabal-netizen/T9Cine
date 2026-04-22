package com.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.model.Actor;
import com.hibernate.model.Pelicula;
import com.hibernate.util.HibernateUtil;

public class ActorDAO {

	public List<Actor> selectAllActores() {
		Transaction transaction = null;
		List<Actor> receta = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			receta = session.createQuery("FROM Actor", Actor.class).getResultList(); // nombre de clase "FROM Ciudad"
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return receta;
	}

	public void insertActor(Actor a) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.persist(a);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al crear al actor");
				transaction.rollback();
			}
		}
	}

	public Actor obtenerMaxEdad() {
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        return session.createQuery("FROM Actor ORDER BY edad DESC", Actor.class)
	                      .setMaxResults(1)
	                      .uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	
	public void updateActor(Actor a) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.merge(a);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al actualizar al actor");
				transaction.rollback();
			}
		}
	}

	public Actor selectActorById(int id) {
		Transaction transaction = null;
		Actor a = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			a = session.get(Actor.class, id);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return a;
	}

	public void deleteActor(int id) {
		Transaction transaction = null;
		Actor a = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			a = session.get(Actor.class, id);
			session.remove(a);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al borrar al actor");
				transaction.rollback();
			}
		}
	}
}
