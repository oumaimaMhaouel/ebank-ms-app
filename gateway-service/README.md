# gateway-service

Point d'entrée HTTP unique, basé sur Spring Cloud Gateway (WebFlux).

| | |
|---|---|
| Port | 8060 |
| Dépend de | `registry-service` |

## Routage

Les routes sont créées automatiquement à partir d'Eureka (`DiscoveryClientRouteDefinitionLocator`).
Le premier segment du chemin est le nom du service **en majuscules** ; il est retiré avant la transmission.

| Requête au gateway | Transmise à |
|---|---|
| `/CUSTOMER-SERVICE/customers` | `customer-service` : `/customers` |
| `/EBANK-SERVICE/bankAccounts` | `ebank-service` : `/bankAccounts` |
| `/EBANK-BOOT/chatStream?answer=...` | `ebank-boot` : `/chatStream?answer=...` |

Conséquence : tout service enregistré dans Eureka est exposé, avec tous ses chemins.
Des routes statiques, plus restrictives, sont présentes en commentaire dans `application.yml`.

## CORS

Seule l'origine `http://localhost:4200` est autorisée, avec toutes les méthodes et tous les en-têtes.
Si l'URL du frontend change, modifiez `allowedOrigins` dans `application.yml`.

## Lancer et tester (depuis la racine)

```powershell
.\mvnw.cmd -f gateway-service/pom.xml spring-boot:run
.\mvnw.cmd -f gateway-service/pom.xml test
```

## Problème connu

Le test `contextLoads` échoue avec `MvcFoundOnClasspathException` : le `pom.xml` contient
`spring-boot-starter-webmvc-test`, incompatible avec un gateway WebFlux.
Voir le point 2 de la [revue de code](../CODE_REVIEW.md).

Il n'y a ni authentification ni limitation de débit.
