import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import dao.AcessoriosDao;
import dao.IAcessoriosDao;
import domain.Acessorios;

public class AcessoriosTest {
	
	private IAcessoriosDao acessoriosDao;
	
	public AcessoriosTest() {
		acessoriosDao = new AcessoriosDao();
	}
	
	@Test
	public void cadastrar() {
		
		Acessorios multimidia = new Acessorios();
		multimidia.setCodigo("1");
		multimidia.setLote(2020D);
		multimidia.setNome("Multimidia");
		multimidia.setPreco(388.90D);
		multimidia = acessoriosDao.cadastrar(multimidia);
		
		assertNotNull(multimidia);
		assertNotNull(multimidia.getId());
		
		Acessorios pneu = new Acessorios();
		pneu.setCodigo("2");
		pneu.setLote(2024D);
		pneu.setNome("pneu");
		pneu.setPreco(1500.99D);
		pneu = acessoriosDao.cadastrar(pneu);
	}
}
