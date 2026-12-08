# Graphes & algorithme de Dijkstra (Java)

> Projet universitaire : **SAÉ S2.02, Développement orienté objet**, BUT Informatique, IUT Paris Rives de Seine (Université Paris Cité), groupe 102

Quatre façons de représenter un graphe orienté pondéré, toutes avec la même interface `IGraphe`, et une implémentation de **l'algorithme de Dijkstra** (plus court chemin). Le projet compare leurs performances sur des graphes allant de 100 à 1 000 000 de sommets.

![Java](https://img.shields.io/badge/Java-8+-ED8B00?logo=openjdk&logoColor=white)
![JUnit](https://img.shields.io/badge/Tests-JUnit%205-25A162?logo=junit5)

## Représentations

| Classe | Structure | Idéale pour |
|---|---|---|
| `GrapheLArcs` | Liste de tous les arcs | La simplicité (lente sur les gros graphes) |
| `GrapheLAdj` | Listes d'adjacence | Les graphes creux et très grands |
| `GrapheMAdj` | Matrice d'adjacence | Les graphes denses |
| `GrapheHHAdj` | Table de hachage de tables de hachage | La polyvalence |

Les 4 implémentations fonctionnent avec Dijkstra et passent les tests fournis.

## Performances (temps de Dijkstra)

| Graphe | Sommets | LArcs | LAdj | MAdj | HHAdj |
|---|---|---|---|---|---|
| Dorogovtsev-Mendes | 10 000 | 5 s | 70 ms | > 15 min | **60 ms** |
| Dorogovtsev-Mendes | 1 000 000 | — | **5,3 s** | — | 6,3 s |
| Barabási-Albert | 1 000 002 | — | 15,1 s | — | **15,0 s** |
| Complet | 1 001 | — | 1,15 s | 244 ms | **192 ms** |
| Complet | 5 001 | — | mémoire saturée | **2,7 s** | mémoire saturée |

**Ce qu'il faut retenir :**
- Les listes d'adjacence et les tables de hachage passent à l'échelle du million de sommets.
- La matrice est la seule à tenir sur un graphe complet de 5 000 sommets.
- La liste d'arcs s'effondre dès quelques milliers de sommets.

Les mesures complètes sont dans [`docs/performances.pdf`](docs/performances.pdf) et le diagramme de classes dans [`docs/diagramme-uml.pdf`](docs/diagramme-uml.pdf).

## Structure

```
src/main/java/graphe/
├── core/      # IGraphe, IGrapheConst, Arc
├── implems/   # GrapheLArcs, GrapheLAdj, GrapheMAdj, GrapheHHAdj
├── algos/     # Dijkstra, DijkstraTools
└── ihm/       # Import des fichiers de graphes, mesures de performance (Main)
src/test/java/graphe/
├── core/      # IGrapheTest
└── algos/     # DijkstraTest
```

## Lancer le projet

Le projet est configuré pour **Eclipse** (`.project` / `.classpath`, JUnit 5) : *File → Import → Existing Projects into Workspace*.

- **Tests** : lancer `IGrapheTest` et `DijkstraTest`.
- **Benchmark** : lancer `graphe.ihm.Main`.

> Les jeux de graphes de test, fournis par l'IUT et volumineux, ne sont pas dans le dépôt. Pour lancer le benchmark, placez-les dans `graphes/<type>/` et les réponses attendues dans `reponses/<type>/` (le type est défini par `SOUS_REP` dans `Main.java`).

## Équipe

- Bilal BAKRIM
- Sowen CARDON
- Daria CHEMLOUL
- Marion PARMENTIER

Dépôt d'origine : [DrDriia/sae2.02-dev-obj-java-graphes](https://github.com/DrDriia/sae2.02-dev-obj-java-graphes)
