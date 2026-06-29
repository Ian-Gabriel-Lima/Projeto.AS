 Sistema de Gestão para Lanchonete
 
    Inspirações de padrões de projeto

Criacional: Inicialização Condicional do Cardápio
Onde está: No trecho if (cardapio.isEmpty()) dentro de MenuPrincipal.java.

O que faz: Controla exatamente quando e como os produtos nascem no sistema. Esse bloco garante que o catálogo base (como os lanches e bebidas) seja criado uma única vez assim que o programa abre. Ele funciona como o padrão  centralizado de itens do projeto, evitando que o sistema duplique produtos ou tente vender algo que ainda não existe.

2. Estrutural: Facade
   Onde está: Nas classes MenuPrincipal, MenuCliente e MenuEmpresa.

O que faz: Centraliza toda a complexidade do sistema. A classe Main não sabe como listas ou objetos funcionam por dentro; ela só chama a "fachada" através do método menu.inicio().

3. Comportamental: State
   Onde está: No método atualizarStatus() dentro da classe Pedido.java.

O que faz: O comportamento do objeto muda de acordo com o seu estado. O método altera e reage dinamicamente com base no valor da String status ("Aberto", "Pago", "Em preparo"), ditando o fluxo do pedido.

Autor :
Ian Gabriel Giannatassio Lima

OBS...
Gostaria de ter utilizado interfaces mas tive dificuldade de implementar. porém utilizei o que foi trabalhado em aula: classes, construtores, métodos, Arraylists, switch case, laços de repetição e condicionais.
