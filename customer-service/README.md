# customer-service

Gestion des clients, par API REST et par outils MCP pour l'agent IA.

| | |
|---|---|
| Port | 8056 |
| Base | H2 en mémoire, `jdbc:h2:mem:customer-db` |
| Dépend de | `registry-service` |
| Utilisé par | `ebank-service` (OpenFeign), `ebank-boot` (MCP), le gateway |

## Modèle

`Customer` : `id` (Long, généré), `name`, `email`.

Trois clients sont créés à chaque démarrage : Ali, Mohammad et Sara.

## API REST

| Méthode | Chemin | Rôle |
|---|---|---|
| GET | `/customers` | Lister les clients |
| GET | `/customers/{id}` | Lire un client |
| POST | `/customers` | Créer un client |

```bash
curl -X POST http://localhost:8056/customers \
  -H "Content-Type: application/json" \
  -d '{"name":"Nadia","email":"nadia@example.com"}'
```

## Outils MCP

Serveur MCP en mode `STREAMABLE`. Les outils sont déclarés par `@McpTool` dans `CustomerServiceImpl`.

| Outil | Rôle | Écriture |
|---|---|---|
| `getAllCustomers` | Lister les clients | non |
| `getCustomerById` | Lire un client | non |
| `saveCustomer` | Enregistrer un client (`name`, `email`) | **oui** |

## Organisation

```
controllers/     API REST
services/        contrat ; impls/ : logique métier et outils MCP
repositories/    accès Spring Data
entities/        entité JPA
```

## Lancer et tester (depuis la racine)

```powershell
.\mvnw.cmd -f customer-service/pom.xml spring-boot:run
.\mvnw.cmd -f customer-service/pom.xml test
```

