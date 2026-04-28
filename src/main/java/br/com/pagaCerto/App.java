package br.com.pagaCerto;
import br.com.pagaCerto.exception.EntidadeNaoEncontradaException;
import br.com.pagaCerto.factory.ConnectionFactory;
import br.com.pagaCerto.dao.UsuarioDao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import br.com.pagaCerto.model.Usuario;
import java.util.Scanner;


public class App 
{
    public static void main( String[] args )  throws SQLException, EntidadeNaoEncontradaException {

                Scanner scanner = new Scanner(System.in);
                UsuarioDao usuarioDao;
                System.out.println("-------Bem vindo ao PagaCerto-------");
                try {
                    usuarioDao = new UsuarioDao();
                    int escolha;
                    do {
                        System.out.println("Escolha uma opção:  1-Cadastrar,   2-Pesquisar por Código,    3-Listar,    4-Atualizar,   5-Remover,    0-Sair ");
                                escolha = scanner.nextInt();
                        switch (escolha) {
                            case 1:
                                cadastrar(scanner, usuarioDao);
                                break;
                            case 2:
                                consultarUsuario(scanner, usuarioDao);
                                break;

                            case 3:
                                getAll(usuarioDao);
                                break;
                            case 4:
                                atualizarUsuario(scanner, usuarioDao);
                                break;
                            case 5:
                                excluir(scanner, usuarioDao);
                                break;
                            case 0:
                                System.out.println("Saindo...");
                                break;
                            default:
                                System.out.println("Opção inválida! Tente novamente.");
                        }
                    } while (escolha != 0);
                    usuarioDao.fecharConexao();
                } catch (SQLException e) {
                    System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
                }
            }
            private static void cadastrar(Scanner scanner, UsuarioDao usuarioDao) throws SQLException {
                System.out.println("Digite o seu cpf:");
                String cpf = scanner.next() + scanner.nextLine();
                System.out.println("Digite seu nome completo:");
                String nome = scanner.next() + scanner.nextLine();
                System.out.println("Digite o seu email:");
                String email = scanner.next() + scanner.nextLine();
                System.out.println("Digite o seu celular:");
                String celular = scanner.next() + scanner.nextLine();
                System.out.println("Digite a sua senha:");
                String senha = scanner.next() + scanner.nextLine();
                Usuario novoUsuario = new Usuario(cpf, nome, email, celular, senha);
                try {
                    usuarioDao.cadastrar(novoUsuario);
                    System.out.println("Usuario cadastrado com sucesso!");
                } catch (SQLException e) {
                    System.err.println("Erro ao cadastrar usuario: " + e.getMessage());
                }
            }
            private static void consultarUsuario(Scanner scanner, UsuarioDao usuarioDao) {
                System.out.println("Digite o cpf que deseja pesquisar:");
                String cpf = scanner.next()  + scanner.nextLine();
                try {
                    Usuario usuario = usuarioDao.consultarUsuario(cpf);
                    System.out.println("Usuario encontrado:");
                    System.out.println(usuario.getCpfUsuario() + " - " + usuario.getNmUsuario() + ", " + usuario.getEmailUsuario() + ", " + usuario.getCelularUsuario() + " - " + usuario.getSenhaUsuario());
                } catch (SQLException | EntidadeNaoEncontradaException e) {
                    System.err.println("Erro ao pesquisar usuario: " + e.getMessage());
                }
            }
            private static void getAll(UsuarioDao usuarioDao) {
                try {
                    List<Usuario> usuarios = usuarioDao.getAll();
                    System.out.println("Lista de Usuarios:");
                    for (Usuario usuario : usuarios) {
                        System.out.println(usuario.getCpfUsuario() + " - " + usuario.getNmUsuario() + ", " + usuario.getEmailUsuario() + " " + usuario.getCelularUsuario() + "" + usuario.getSenhaUsuario());
                    }
                } catch (SQLException e) {
                    System.err.println("Erro ao listar usuarios: " + e.getMessage());
                }
            }
    private static void atualizarUsuario(Scanner scanner, UsuarioDao usuarioDao) {
        scanner.nextLine();
        System.out.println("Digite o cpf do usuario que deseja atualizar:");
        String cpf = scanner.nextLine(); // Simples e direto

        try {
            Usuario usuario = usuarioDao.consultarUsuario(cpf);

            System.out.println("Digite o novo nome:");
            String nome = scanner.nextLine();

            System.out.println("Digite o novo email:");
            String email = scanner.nextLine();

            System.out.println("Digite o novo numero do celular:");
            String celular = scanner.nextLine();

            System.out.println("Digite a nova senha:");
            String senha = scanner.nextLine();

            usuario.setNmUsuario(nome);
            usuario.setEmailUsuario(email);
            usuario.setCelularUsuario(celular);
            usuario.setSenhaUsuario(senha);

            usuarioDao.atualizarUsuario(usuario);

            System.out.println("Usuário atualizado com sucesso!");


        } catch (SQLException | EntidadeNaoEncontradaException e) {
            System.err.println("Erro ao atualizar usuario: " + e.getMessage());
        }
    }
            private static void excluir(Scanner scanner, UsuarioDao usuarioDao) {
                System.out.println("Digite o cpf do usuario que deseja remover:");
                String cpf = scanner.next() + scanner.nextLine();
                try {
                    usuarioDao.excluir(cpf);
                    System.out.println("Usuario excluido com sucesso!");
                } catch (SQLException | EntidadeNaoEncontradaException e) {
                    System.err.println("Erro ao excluir usuarios : " + e.getMessage());
                }
            }


    }

