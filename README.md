# Jantar dos Filósofos

Implementação do clássico problema de sincronização **Jantar dos Filósofos** (Dining Philosophers Problem), proposto por Dijkstra em 1965.

## Problema

Cinco filósofos sentam em uma mesa redonda. Entre cada par de filósofos há um garfo — cinco no total. Para comer, um filósofo precisa dos dois garfos ao seu lado (esquerdo e direito). Quando não está comendo, ele pensa.

O desafio é coordenar o acesso aos garfos sem causar **deadlock** (todos esperam ao mesmo tempo) ou **starvation** (algum filósofo nunca consegue comer).

## Solução

A implementação usa um **garçom** (semáforo com permissões = N-1) que limita quantos filósofos podem tentar pegar garfos ao mesmo tempo. Com no máximo 4 filósofos tentando simultaneamente, pelo menos um sempre consegue os dois garfos, evitando deadlock.


## Leitura da saída

Cada filósofo é identificado pelo prefixo `[F#]` e exibido em uma cor diferente no terminal:

| Filósofo | Cor     |
|----------|---------|
| F1       | Azul    |
| F2       | Verde   |
| F3       | Amarelo |
| F4       | Magenta |
| F5       | Ciano   |

### Ícones e ações

| Ícone  | Ação                                                                 |
|--------|----------------------------------------------------------------------|
| `(~)`  | **Pensando** — o filósofo está em seu ciclo de pensamento            |
| `(?)`  | **Pedido ao garçom** — solicitando permissão para pegar os garfos    |
| `(+)`  | **Pegando garfo** — adquirindo o garfo esquerdo ou direito           |
| `(>>)` | **Garfos em mãos** — pegou os dois garfos, pronto para comer        |
| `(*)`  | **Comendo** — o filósofo está se alimentando                         |
| `(<)`  | **Devolvendo garfo** — liberando o garfo esquerdo ou direito         |
| `(-)`  | **Garçom liberado** — permissão devolvida, ciclo encerrado           |
| `(!)`  | **Interrompido** — a thread foi interrompida externamente            |

### Exemplo de saída

```
[F2] (~) PENSANDO...              [8s]
[F4] (~) PENSANDO...              [6s]
[F4] (?) Fazendo pedido ao garcom...
[F4] (+) Pedido aceito! Pegando garfo esquerdo...
[F2] (?) Fazendo pedido ao garcom...
[F4] (+) Pegando garfo direito...
[F4] (>>) Pegou os dois garfos!
[F4] (*) COMENDO...               [5s]
[F2] (+) Pedido aceito! Pegando garfo esquerdo...
[F2] (+) Pegando garfo direito...
[F2] (>>) Pegou os dois garfos!
[F2] (*) COMENDO...               [9s]
[F4] (<) Devolveu garfo direito.
[F4] (<) Devolveu garfo esquerdo.
[F4] (-) Liberou o garcom.
----------------------------------------------------
```

> O prefixo `[F#]` em cada linha é essencial: como os filósofos rodam em threads paralelas, a saída é intercalada — sem ele, seria impossível distinguir qual filósofo realizou cada ação.

## Estrutura do projeto

```
src/
├── App.java        # Ponto de entrada
├── Mesa.java       # Inicializa filósofos, garfos e o semáforo do garçom
└── Filosofo.java   # Thread de cada filósofo com o ciclo pensar/comer
```
