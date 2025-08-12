package Pratica;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Funcionario extends Pessoa {
	private BigDecimal salario;
	private String funcao;

	public Funcionario(String nome, LocalDate data_nascimento, BigDecimal salario, String funcao) {
		super(nome, data_nascimento);
		this.salario = salario;
		this.funcao = funcao;

	}
	
	public BigDecimal getSalario() {
		return salario;
	}
	
	public String getFuncao() {
		return funcao;
	}

	public void setSalario(BigDecimal salario) {
		this.salario=salario;
		
	}
	
		

}
