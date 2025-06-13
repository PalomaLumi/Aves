# Aves
projeto POO
Sistema de Registro de Censo de Aves Marinhas em Plataforma Embarcada
Autora: PaloMa Lumi Costa 
Disciplina: POO
Professora: Karen
Descrição do Projeto
Este projeto é um protótipo de um sistema de software desenvolvido em Java para o registro de censos de aves marinhas realizados em plataformas embarcadas (navios). O sistema permite que observadores cadastrados façam login, registrem novos censos com dados ambientais detalhados e realizem diferentes tipos de leituras de contagem de espécies.

A aplicação foi desenvolvida como um protótipo para a disciplina de Programação Orientada à Objeto e utiliza uma interface de console para interação com o usuário.

Funcionalidades Principais
Autenticação de Usuários: Sistema de login e cadastro para observadores.
Gerenciamento de Censo:
Criação de novos registros de censo com dados como data, hora, localização (latitude/longitude), condições de navegação e ambientais.
Visualização de detalhes de um censo específico.
Listagem de todos os censos registrados.
Cancelamento de um censo./*/// AINDA NAO CONCORDO COM A FORMA QUE ESTÁ 
Registro de Leituras: Dentro de um censo, é possível registrar três tipos de contagem de aves:
Contagem de Seguidoras: Aves que seguem o navio.
Contagem Contínua: Aves avistadas durante o deslocamento.
Contagem Instantânea: Múltiplas contagens de aves em um ponto específico.
Gerenciamento de Espécies:
Listagem de espécies pré-cadastradas no sistema.
Funcionalidades (preparadas no código) para adicionar, editar e excluir espécies (requer implementação de um menu de administrador).
Estrutura do Projeto
O projeto está organizado em pacotes, seguindo uma estrutura inspirada no padrão MVC (Model-View-Controller):

view: Contém a classe Principal, responsável por toda a interação com o usuário via console.
model: Contém as classes que representam as entidades do sistema e a lógica de negócio.
Classes de Modelo: Usuario, Observador, Censo, Leitura, Especies, Projeto.
Classes DAO (Data Access Object): UsuarioDAO, ObservadorDAO, CensoDAO, LeituraDAO, EspeciesDAO. Essas classes são responsáveis por abstrair o acesso aos dados.
Padrões de Projeto Utilizados
DAO (Data Access Object): Utilizado para separar a lógica de acesso a dados da lógica de negócio. Cada entidade do modelo (Usuario, Censo, etc.) possui um DAO correspondente que gerencia suas operações de persistência (CRUD). Uma interface genérica OperacoesDAO foi criada para padronizar essas operações.
Singleton: Todos os DAOs são implementados com o padrão Singleton. Isso garante que exista apenas uma única instância de cada DAO em toda a aplicação, centralizando o controle sobre as listas de dados em memória.
Como Executar o Projeto
Este projeto foi desenvolvido em Java puro e não requer bibliotecas externas. Para compilá-lo e executá-lo, siga os passos:

Pré-requisitos:

Ter o JDK (Java Development Kit) instalado e configurado no sistema.
Compilação:
Navegue até o diretório raiz do projeto (que contém as pastas view e model) e execute o comando de compilação:

Bash

javac view/*.java model/*.java
Execução:
Após a compilação, execute a classe principal do programa:

Bash

java view.Principal
O menu interativo do sistema será exibido no console.
