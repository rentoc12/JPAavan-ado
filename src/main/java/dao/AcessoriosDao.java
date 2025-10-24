package dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import domain.Acessorios;

public class AcessoriosDao implements IAcessoriosDao {

	@Override
	public Acessorios cadastrar(Acessorios multimidia) {
		EntityManagerFactory entityManagerFactory = 
				Persistence.createEntityManagerFactory("JpaAvançado");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		entityManager.getTransaction().begin();
		entityManager.persist(multimidia);
		entityManager.getTransaction().commit();
		 
		entityManager.close();
		entityManagerFactory.close();
		return multimidia;
	}

}
