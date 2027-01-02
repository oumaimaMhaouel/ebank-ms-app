# registry-service

Annuaire de services Eureka. Chaque micro-service s'y enregistre, ce qui permet au gateway et à OpenFeign
de le trouver par son nom plutôt que par son adresse.

| | |
|---|---|
| Port | 8761 |
| Dépend de | rien : à démarrer en premier |
| Tableau de bord | http://localhost:8761 |

## Configuration

`src/main/resources/application.yml`

| Propriété | Valeur | Raison |
|---|---|---|
| `eureka.client.register-with-eureka` | `false` | le serveur ne s'enregistre pas auprès de lui-même |
| `eureka.client.fetch-registry` | `false` | instance unique, aucun pair à interroger |

## Lancer et tester (depuis la racine)

```powershell
.\mvnw.cmd -f registry-service/pom.xml spring-boot:run
.\mvnw.cmd -f registry-service/pom.xml test
```

## Services attendus dans l'annuaire

`CUSTOMER-SERVICE`, `EBANK-SERVICE`, `EBANK-BOOT`, `GATEWAY-SERVICE`.

