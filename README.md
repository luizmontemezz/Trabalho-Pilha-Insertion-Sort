# Trabalho-Pilha-Insertion-Sort

# Gerenciador de Fila de Reprodução (Pilha + Insertion Sort)

Aplicação desenvolvida em **Java** como parte do **Trabalho T1 – Estruturas de Dados e Algoritmos de Ordenação**. O sistema simula um gerenciador de fila de reprodução musical (*player*), permitindo adicionar músicas no topo da fila, reproduzir a próxima faixa, remover itens específicos e ordenar a lista por diferentes critérios.

---

## Funcionalidades

* **Adicionar música (`push`):** Insere uma nova música no topo da pilha com ID automático, nome, artista, data de lançamento (`dd/mm/aaaa`) e prioridade (`Alta`, `Média` ou `Baixa`).
* **Tocar próxima música (`pop`):** Remove e exibe a música que está no topo da fila (última adicionada).
* **Remover música por ID:** Permite excluir uma faixa específica sem perder a ordem original das demais músicas.
* **Listar fila (`topo -> base`):** Exibe todas as músicas atualmente na pilha, indicando qual será a próxima a tocar.
* **Exibir fila ordenada (visualização):** Ordena uma cópia da pilha usando **Insertion Sort** sem alterar a estrutura original.
* **Reorganizar a fila:** Aplica o **Insertion Sort** e reconstrói a pilha com a nova ordem de reprodução definida pelo usuário.
* **Carregar exemplos:** Popula a pilha com 5 músicas pré-cadastradas para facilitar testes rápidos.

---

## Estrutura do Projeto

```text
├── Main.java           # Interface de menu no console, leitura e validação de entradas
├── Musica.java         # Modelo de dados (atributos, enum Prioridade e Comparators)
├── PilhaMusicas.java   # Implementação manual de Pilha encadeada (LIFO)
└── InsertionSort.java  # Implementação do algoritmo de ordenação Insertion Sort
