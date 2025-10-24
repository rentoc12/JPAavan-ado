package domain;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "tb_carro")
public class Carro {

	@Id
	@GeneratedValue(strategy =GenerationType.SEQUENCE, generator = "carro_seq")
	@SequenceGenerator(name = "carro_seq", sequenceName = "sq_carro", initialValue = 1, allocationSize = 1)
	private Long id;
	
	@Column(name = "codigo", length = 20, nullable = false, unique = true)
	private String codigo;
	
	@Column(name = "nome", length = 120, nullable = false)
	private String nome;
	
	@Column(name = "modelo", length = 20, nullable = false)
	private String modelo;
	
	@Column(name = "cor", length = 120, nullable = false)
	private String cor;
	
	@Column(name = "ano", length = 120, nullable = false)
	private Integer ano;
	
	@ManyToOne
	@JoinColumn(name = "id_marca_fk", foreignKey = @ForeignKey(name = "fk_marca_carro"), referencedColumnName = "id", nullable = false)
	private Marca marca;
	
	@ManyToMany(mappedBy = "carros")
	private List<Acessorios> acessorios;
	
	public Carro() {
		this.acessorios = new ArrayList<>();
	}
	
	public void add(Acessorios acessorio) {
		this.acessorios.add(acessorio);
	}
	
	
	public List<Acessorios> getAcessorios() {
		return acessorios;
	}
	public void setAcessorios(List<Acessorios> acessorios) {
		this.acessorios = acessorios;
	}
	public Marca getMarca() {
		return marca;
	}
	public void setMarca(Marca marca) {
		this.marca = marca;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public Integer getAno() {
		return ano;
	}
	public void setAno(Integer ano) {
		this.ano = ano;
	}
}
