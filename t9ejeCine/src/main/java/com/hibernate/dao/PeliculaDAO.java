package com.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.hibernate.model.Pelicula;
import com.hibernate.util.HibernateUtil;

public class PeliculaDAO {

	public List<Pelicula> selectAllPeliculas() {
		Transaction transaction = null;
		List<Pelicula> ingredientes = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			ingredientes = session.createQuery("FROM Pelicula", Pelicula.class).getResultList(); 
																										
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return ingredientes;
	}

	public void insertPeliculas(Pelicula p) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.persist(p);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al crear las peliculas");
				transaction.rollback();
			}
		}
	}

	public void updatePeliculas(Pelicula p) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.merge(p);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al actualizar las peliculas");
				transaction.rollback();
			}
		}
	}

	public Pelicula selectPeliculaById(int id) {
		Transaction transaction = null;
		Pelicula p= null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			p = session.get(Pelicula.class, id);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return p;
	}
	
	public Pelicula obtenerMaxDuracion() {
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        return session.createQuery("FROM Pelicula ORDER BY duracion DESC", Pelicula.class)
	                      .setMaxResults(1)
	                      .uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	
	public void deletePeliculas(int id) {
		Transaction transaction = null;
		Pelicula p = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			p = session.get(Pelicula.class, id);
			session.remove(p);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al borrar la pelicula");
				transaction.rollback();
			}
		}
	}
}
