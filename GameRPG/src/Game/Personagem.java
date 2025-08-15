package Game;

public class Personagem {
	private String nome;
	private int nivelVida;
	private int nivelPoder;
	private int personagem;
	
	public Personagem(String nome, int nivelVida, int nivelPoder, int personagem) {
		super();
		this.nome = nome;
		this.nivelVida = nivelVida;
		this.nivelPoder = nivelPoder;
		this.personagem = personagem;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getNivelVida() {
		return nivelVida;
	}
	public void setNivelVida(int nivelVida) {
		this.nivelVida = nivelVida;
	}
	public int getNivelPoder() {
		return nivelPoder;
	}
	public void setNivelPoder(int nivelPoder) {
		this.nivelPoder = nivelPoder;
	}
	public int getPersonagem() {
		return personagem;
	}
	public void setPersonagem(int personagem) {
		this.personagem = personagem;
	}
	
	
}
