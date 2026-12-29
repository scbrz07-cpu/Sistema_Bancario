package orientacao1;
import java.util.Scanner;
import java.util.ArrayList;
class Cliente{
	private String nome;
	private String telefone;
	private String cpf;
	public Cliente(String nome,String telefone,String cpf) {
		this.nome = nome;
		this.telefone = telefone;
		this.cpf = cpf;
	}
	public String getNome() {
		return nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public String getCpf() {
		return cpf;
	}
	public void exibirResumo() {
		System.out.println("Nome do cliente: "+ getNome()+"||Telefone cadastrado: "+getTelefone()+"||Cpf da conta: "+getCpf() );
	}
	
}
abstract class contaBancaria{
	
	private int numeroConta;
	protected double saldo;
	private Cliente titular;
	
	public contaBancaria(int numeroConta,Cliente titular) {
		this.numeroConta = numeroConta;
		this.titular = titular;
		this.saldo = 0.0;
	}
	public int getNumeroConta() {
		return numeroConta;
	}
	public Cliente getTitular() {
		return titular;
	}
	public double getSaldo() {
		return saldo;
	}
	public void depositar(double valor) {
		if(valor>0) {
			this.saldo+=valor;
		}
		else {
			System.out.printf("Valor insuficiente!!");
		}
	}
	public abstract boolean sacar(double valor);
	public void transferir(double valor,contaBancaria contaDestino) {
	  
	  if(this.sacar(valor)) {
		contaDestino.depositar(valor);  
	    System.out.printf("Sucesso!! sua tranferencia de R$ %.2f foi feito com exito!",valor);
	  }
	  else {
		  System.out.printf("Erro.Valor invalido.");
	  }
			
		}
	public void exibirExtrato() {
	    System.out.println("%n=========================================%n");
	    System.out.println("Tipo da Conta: " + this.getClass().getSimpleName());
	    System.out.println("Número da Conta: " + this.numeroConta);
	    titular.exibirResumo();
	    System.out.printf("Saldo Atual: R$ %.2f%n", this.saldo);
	    System.out.println("=========================================");
	}

	}
class contaCorrente extends contaBancaria{
 private double taxaOperacao = 2.50;
 
	public contaCorrente(int numeroConta,Cliente titular ){
		super(numeroConta,titular);
	}
	@Override 
	public boolean sacar(double valor) {
		double valorTotal = valor + taxaOperacao;
		
		if(valor>0 && saldo>=(valorTotal)) {
			saldo -= valorTotal;
			return true;
		}
		else {
			System.out.printf("**Saldo insuficiente ou valor invalido para saque.%n");
			return false;
		}
	}
}
class contaPoupanca extends contaBancaria{
	private double taxaRendimento = 0.01;
	
	public contaPoupanca(int numeroConta,Cliente titular) {
		super(numeroConta,titular);
		
	}
	@Override
	public boolean sacar(double valor) {
		if(valor>0 && saldo>=valor) {
			saldo-=valor;
			return true;
		}
		else {
			System.out.printf("**Valor invalido.%n");
			return false;
		}
	}
	public void aplicarRendimento() {
		saldo += saldo*taxaRendimento;
	}
}
public class Sistema_Bancario {

	public static void main(String[] args) {
	 Scanner leia = new Scanner(System.in);
	 ArrayList<contaBancaria>Lista = new ArrayList<>();
	 
	 int contador = 0;
	 while(contador!=7) {
		 System.out.printf("%n---- Tabela de opçoes ----%n");
		 System.out.printf("**Digite 1 para cadastrar uma conta corrente.%n **Digite 2 para abrir uma conta popança.%n **Digite 3 para realisar um deposito.%n **Digite 4 para realizar um saque.%n **Digite 5 para uma transferencia entre contas.%n **Digite 6 para a lista de contas e extratos.%n **Diigte 7 para sair.%n Opçao:");
		 contador = leia.nextInt();
		 leia.nextLine();
		 if(contador == 1) {
			 System.out.printf("Digite o nome do cliente:");
			 String nome = leia.nextLine();
			 System.out.printf("Digite o numero de telefone do Cliente:");
			 String telefone = leia.nextLine();
			 System.out.printf("Digite o cpf do Cliente:");
			 String cpf = leia.nextLine();
			 Cliente meuTitular = new Cliente(nome,telefone,cpf);
			 
			 System.out.printf("Digite o numero da conta:");
			 int numeroConta = leia.nextInt();
			
			 contaCorrente novaConta = new contaCorrente(numeroConta,meuTitular);
			
			 Lista.add(novaConta);
			 System.out.printf("Conta corrente registrada com sucesso!!");
		 }
		 else if(contador == 2) {
			 System.out.printf("Digite o nome do cliente:");
			 String nome = leia.nextLine();
			 System.out.printf("Digite o numero de telefone do Cliente:");
			 String telefone = leia.nextLine();
			 System.out.printf("Digite o cpf do Cliente:");
			 String cpf = leia.nextLine();
			 Cliente meuTitular = new Cliente(nome,telefone,cpf);
			 
			  System.out.printf("Digite o numero da conta: ");
			  int numeroConta = leia.nextInt();
			  
			  contaPoupanca novaConta = new contaPoupanca(numeroConta,meuTitular);
			  Lista.add(novaConta);
			  System.out.printf("Conta poupança registrada com sucesso!!");
		 }
		 else if(contador == 3) {
			 System.out.printf("Digite o numero da conta para a transfencia ser feita:");
			 int numBusca = leia.nextInt();
			 
			 contaBancaria contaEncontrada = null;
			for(int i = 0;i<Lista.size();i++) {
				if(Lista.get(i).getNumeroConta() == numBusca) {
					contaEncontrada = Lista.get(i);
					break;
				}
			}
			if(contaEncontrada != null) {
			System.out.printf("Digite o valor da transferencia:");
			double valorTrans = leia.nextDouble();
			contaEncontrada.depositar(valorTrans);
			}
			else {
				System.out.printf("Conta não encontrada!");
			}
		 }
		 else if(contador == 4) {
			 System.out.printf("Digite o numero da conta para o saque ser feito:");
			 int numeroBusca = leia.nextInt();
			 
			 contaBancaria contaEncontrada = null;
			 for(int i = 0;i<Lista.size();i++) {
				 if(Lista.get(i).getNumeroConta() == numeroBusca) {
					 contaEncontrada = Lista.get(i);
					 break;
				 }
			 }
			 if(contaEncontrada != null) {
				 System.out.printf("Digite o valor que deseja sacar:");
				 double valorSaque = leia.nextDouble();
				 leia.nextLine();
					 
				 if(contaEncontrada.sacar(valorSaque)) {
					 System.out.printf("Saque realizado com sucesso!Seu noovo saldo: R$ %.2f%n", contaEncontrada.getSaldo());
				 }
			 }
			 
			 else {
				 System.out.printf("Conta nao encontrada.%n");
			 }
		 }
		 else if(contador == 5) {
			 System.out.printf("Digite o numero da conta Origem:");
			 int numOrigem = leia.nextInt();
			 
			 System.out.printf("Digite o numero da conta de destino:");
			 int numDoom = leia.nextInt();
			 
			 contaBancaria Origem = null;
			 contaBancaria Doom = null;
			 
			 for(int i = 0;i<Lista.size();i++) {
				 if(Lista.get(i).getNumeroConta() == numOrigem) {
					 Origem = Lista.get(i);
				 }
				 if(Lista.get(i).getNumeroConta() == numDoom) {
					 Doom = Lista.get(i);
				 }
				 
			 }
			 if(Origem != null && Doom != null) {
				 if(Origem == Doom) {
					 System.out.printf("Erro.A conta de Origem e a de Destino nao podem ser as mesmas.%n");
				 }
				 else {
					 System.out.printf("Digite o valor dea transferencia: ");
					 double valorBenca = leia.nextDouble();
					 leia.nextLine();
					 
					 Origem.transferir(valorBenca,Doom);
				 }
				 
			 }
			 else {
			        System.out.printf("Uma ou ambas as contas não foram encontradas.%n");
			    }
		 }
		 else if(contador == 6) {
			 if(Lista.isEmpty()) {
				 System.out.printf("Nenhuma conta cadastrada no sistema ainda. ");
			 }
			 else {
			 for(int i = 0;i<Lista.size();i++) {
				 Lista.get(i).exibirExtrato();
			 }
			 }
		 }
	 }

	}

}
