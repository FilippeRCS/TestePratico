package Pratica;

import java.text.DecimalFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Principal {
	
		public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Funcionario> funcionarios=new ArrayList<>();
		
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		
		DecimalFormat formatoMilhar = new DecimalFormat("#,##0.00");
		
		
		
		//3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela 
		funcionarios.add(
				new Funcionario("Maria", LocalDate.of(2000, 10, 18),new BigDecimal("2009.44"), "Operador"));
		funcionarios.add(
				new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(
        		new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(
        		new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(
        		new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(
        		new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(
        		new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(
        		new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(
        		new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(
        		new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
        
        
        //3.2 – Remover o funcionário “João” da lista.
        funcionarios.removeIf(funcionario_remove->funcionario_remove.getNome().contains("João"));
        
        
        System.out.print("________________________________"
        		+ "\n\tTabela de Funcionários \n");
        
        /*
         3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
        • informação de data deve ser exibido no formato dd/mm/aaaa;
        • informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
        */
        
        for (Funcionario funcionario : funcionarios) {
			System.out.print(funcionario.getNome()+" | "+funcionario.getData_nasciemnto().format(formatoData)+" | "
							+formatoMilhar.format(funcionario.getSalario())+" | "+ funcionario.getFuncao()+"\n");
		
        }
        
        
        
        // 3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
          
        System.out.print("________________________________"
        		+ "\n\tTabela de Funcionários \n");
        for (Funcionario funcionario : funcionarios) {
        	funcionario.setSalario(funcionario.getSalario().multiply(new BigDecimal("1.10")));
        	System.out.print(funcionario.getNome()+" | "+funcionario.getData_nasciemnto().format(formatoData)+" | "
				+formatoMilhar.format(funcionario.getSalario())+" | "+ funcionario.getFuncao()+"\n");
        }
        
        
        
        //3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        Map<String, List<Funcionario>> MapFuncionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        
        
        // 3.6 – Imprimir os funcionários, agrupados por função.
        System.out.println("\n--- Funcionários, agrupados por função ---");
        MapFuncionariosPorFuncao.forEach((funcao, lista) -> {
        	
            System.out.println(funcao + ":");
            lista.forEach(f -> System.out.println(" - " + f.getNome()));
        }
        );
        
        
        
        System.out.println("\n--- Funcionários que fazem aniversário no mês 10 e 12 ---");
        //3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.   
       for (Funcionario funcionario : funcionarios) {
    	   if(funcionario.getData_nasciemnto().getMonthValue() == 10 ||
           funcionario.getData_nasciemnto().getMonthValue() == 12){
                	   System.out.println(funcionario.getNome());
                   }
		
       }
       
       
       
       //3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
       System.out.println("\n--- Funcionário com a maior idade, exibir os atributos: nome e idade ---");
       
      Funcionario maisVelho = Collections.max(funcionarios, Comparator.comparing(
    		   f -> f.getData_nasciemnto().isBefore(LocalDate.now()) ? Period.between(f.getData_nasciemnto(), LocalDate.now()).getYears() : 0));
      int idade = Period.between(maisVelho.getData_nasciemnto(), LocalDate.now()).getYears();
      System.out.println("\nMais velho: " + maisVelho.getNome() + " - " + idade + " anos");  
      
      
      
      //3.10 – Imprimir a lista de funcionários por ordem alfabética.
      System.out.println("\n--- Lista de funcionários por ordem alfabética ---");
      funcionarios.stream()
              .sorted(Comparator.comparing(Funcionario::getNome))
              .forEach(f -> System.out.println(f.getNome()));
      
      
      
      
      //3.11 – Imprimir o total dos salários dos funcionários.
      System.out.println("\n--- Total dos salários dos funcionários ---");
      BigDecimal SomaTotal= new BigDecimal(0);
      for (Funcionario funcionario : funcionarios) {
    	  SomaTotal= SomaTotal.add(funcionario.getSalario());
      }
      System.out.println("\nTotal salários: " + formatoMilhar.format(SomaTotal));
      
      
      
      //3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
      System.out.println("\n--- Quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00 ---");
      
      BigDecimal salarioMin= new BigDecimal("1212.00");
      
      for (Funcionario funcionario : funcionarios) {
    	  BigDecimal qtd = funcionario.getSalario().divide(salarioMin,2);
          System.out.println(funcionario.getNome() +": Ganha " + qtd + " salários mínimos");
      }
      
     

      
	            
	

		       
		        
		     
		        

		       

		

	}
		

}
