# banking-frontend

Interface web de l'application E-Bank : consultation des comptes et discussion avec l'agent IA.

| | |
|---|---|
| Framework | Angular 21, composants standalone |
| Interface | Bootstrap 5, bootstrap-icons |
| Rendu Markdown | ngx-markdown |
| Tests | Vitest avec jsdom |
| URL | http://localhost:4200 |

## Démarrage

Le gateway (8060) et les services backend doivent être démarrés : voir le [README principal](../README.md).

```bash
npm ci
npm start
```

| Commande | Rôle |
|---|---|
| `npm start` | Serveur de développement avec rechargement |
| `npm run build` | Build de production dans `dist/` |
| `npm test` | Tests unitaires |

## Pages

| Route | Composant | Rôle |
|---|---|---|
| `/admin/list-accounts` | `ListAccount` | Tableau des comptes |
| `/admin/chat-boot` | `ChatBot` | Question à l'agent, réponse affichée progressivement |
| toute autre route | | Redirection vers `/admin/list-accounts` |

Le lien « Login » du menu n'a pas encore de page : il ramène à la liste des comptes.

## Organisation

```
src/
├── app/
│   ├── admin-template/   mise en page : menu et contenu
│   ├── header/navbar/    barre de navigation
│   ├── list-account/     liste des comptes
│   ├── chat-bot/         discussion avec l'agent
│   ├── models/           interfaces TypeScript
│   ├── environments/     URL du gateway et des services
│   ├── app.routes.ts     routes
│   └── app.config.ts     fournisseurs globaux
├── interceptors/         indicateur de chargement
└── services/             appels HTTP et état de chargement
```

## Communication avec le backend

Tous les appels passent par le gateway, défini dans `src/app/environments/environment.ts`.

| Service Angular | Appel |
|---|---|
| `AccountsService.accounts$` | `GET /EBANK-SERVICE/bankAccounts` |
| `AccountsService.getAccount(id)` | `GET /EBANK-SERVICE/bankAccounts/{id}` (non utilisé, URL à corriger) |
| `ChatbotService.getAnswer(query)` | `GET /EBANK-BOOT/chatStream?answer=...` |

La réponse de l'agent est lue au fil de l'eau grâce aux événements `DownloadProgress` de `HttpClient`.
`LoadingService` expose un signal, mis à jour par un intercepteur, qui pilote l'indicateur de chargement.

## Changer l'URL du backend

Modifiez `gatewayUrl` dans `environment.ts`. `environment.development.ts` n'est actuellement pas utilisé :
`angular.json` ne contient pas de `fileReplacements`. Si l'adresse du frontend change, il faut aussi adapter
`allowedOrigins` dans `gateway-service`.


