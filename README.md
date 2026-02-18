# EDDS_DR4_TP1 — Kata Gilded Rose (Desafio de Refatoração)

Screenshot dos testes executados e da IDE:

<img src="./screenshot-testes-ide.jpg" alt="Screenshot dos testes e IDE" width="600" />

<strong>A estrutura atual facilita a adição de novos tipos de item? Justifique com base no Princípio Aberto-Fechado.</strong>

- Sim, porque implementando o strategy design pattern fez possível a criação de novos updaters sem a modificação do código existente. Um exemplo disso foi a adição da nova classe Conjured, que aplicou uma nova regra de negócio ao extender ItemUpdater.

<strong>A implementação dos ItemUpdater respeita o Princípio da Responsabilidade Única? Explique.</strong>

- Sim, pois desse modo, cada updater consegue implementar a própria regra de negócio seguindo o contrato criado por ItemUpdater de um modo modular, eficiente e legível.

<strong>Alguma violação do Princípio de Substituição de Liskov pode ser identificada em sua hierarquia? Se sim, corrija-a.</strong>

- Não há violação do Princípio de Substituição de Liskov, pois a interface ItemUpdater garante que objetos a implementado possam ser depois alterados.
