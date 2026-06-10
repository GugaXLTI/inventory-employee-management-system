	import java.util.Scanner;
	import java.util.Locale;
	import java.util.ArrayList;
	
	public class Main {
		public static void main(String[] args) {
			Locale.setDefault(Locale.US);
			Scanner sc = new Scanner(System.in);
			
			ArrayList<Componente> componentes = new ArrayList<>();
			ArrayList<Funcionario> funcionarios = new ArrayList<>();
			
			int op;
			int proximo_id_funcionario = 1;
			int proximo_id_componente = 1;
			int proximo_id_categoria = 1;
			String usuario = "";
			String senha = "";
			String conta_usuario = "";
			String conta_senha = "";
			boolean conta_criada = false;
			boolean login = false;
			
			System.out.println("Escolha uma das opções abaixo: ");
			System.out.println("");
			
			do {
				
			
			
			System.out.println("[1] - CRIAR CONTA.");
			System.out.println("[2] - LOGIN.");
			System.out.println("[3] - CADASTRAR FUNCIONÁRIO.");
			System.out.println("[4] - CONSULTAR FUNCIONÁRIO.");
			System.out.println("[5] - REMOVER FUNCIONÁRIO");
			System.out.println("[6] - CADASTRAR COMPONENTE.");
			System.out.println("[7] - ADICIONAR CATEGORIA AO COMPONENTE.");
			System.out.println("[8] - CONSULTAR COMPONENTE.");
			System.out.println("[9] - REMOVER COMPONENTE.");
			System.out.println("[10] - LOGOUT ");
			System.out.println("[11] - SAIR");
			op = sc.nextInt();
			sc.nextLine();
			
			switch(op) {
			
			case 1:
				if(conta_criada) {
					System.out.println("Conta já existente.");
				}
				else {
					System.out.println("### CRIAR CONTA ###");
					System.out.println("");
					
					System.out.println("Crie seu usuário: ");
					usuario = sc.nextLine();
					System.out.println("Crie sua senha: ");
					senha = sc.nextLine();
					conta_criada = true;
					System.out.println("");
					System.out.println("Conta criada com sucesso!");
					System.out.println("");
				}
				break;
				
			case 2:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(login) {
					System.out.println("Login já realizado.");
				}
				else {
					while(!login) {
						System.out.println("### LOGIN ###");
						System.out.println("");
						
						System.out.println("Digite seu usuário: ");
						conta_usuario = sc.nextLine();
						System.out.println("Digite sua senha: ");
						conta_senha = sc.nextLine();
						if(conta_usuario.equals(usuario) && conta_senha.equals(senha)) {
							login = true;
							System.out.println("");
							System.out.println("Login realizado com sucesso!");
							System.out.println("");
						}
						else {
							System.out.println("Usuário ou senha incorretos.");
						}
					}				
				}
				break;
				
			case 3:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### CADASTRAR FUNCIONARIO ###");
					System.out.println("");
					
					Funcionario fun = new Funcionario();
					
					fun.id = proximo_id_funcionario;
					proximo_id_funcionario++;
					
					System.out.println("Nome do funcionário: ");
					fun.nome = sc.nextLine();
					System.out.println("Setor: ");
					fun.setor = sc.nextLine();
					System.out.println("Função: ");
					fun.funcao = sc.nextLine();
					System.out.println("Cargo: ");
					fun.cargo = sc.nextLine();
					System.out.println("Salário: ");
					fun.salario = sc.nextDouble();
					
					funcionarios.add(fun);
					System.out.println("");
					System.out.println("Funcionário cadastrado com sucesso!");
					System.out.println("ID - " + fun.id + " - nome: " + fun.nome + " gerado com sucesso!");
					System.out.println("");	
				}
				break;
				
			case 4:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### CONSULTAR FUNCIONÁRIO ###");
					System.out.println("");
					
					System.out.println("Digite o ID do funcionário: ");
					int id_funcionario = sc.nextInt();
					boolean encontrado = false;
					
					for(Funcionario f : funcionarios) {
						if(id_funcionario == f.id) {
							encontrado = true;
							System.out.println("ID funcionário: " + f.id);
							System.out.println("Nome: " + f.nome);
							System.out.println("Setor: " + f.setor);
							System.out.println("Função: " + f.funcao);
							System.out.println("Cargo: " + f.cargo);
							System.out.println("Salário: " + f.salario);
							System.out.println("");
						}
					}
					if(!encontrado) {
						System.out.println("ID: " + id_funcionario + " não encontrado.");
					}
				}
				break;
				
			case 5:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### REMOVER FUNCIONÁRIO ###");
					System.out.println("");
					
					System.out.println("Digite o ID do funcionário: ");
					int id_funcionario = sc.nextInt();
					int posicao = -1;
					
					for(int i = 0; i < funcionarios.size(); i++) {
						if(funcionarios.get(i).id == id_funcionario) {
							posicao = i;
							break;
						}
					}
					if(posicao != -1) {
						funcionarios.remove(posicao);
						System.out.println("");
						System.out.println("Funcionário removido com sucesso!");
						System.out.println("");
					}
					else {
						System.out.println("");
						System.out.println("ID: " + id_funcionario + " não encontrado.");
						System.out.println("");
					}
				}
				break;
				
			case 6:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### CADASTRAR COMPONENTE ###");
					System.out.println("");
					
					Componente comp = new Componente();
					comp.id = proximo_id_componente;
					proximo_id_componente++;
					
					System.out.println("Nome do componente: ");
					comp.nome = sc.nextLine();
					System.out.println("Lote: ");
					comp.lote = sc.nextInt();
					sc.nextLine();
					System.out.println("Quantidade: ");
					comp.quantidade = sc.nextInt();
					
					componentes.add(comp);
					
					System.out.println("");
					System.out.println("Componente cadastrado com sucesso!");
					System.out.println("ID - " + comp.id + " - gerado com sucesso!");
					System.out.println("");
				}
				break;
				
			case 7:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### ADICIONAR CATEGORIA AO COMPONENTE ###");
					System.out.println("");
					
					System.out.println("Digite o ID do componente: ");
					int id_componente = sc.nextInt();
					boolean encontrado = false;
					
					for(Componente c : componentes) {
						if(id_componente == c.id) {
							encontrado = true;
							System.out.println("");
							System.out.println("Componente encontrado!");
							System.out.println("");
							
							Categoria cat = new Categoria();
							
							cat.id = proximo_id_categoria;
							proximo_id_categoria++;
							
							sc.nextLine();
							System.out.println("Digite a categoria: ");
							cat.categoria = sc.nextLine();
							
							c.categorias.add(cat);
							System.out.println("");
							System.out.println("Categoria adicionado ao Item!");
							System.out.println("ID " + cat.id + " - categoria: " + cat.categoria +  " - gerado com sucesso!");
							System.out.println("");
						}
					}
					if(!encontrado) {
						System.out.println("ID: " + id_componente + " não encontrado.");
					}
				}
				break;
				
			case 8:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### CONSULTAR COMPONENTE ###");
					System.out.println("");
					
					System.out.println("Digite o ID do componente: ");
					int id_componente = sc.nextInt();
					boolean encontrado = false;
					
					for(Componente comp : componentes) {
						if(id_componente == comp.id) {
							encontrado = true;
							System.out.println("");
							System.out.println("Componente encontrado!");
							System.out.println("ID componente: " + comp.id);
							System.out.println("Componente: " + comp.nome);
							System.out.println("Quantidade: " + comp.quantidade);
							System.out.println("Lote: " + comp.lote);
							System.out.println("");
							
							if(comp.categorias.isEmpty()) {
								System.out.println("Nenhuma categoria cadastrada ao Item.");
							}
							else {
								System.out.println("Categoria do componente - " + comp.nome);
								System.out.println("");
								
								for(Categoria cat : comp.categorias) {
									System.out.println("Categoria: " + cat.categoria);
								}
							}
						}
					}
					if(!encontrado) {
						System.out.println("ID: " + id_componente + " não encontrado.");
					}
				}
				break;
				
			case 9:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					System.out.println("### REMOVER COMPONENTE ###");
					System.out.println("");
					
					System.out.println("Digite o ID do componente: ");
					int id_componente = sc.nextInt();
					int posicao = -1;
				
					for(int i = 0; i < componentes.size(); i++){
						if(componentes.get(i).id == id_componente) {
							posicao = i;
							break;
						}
					}
					if(posicao != -1) {
						componentes.remove(posicao);
						System.out.println("");
						System.out.println("Componente removido com sucesso!");
						System.out.println("");
					}
					else {
						System.out.println("ID: " + id_componente + " não encontrado.");
					}
				}	
				break;
				
			case 10:
				if(!conta_criada) {
					System.out.println("Crie uma conta.");
				}
				else if(!login) {
					System.out.println("Faça login para acessar.");
				}
				else {
					login = false;
					System.out.println("Logout realizado com sucesso!");
				}
				break;
					
			default:
				System.out.println("Opção inválida.");
				break;
				
			}// chave do switch;
			
			}while(op != 11);
			
			sc.close();
		}
	}