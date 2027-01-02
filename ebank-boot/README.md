# ebank-boot

Agent conversationnel bancaire, construit avec Spring AI. Il répond en langage naturel en appelant les
outils MCP de `customer-service` et `ebank-service`.

| | |
|---|---|
| Port | 8058 |
| Modèle | OpenAI `gpt-4o` |
| Mémoire des conversations | H2 en mémoire, `jdbc:h2:mem:chat-db` |
| Dépend de | `customer-service` (8056) et `ebank-service` (8057), démarrés **avant** lui |

## Fonctionnement

```mermaid
sequenceDiagram
    participant U as Utilisateur
    participant A as EbankAiAgent
    participant L as OpenAI
    participant M as Serveurs MCP
    U->>A: question et sessionId
    A->>L: consigne, historique, outils
    L-->>A: demande d'appel d'outil
    A->>M: getAllAccounts, getCustomerById...
    M-->>A: résultat
    A->>L: résultat de l'outil
    L-->>A: réponse
    A-->>U: texte
```

## Configuration des secrets

| Variable d'environnement | Propriété remplacée |
|---|---|
| `SPRING_AI_OPENAI_API_KEY` | `spring.ai.openai.api-key` |
| `DISCORD_TOKEN` | `discord.token` |
| `TELEGRAM_TOKEN` | `telegram.token` |

Ces variables sont prioritaires sur `application.yml`, dont les valeurs suivies par Git doivent rester
factices (`xxxx`).

## API REST

| Méthode | Chemin | Réponse |
|---|---|---|
| GET | `/chat` | texte complet |
| GET | `/chatStream` | texte envoyé au fur et à mesure |

| Paramètre | Obligatoire | Rôle |
|---|---|---|
| `answer` | oui | la **question** de l'utilisateur, malgré son nom |
| `sessionId` | non | identifiant de conversation |

Sans `sessionId`, un identifiant aléatoire est créé mais pas renvoyé : l'agent ne se souvient alors pas
des messages précédents. Pour garder le contexte, envoyez toujours le même identifiant.

```bash
curl -G http://localhost:8058/chat \
  --data-urlencode "answer=Liste les comptes du client 1" \
  --data-urlencode "sessionId=demo-1"
```

## Canaux

- **Telegram** (`TelegramBot`) : texte et photos. L'identifiant du chat sert de `sessionId`.
  Le nom du bot, `Workdeepbot`, est écrit dans le code.
- **Discord** (`DiscordBoot`) : réponse aux messages reçus.

## Lancer et tester (depuis la racine)

```powershell
.\mvnw.cmd -f ebank-boot/pom.xml spring-boot:run
.\mvnw.cmd -f ebank-boot/pom.xml test
```

Le test charge toute l'application : il a donc besoin des serveurs MCP et peut contacter Telegram et Discord.

## Limites

- L'agent peut créer des clients et des comptes sans demander de confirmation.
- Il n'y a ni authentification, ni liste d'utilisateurs autorisés, ni limite d'usage.
- Les adresses des serveurs MCP sont fixes et ne passent pas par Eureka.
