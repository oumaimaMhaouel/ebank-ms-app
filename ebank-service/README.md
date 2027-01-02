# ebank-service

Gestion des comptes bancaires, par API REST et par outils MCP pour l'agent IA.

| | |
|---|---|
| Port | 8057 |
| Base | H2 en mémoire, `jdbc:h2:mem:ebank-db` |
| Dépend de | `registry-service`, `customer-service` |
| Utilisé par | `ebank-boot` (MCP), le gateway |

## Modèle

`BankAccount`

| Champ | Type | Remarque |
|---|---|---|
| `id` | String | généré |
| `createdAt` | Date | défini par le serveur à la création |
| `balance` | Double | |
| `currency` | String | |
| `type` | `CURRENT_TYPE` ou `SAVINGS_TYPE` | |
| `customerId` | long | référence vers `customer-service` |
| `customer` | Customer | non stocké, chargé par OpenFeign |

Au démarrage, 15 comptes de démonstration sont créés pour les clients 1 à 3.

## API REST

| Méthode | Chemin | Rôle |
|---|---|---|
| GET | `/bankAccounts` | Lister les comptes (sans le détail du client) |
| GET | `/bankAccounts/{id}` | Lire un compte, avec son client |
| POST | `/bankAccounts` | Créer un compte |
| PUT | `/bankAccounts/{id}` | Modifier `balance`, `currency` ou `type` ; les champs absents sont conservés |
| DELETE | `/bankAccounts/{id}` | Supprimer un compte |

```bash
curl -X POST http://localhost:8057/bankAccounts \
  -H "Content-Type: application/json" \
  -d '{"balance":1500,"currency":"MAD","type":"CURRENT_TYPE","customerId":1}'
```

## Outils MCP

| Outil | Rôle | Écriture |
|---|---|---|
| `addAccount` | Créer un compte | **oui** |
| `getAllAccounts` | Lister les comptes | non |
| `getAccountById` | Lire un compte | non |

## Appel à customer-service

`CustomerRestClient` (OpenFeign) est protégé par un circuit breaker Resilience4j nommé `customer`.
En cas d'échec, la méthode de repli renvoie un client « no name / no email ».

Ce repli convient à la lecture, mais pas à la création : voir le point 3 de la
[revue de code](../CODE_REVIEW.md).

## Organisation

```
controllers/     API REST
services/        contrat ; impls/ : logique métier et outils MCP
feign/           client HTTP vers customer-service
mappers/         conversion entité vers DTO (MapStruct)
dtos/            objets d'entrée et de sortie
entities/ enums/ repositories/ model/
```

## Lancer et tester (depuis la racine)

```powershell
.\mvnw.cmd -f ebank-service/pom.xml spring-boot:run
.\mvnw.cmd -f ebank-service/pom.xml test
```
