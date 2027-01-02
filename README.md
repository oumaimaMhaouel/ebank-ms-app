# E-Bank : application bancaire distribuée et agentique

Application en micro-services Spring Boot qui gère des clients et des comptes bancaires. Un agent IA
utilise ces services comme outils via MCP (Model Context Protocol). On y accède par une interface
Angular, Telegram ou Discord.

## Architecture

```mermaid
flowchart LR
    UI[banking-frontend<br/>4200] --> GW[gateway-service<br/>8060]
    TG[Telegram] --> BOT
    DC[Discord] --> BOT
    GW --> CUS[customer-service<br/>8056]
    GW --> BANK[ebank-service<br/>8057]
    GW --> BOT[ebank-boot<br/>8058]
    BANK -- OpenFeign --> CUS
    BOT -- MCP --> CUS
    BOT -- MCP --> BANK
    BOT --> LLM[OpenAI gpt-4o]
    CUS -.-> REG[registry-service<br/>Eureka 8761]
    BANK -.-> REG
    BOT -.-> REG
    GW -.-> REG
```

| Module | Port | Rôle | Documentation |
|---|---|---|---|
| `registry-service` | 8761 | Annuaire Eureka | [README](registry-service/README.md) |
| `config-service` | non défini | Configuration centralisée (squelette, non utilisé) | [README](config-service/README.md) |
| `gateway-service` | 8060 | Point d'entrée HTTP, routage dynamique, CORS | [README](gateway-service/README.md) |
| `customer-service` | 8056 | Clients : API REST et outils MCP | [README](customer-service/README.md) |
| `ebank-service` | 8057 | Comptes : API REST et outils MCP | [README](ebank-service/README.md) |
| `ebank-boot` | 8058 | Agent IA, bots Telegram et Discord | [README](ebank-boot/README.md) |
| `banking-frontend` | 4200 | Interface Angular | [README](banking-frontend/README.md) |

Voir aussi la [revue de code](CODE_REVIEW.md) et les [améliorations à faire](IMPROVEMENTS.md).

## Technologies

Java 25, Spring Boot 4.2.1, Spring Cloud 2026.0.1, Spring AI 2.1.x, H2 en mémoire, Angular 21, Bootstrap 5.

## Prérequis

- JDK 25 ou plus récent
- Node.js et npm (le projet déclare npm 11.6.2)
- Une clé API OpenAI, un token de bot Telegram et un token de bot Discord, pour `ebank-boot` uniquement

## Démarrage

Depuis la racine, un terminal par service, **dans cet ordre** :

```powershell
.\mvnw.cmd -f registry-service/pom.xml spring-boot:run
.\mvnw.cmd -f customer-service/pom.xml spring-boot:run
.\mvnw.cmd -f ebank-service/pom.xml spring-boot:run

# ebank-boot : définir les secrets dans le même terminal
$env:SPRING_AI_OPENAI_API_KEY = "..."
$env:DISCORD_TOKEN = "..."
$env:TELEGRAM_TOKEN = "..."
.\mvnw.cmd -f ebank-boot/pom.xml spring-boot:run

.\mvnw.cmd -f gateway-service/pom.xml spring-boot:run

cd banking-frontend
npm ci
npm start
```

`ebank-boot` se connecte aux serveurs MCP de `customer-service` et `ebank-service` : ces deux services
doivent donc être démarrés avant lui.

> Les variables d'environnement sont prioritaires sur `application.yml`. Ne mettez jamais de vraie clé
> dans un fichier suivi par Git.

## Vérifier que tout fonctionne

| Quoi | URL |
|---|---|
| Services enregistrés | http://localhost:8761 |
| Clients via le gateway | http://localhost:8060/CUSTOMER-SERVICE/customers |
| Comptes via le gateway | http://localhost:8060/EBANK-SERVICE/bankAccounts |
| Interface | http://localhost:4200 |

## Tests

```powershell
.\mvnw.cmd -f <module>/pom.xml test
```

Pour compiler tous les modules backend en une fois : `.\mvnw.cmd compile`.

## Données

Les bases H2 sont en mémoire : tout est perdu à l'arrêt, puis recréé avec des données de démonstration.
