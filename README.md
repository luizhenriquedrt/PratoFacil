<p align="center">
  <img src="Telas%20PratoFacil//PratoFacil%20Logo.png" alt="Logo Prato Facil" width="300">
</p>

# PratoFacil - Sistema de Gestão para Restaurantes

## Descrição
Esse projeto une o gerenciamento de pedidos, cardápio, estoque, receitas, cargos e funcionários para auxiliar gerentes e colaboradores em suas tarefas cotidianas.

Desenvolvido em Java com interface gráfica em Java Swing, o sistema foi construído no IntelliJ IDEA e estruturado na arquitetura MVC + DAO, utilizando JDBC e regras de negócio no MySQL.

A motivação para desenvolver esse software são os milhares de restaurantes modestos que ainda realizam tarefas rotineiras na base do papel e da caneta, ou que, quando envolvem tecnologia, usam no máximo um Excel básico. Portanto, o projeto foi desenvolvido para suprir essa necessidade com um aplicativo focado no dia a dia desses estabelecimentos.

## Como instalar

### Pré-requisitos
1. **JRE 25 ou superior** (ou JDK 25+ caso queira editar o código-fonte).
2. **MySQL Server 8.0+** (e MySQL Workbench, opcional, para importar o script SQL).

### Passo a passo
1. **Configure o banco de dados:** abra o arquivo `bd_restaurante.sql` no MySQL Workbench (ou terminal MySQL) e execute o script para criar o banco `bd_restaurante`.
2. **Baixe o executável:** acesse a aba **Releases** deste repositório e baixe o arquivo `PratoFacil.jar`.
3. **Configure as credenciais:** na mesma pasta onde salvou o `.jar`, copie o arquivo `config.properties.example` e renomeie a cópia para `config.properties`.
4. **Edite a conexão:** abra o `config.properties` e substitua `sua_senha_aqui` em `db.password` pela senha do seu MySQL (ajuste também `db.url` e `db.user`, se necessário).
5. **Execute o sistema:** dê um duplo clique em `PratoFacil.jar` ou rode no terminal:
   ```bash
   java -jar "PratoFacil.jar"

# Instruções de uso

## Primeiro Acesso

![Tela Primeiro Gerente](Telas%20PratoFacil//Tela%20Primeiro%20Gerente.png)

1. Depois de configurar todo o ambiente, o MySQL e ter rodado o arquivo .jar do projeto, se tudo ocorrer como esperado, aparecerá uma tela para criação do primeiro gerente. Nela você definirá um login e senha, depois poderá logar com essas mesmas credenciais.
2. Logado como gerente, vá para a tela de cargos clicando no botão "CARGOS". Ali, você poderá criar dois tipos de cargo: "Cozinha" ou "Caixa". Por enquanto, o software é bem rigoroso e, caso erre a digitação, dará erro.
3. Defina então um nome para o cargo (Cozinha ou Caixa) e as credenciais que serão usadas para logar em cada cargo (Login e Senha).
4. Criados os cargos, você pode deslogar da conta gerente e tentar inserir as credenciais registradas na tela de login, e, se tudo der certo, o software vai te redirecionar às telas de Caixa ou Cozinha.

![Tela Login](Telas%20PratoFacil//Tela%20Login.PNG)

## Tela Gerente

![Tela Gerente](Telas%20PratoFacil//Tela%20Gerente.PNG)

1 **Botão "FUNCIONÁRIOS":** Ao clicar, você é redirecionado à **Tela Funcionários**, onde você pode registrar os funcionários do estabelecimento, informando cargo, nome, sobrenome, endereço, telefone e salário (ID é gerado automaticamente, deixe em branco quando for inserir). Os funcionários registrados aparecerão em uma tabela abaixo dos campos de texto e abaixo dela haverá quatro botões: Adicionar, Alterar, Remover e Consultar.
1. **Adicionar:** Registra um novo funcionário;
   **Alterar:** Altera os dados de algum funcionário já registrado a partir do seu ID. Para alterar, necessita de todas as informações atuais do funcionário, das quais você pode puxar clicando sobre ele na tabela.
   **Remover:** Remove um funcionário a partir do ID digitado, se houver.
   **Consultar:** Atualiza a tabela de funcionários.

![Tela Funcionários](Telas%20PratoFacil//Tela%20Funcionários.PNG)

2 **Botão "CARGOS":** Ao clicar, você é redirecionado à **Tela Cargos**, onde você pode registrar os cargos do restaurante, informando cargo (nome), login e senha (ID é gerado automaticamente). Os cargos registrados aparecerão em uma tabela abaixo dos campos de texto e abaixo dela haverá quatro botões: **Adicionar, Alterar, Remover e Consultar**. Aqui, esses botões realizam a **mesma coisa** que realizam os botões da "Tela Funcionários".

![Tela Cargos](Telas%20PratoFacil//Tela%20Cargos.PNG)

3 **Botão "ESTOQUE":** Ao clicar, você é redirecionado à **Tela Estoque**, onde você pode registrar itens do estoque, informando o nome do produto, categoria e quantidade. Os produtos registrados aparecerão em uma tabela abaixo dos campos de texto e abaixo dela haverá três botões: **Adicionar, Alterar e Remover**. Trabalham da mesma forma que os botões da "Tela Funcionários", através do ID digitado (Remover e Alterar).

![Tela Estoque](Telas%20PratoFacil//Tela%20Estoque.PNG)

4 **Botão "CARDÁPIO":** Ao clicar, você é redirecionado à **Tela Cardápio**, onde você pode registrar itens do cardápio, informando nome e preço. Ex.: Hambúrguer, 15.99 (Deve-se colocar ponto e não vírgula). Os itens registrados aparecerão na tabela abaixo dos campos de texto e abaixo dela terão os botões **Adicionar, Alterar e Remover**.

![Tela Cardápio](Telas%20PratoFacil//Tela%20Cardapio.PNG)

5 **Botão "RECEITAS":** Ao clicar, você é redirecionado à **Tela Receitas**, onde você pode registrar receitas (ou ingredientes) que serão ligadas a um item registrado no cardápio, informando a quantidade necessária, selecionando o produto do estoque que será usado e o produto do cardápio ao qual o ingrediente será ligado. Ex.: Para ligar 1 carne de hambúrguer e 2 fatias de pão de hambúrguer com o item do cardápio Hambúrguer, deve-se criar 2 itens na tela de Receitas: Carne de Hambúrguer, com quantidade necessária de 1, selecionando-a na caixa de seleção "Produto do Estoque" e selecionando Hambúrguer na caixa "Produto do Cardápio". Mesma coisa para fatias de pão de hambúrguer, selecionando-as em "Produto do Estoque" e colocando quantidade necessária de 2, sem esquecer de selecionar por último o "Produto do Cardápio", que é Hambúrguer. Sendo assim, esses dois ingredientes estarão ligados ao produto Hambúrguer. Abaixo haverá a tabela mostrando os ingredientes registrados (ID da Receita, Quantidade Necessária, ID do Produto e ID do Cardápio ao qual o ingrediente está ligado). Abaixo haverá três botões: **Adicionar, DEL (Cardápio), DEL (ID)**.
1. **DEL (Cardápio):** Deleta a partir do **produto do cardápio** selecionado na caixa de seleção, no canto superior direito.
2. **DEL (ID):** Deleta a partir do ID do Ingrediente digitado no campo de texto presente no canto superior esquerdo da tela.

![Tela Receitas](Telas%20PratoFacil//Tela%20Receitas.PNG)

## Tela Caixa

Essa tela será principalmente usada para registrar os pedidos realizados no balcão do restaurante. Nela estão contidos o campo de seleção de item do pedido **(que deve estar registrado no cardápio previamente pelo administrador)**, ao lado um campo de texto onde pode ser informada a quantidade, e dois outros campos abaixo de número do pedido e número da mesa. Abaixo estão os botões **Registrar, Concluir, Cancelar e Pagamento**. Abaixo destes botões, haverá uma tabela informando: Nome do item anexado ao pedido, quantidade deste item, ID do pedido, ID da mesa, hora em que foi registrado, hora de finalização do preparo, status (Em Preparo/Pronto) e pagamento (Aguardando Pagamento/Pago).
1. **Botão "REGISTRAR":** Registra o pedido. Para registrar um novo pedido, deve-se selecionar em "Item" o item do cardápio, a quantidade e o número da mesa (não é necessário inserir um ID do pedido, ele será gerado automaticamente). Caso precise adicionar mais itens ao pedido, selecione na caixa de seleção "Item", informe a quantidade e insira o ID do pedido gerado no campo de texto "Nº Pedido", fazendo com que o novo item seja anexado a um pedido já criado, sem gerar outro.
2. **Botão "CONCLUIR":** Conclui o pedido. Para concluir, devem-se satisfazer dois requisitos: ele estar pronto (preparado) e pago. Conclui-se através do ID informado em Nº Pedido.
3. **Botão "CANCELAR":** Caso o pedido seja cancelado, esse botão remove tudo relacionado ao pedido, através do ID informado em Nº Pedido.
4. **Botão "PAGAMENTO":** Quando o pagamento for realizado com sucesso por fora do software (em uma maquininha, por exemplo), o caixa pode clicar no botão "Pagamento" e o status do pagamento mudará de "Aguardando Pagamento" para "Pago", e, se estiver pronto (preparado), poderá ser concluído.

![Tela Caixa](Telas%20PratoFacil//Tela%20Caixa.PNG)

## Tela Cozinha

Essa tela tem como objetivo ser utilizada pelo cozinheiro ou quem prepara os pedidos. Feita de forma mais intuitiva e prática, nessa tela há uma tabela contendo nome do item anexado ao pedido, quantidade deste item, ID do pedido e status do pedido, com as mesmas informações da tabela de Caixa. Há abaixo um campo de texto chamado "Número Pedido" e um botão "Pronto".
1. **Botão "PRONTO":** Seu único objetivo é alterar o status do pedido de "Em Preparo" para "Pronto". O cozinheiro ou preparador informa o ID do pedido (ou pode selecioná-lo na tabela, clicando com o mouse) e todos os itens indexados ao pedido (com o mesmo ID pedido) terão o status alterado para "Pronto".

![Tela Cozinha](Telas%20PratoFacil//Tela%20Cozinha.PNG)
