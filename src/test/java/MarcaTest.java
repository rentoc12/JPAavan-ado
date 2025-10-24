import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import dao.IMarcaDao;
import dao.MarcaDao;
import domain.Marca;

public class MarcaTest {
	
	private IMarcaDao marcaDao;
	
	public MarcaTest() {
		marcaDao = new MarcaDao();
	}
	
	@Test
	public void cadastrar() {
		
		Marca fiat = new Marca();
		fiat.setCodigo("20");
		fiat.setNome("Fiat");
		fiat.setLocalizacao("Detroit");
		fiat = marcaDao.cadastrar(fiat);
		
		assertNotNull(fiat);
		assertNotNull(fiat.getId());
		
		Marca chevrolet = new Marca();
		chevrolet.setCodigo("14");
		chevrolet.setLocalizacao("Italia");
		chevrolet.setNome("Chevrolet");
		chevrolet = marcaDao.cadastrar(chevrolet);
		
		assertNotNull(chevrolet);
		assertNotNull(chevrolet.getId());
	}
	
		
}
