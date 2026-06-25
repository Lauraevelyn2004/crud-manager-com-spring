package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Address;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.User;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Categoria;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities.Produto;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.AdrressRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.UserRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.CategoriaRepository;
import br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.repositories.ProdutoRepository;

@Component
public class InitializeDataBase implements CommandLineRunner {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AdrressRepository adrressRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Autowired
	private ProdutoRepository produtoRepository;
	
	@Override
	public void run(String... args) throws Exception {
		// ==========================================
		// INICIALIZAÇÃO DE ENDEREÇOS E USUÁRIOS
		// ==========================================
		Address aEmerson = new Address();
		aEmerson.setPlace("Rua emerson");
		aEmerson.setNumber("10");
		aEmerson.setZipCode("130000");
		adrressRepository.save(aEmerson);
		
		Address aLuiza = new Address();
		aLuiza.setPlace("Rua luiza");
		aLuiza.setNumber("11");
		aLuiza.setZipCode("131000");
		adrressRepository.save(aLuiza);
		
		Address aAna = new Address();
		aAna.setPlace("Rua ana");
		aAna.setNumber("12");
		aAna.setZipCode("132000");
		adrressRepository.save(aAna);
		
		adrressRepository.flush();
				
		User emerson = new User();
		emerson.setName("Emerson Carvalho");
		emerson.setGender("M");
		emerson.setEmail("emerson@mail.com");
		emerson.setAddress(aEmerson);
		
		User luiza = new User();
		luiza.setName("Luiza Carvalho");
		luiza.setGender("F");
		luiza.setEmail("lu@mail.com");
		luiza.setAddress(aLuiza);
		
		User ana = new User();
		ana.setName("Ana Carvalho");
		ana.setGender("F");
		ana.setEmail("ana@mail.com");
		ana.setAddress(aAna);
		
		userRepository.save(emerson);
		userRepository.save(luiza);
		userRepository.save(ana);


		// ==========================================
		// INICIALIZAÇÃO DE CATEGORIAS
		// ==========================================
		Categoria informatica = new Categoria();
		informatica.setCodigo("INF01");
		informatica.setNome("Informática");
		informatica.setDescricao("Equipamentos, periféricos e acessórios de computação");
		categoriaRepository.save(informatica);

		Categoria eletro = new Categoria();
		eletro.setCodigo("ELETR02");
		eletro.setNome("Eletrodomésticos");
		eletro.setDescricao("Aparelhos eletrônicos para facilitar o dia a dia no lar");
		categoriaRepository.save(eletro);

		Categoria games = new Categoria();
		games.setCodigo("GAME03");
		games.setNome("Games e Consoles");
		games.setDescricao("Videogames, jogos físicos e acessórios gamer");
		categoriaRepository.save(games);

		Categoria livros = new Categoria();
		livros.setCodigo("LIVR04");
		livros.setNome("Livros e Papelaria");
		livros.setDescricao("Literatura, material escolar e escritório");
		categoriaRepository.save(livros);

		Categoria moda = new Categoria();
		moda.setCodigo("MODA05");
		moda.setNome("Vestuário e Moda");
		moda.setDescricao("Roupas, calçados e acessórios de moda");
		categoriaRepository.save(moda);

		// Consolida as categorias no banco para podermos associar aos produtos
		categoriaRepository.flush();


		// ==========================================
		// INICIALIZAÇÃO DE PRODUTOS
		// ==========================================
		
		// Produtos de Informática
		Produto smartphone = new Produto();
		smartphone.setNome("Smartphone Edge");
		smartphone.setDescricao("Celular Android com armazenamento de 128GB");
		smartphone.setPreco(1399.90);
		smartphone.setEstoque(20);
		smartphone.setCategoria(informatica);
		produtoRepository.save(smartphone);

		Produto mousepad = new Produto();
		mousepad.setNome("Mouse Pad Gaming XL");
		mousepad.setDescricao("Mouse pad extra grande com base antiderrapante");
		mousepad.setPreco(89.90);
		mousepad.setEstoque(45);
		mousepad.setCategoria(informatica);
		produtoRepository.save(mousepad);

		Produto monitor = new Produto();
		monitor.setNome("Monitor Ultrawide 29\"");
		monitor.setDescricao("Monitor IPS 75Hz Full HD com bordas finas");
		monitor.setPreco(1150.00);
		monitor.setEstoque(12);
		monitor.setCategoria(informatica);
		produtoRepository.save(monitor);

		Produto teclado = new Produto();
		teclado.setNome("Teclado Mecânico RGB");
		teclado.setDescricao("Teclado mecânico com switches azuis e iluminação personalizável");
		teclado.setPreco(250.00);
		teclado.setEstoque(30);
		teclado.setCategoria(informatica);
		produtoRepository.save(teclado);

		// Produtos de Eletrodomésticos
		Produto aspirador = new Produto();
		aspirador.setNome("Aspirador Robot Pro");
		aspirador.setDescricao("Aspirador inteligente com função de passar pano");
		aspirador.setPreco(899.00);
		aspirador.setEstoque(8);
		aspirador.setCategoria(eletro);
		produtoRepository.save(aspirador);

		Produto airfryer = new Produto();
		airfryer.setNome("Fritadeira Air Fryer 4L");
		airfryer.setDescricao("Fritadeira sem óleo digital com painel touch");
		airfryer.setPreco(349.90);
		airfryer.setEstoque(15);
		airfryer.setCategoria(eletro);
		produtoRepository.save(airfryer);

		Produto cafeteira = new Produto();
		cafeteira.setNome("Cafeteira Expresso 15 Bar");
		cafeteira.setDescricao("Cafeteira multicápsulas e pó com espumador de leite");
		cafeteira.setPreco(420.00);
		cafeteira.setEstoque(22);
		cafeteira.setCategoria(eletro);
		produtoRepository.save(cafeteira);

		// Produtos de Games
		Produto consolePS5 = new Produto();
		consolePS5.setNome("Console PlayStation 5");
		consolePS5.setDescricao("Console de última geração com leitor de disco");
		consolePS5.setPreco(4499.00);
		consolePS5.setEstoque(5);
		consolePS5.setCategoria(games);
		produtoRepository.save(consolePS5);

		Produto controlePS5 = new Produto();
		controlePS5.setNome("Controle DualSense");
		controlePS5.setDescricao("Controle sem fio original para PS5");
		controlePS5.setPreco(430.00);
		controlePS5.setEstoque(25);
		controlePS5.setCategoria(games);
		produtoRepository.save(controlePS5);

		// Produtos de Livros
		Produto livroSenhorAneis = new Produto();
		livroSenhorAneis.setNome("O Senhor dos Anéis - Volume Único");
		livroSenhorAneis.setDescricao("Edição de colecionador em capa dura com ilustrações");
		livroSenhorAneis.setPreco(120.00);
		livroSenhorAneis.setEstoque(50);
		livroSenhorAneis.setCategoria(livros);
		produtoRepository.save(livroSenhorAneis);

		Produto caderno = new Produto();
		caderno.setNome("Caderno Universitário 10 Matérias");
		caderno.setDescricao("Caderno espiral 200 folhas com divisórias");
		caderno.setPreco(25.50);
		caderno.setEstoque(100);
		caderno.setCategoria(livros);
		produtoRepository.save(caderno);

		// Produtos de Moda
		Produto camiseta = new Produto();
		camiseta.setNome("Camiseta Básica Algodão");
		camiseta.setDescricao("Camiseta preta tamanho G, 100% algodão fio penteado");
		camiseta.setPreco(49.90);
		camiseta.setEstoque(60);
		camiseta.setCategoria(moda);
		produtoRepository.save(camiseta);

		Produto tenis = new Produto();
		tenis.setNome("Tênis Esportivo Running");
		tenis.setDescricao("Tênis para corrida com sistema avançado de amortecimento");
		tenis.setPreco(299.00);
		tenis.setEstoque(18);
		tenis.setCategoria(moda);
		produtoRepository.save(tenis);
	}
}