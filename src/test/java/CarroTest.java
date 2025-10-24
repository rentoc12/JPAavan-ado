import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import dao.AcessoriosDao;
import dao.CarroDao;
import dao.IAcessoriosDao;
import dao.ICarroDao;
import dao.IMarcaDao;
import dao.MarcaDao;
import domain.Acessorios;
import domain.Carro;
import domain.Marca;


public class CarroTest {
	
	private ICarroDao carroDao;
	private IMarcaDao marcaDao;
	private IAcessoriosDao acessoriosDao;
	
	public CarroTest() {
		carroDao = new CarroDao();
		marcaDao = new MarcaDao();
		acessoriosDao = new AcessoriosDao();
	}
	
	@Test
	public void cadastrar() {
		
	Marca marca = criarMarcaFiat("1");
	Acessorios acessorios = criarAcessorioPneu("1");
	Carro carro1 = new Carro();
		carro1.setCodigo("1");
		carro1.setNome("Pulse");
		carro1.setAno(2023);
		carro1.setModelo("flex");
		carro1.setCor("azul");
		carro1.setMarca(marca);
		carro1 = carroDao.cadastrar(carro1);
	
		assertNotNull(carro1);
		assertNotNull(carro1.getId());
	
	
	Marca marca2 = criarMarcaChevrolet("2");
	Acessorios acessorios2 = criarSom("2");
	Carro carro2 = new Carro();
		carro2.setCodigo("2");
		carro2.setNome("Onix");
		carro2.setAno(2020);
		carro2.setModelo("Hatch");
		carro2.setCor("Preto");
		carro2.setMarca(marca2);
		carro2.add(acessorios2);
		carro2 = carroDao.cadastrar(carro2);
		
		assertNotNull(carro2);
		assertNotNull(carro2.getId());
	
	}
	
	private Marca criarMarcaFiat(String codigo) {
		
		Marca fiat = new Marca();
		fiat.setCodigo(codigo);
		fiat.setNome("Fiat");
		fiat.setLocalizacao("Detroit");
		return marcaDao.cadastrar(fiat);
	}
	
	private Marca criarMarcaChevrolet(String codigo) {
		
		Marca chevrolet = new Marca();
		chevrolet.setCodigo(codigo);
		chevrolet.setLocalizacao("Italia");
		chevrolet.setNome("Chevrolet");
		return marcaDao.cadastrar(chevrolet);
	}
	
	private Acessorios criarAcessorioPneu(String codigo) {
		
		Acessorios pneu = new Acessorios();
		pneu.setCodigo(codigo);
		pneu.setLote(2024D);
		pneu.setNome("pneu");
		pneu.setPreco(1500.99D);
		return acessoriosDao.cadastrar(pneu);
	}
	
	private Acessorios criarSom(String codigo) {
        Acessorios som = new Acessorios();
        som.setCodigo(codigo);
        som.setNome("Som");
        som.setPreco(800.0);
        som.setLote(354D);
        return acessoriosDao.cadastrar(som);
	}
}
