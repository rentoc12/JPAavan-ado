
package domain;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "tb_acessorios")
public class Acessorios {
	
	@Id
	@GeneratedValue(strategy =GenerationType.SEQUENCE, generator = "acessorios_seq")
	@SequenceGenerator(name = "acessorios_seq", sequenceName = "sq_acessorios", initialValue = 1, allocationSize = 1)
	private Long id;
	
	@Column(name = "codigo", length = 20, nullable = false, unique = true)
	private String codigo;
	
	@Column(name = "nome", length = 20, nullable = false)
	private String nome;
	
	@Column(name = "preco", length = 20, nullable = false)
	private Double preco;
	
	@Column(name = "lote", length = 20, nullable = false)
	private Double lote;
	
	@ManyToMany(cascade = {CascadeType.ALL})
	@JoinTable(
			name = "tb_acessorios_carros", 
			joinColumns = { @JoinColumn(name = "id_acessorios_fk")}, 
	inverseJoinColumns = { @JoinColumn(name = "id_carro_fk")} )
	private List<Carro> carros;
	
	

	
	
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
	public Double getPreco() {
		return preco;
	}
	public void setPreco(Double preco) {
		this.preco = preco;
	}
	public Double getLote() {
		return lote;
	}
	public void setLote(Double lote) {
		this.lote = lote;
	}
	
	
}
