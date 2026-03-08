# module-tcp-broker

Eenvoudige eigen Broker-implementatie bovenop plain TCP/IP, met:
- interface-beschrijving (custom IDL)
- stub/skeleton voor `Sorter.sort(List<int>)`
- registry met `REGISTER` en `LOOKUP`
- Java server-implementatie + Python client

## Pattern-elementen in dit voorbeeld
- `Sorter` interface: `src/main/java/nl/aim/asd/broker/tcp/sorter/Sorter.java`
- Skeleton: `src/main/java/nl/aim/asd/broker/tcp/sorter/SorterSkeleton.java`
- Registry server: `src/main/java/nl/aim/asd/broker/tcp/registry/RegistryServer.java`
- Registry client/stub (Java): `src/main/java/nl/aim/asd/broker/tcp/registry/RegistryClient.java`
- Sorter provider (server bootstrap + register): `src/main/java/nl/aim/asd/broker/tcp/sorter/SorterProvider.java`
- Python registry stub: `py/registry_stub.py`
- Python sorter stub: `py/sorter_stub.py`
- Python client: `py/sorter_client.py`
- Interfacebeschrijving: `src/main/resources/idl/sorter-interface.idl`

## Protocol
Registry:
- `REGISTER|<serviceName>|<host>|<port>` -> `OK`
- `LOOKUP|<serviceName>` -> `FOUND|<host>|<port>` of `NOT_FOUND`

Sorter service:
- `SORT|<csv-int-list>` -> `RESULT|<csv-int-list>`

## Run
Terminal 1 (Registry):
```bash
cd module-tcp-broker
mvn -q -DskipTests compile
java -cp target/classes nl.aim.asd.broker.tcp.registry.RegistryServer
```

Terminal 2 (Sorter server, registreert zichzelf):
```bash
cd module-tcp-broker
java -cp target/classes nl.aim.asd.broker.tcp.sorter.SorterProvider
```

Terminal 3 (Python client):
```bash
cd module-tcp-broker/py
python3 sorter_client.py
```

## Demo-script (copy/paste)
1) Terminal A - start registry:
```bash
cd module-tcp-broker
mvn -q -DskipTests compile
java -cp target/classes nl.aim.asd.broker.tcp.registry.RegistryServer 6100
```

2) Terminal B - start sorter server + register service:
```bash
cd module-tcp-broker
java -cp target/classes nl.aim.asd.broker.tcp.sorter.SorterProvider 127.0.0.1 6100 127.0.0.1 7100
```

3) Terminal C - run Python client:
```bash
cd module-tcp-broker/py
python3 - << 'PY'
from registry_stub import RegistryStub
from sorter_stub import SorterStub

endpoint = RegistryStub("127.0.0.1", 6100).lookup("sorter")
print("endpoint:", endpoint)
print("sorted:", SorterStub(endpoint[0], endpoint[1]).sort([5, 4, 3, 2, 1]))
PY
```

Verwachte output (Terminal C):
```text
endpoint: ('127.0.0.1', 7100)
sorted: [1, 2, 3, 4, 5]
```

## Sequence Diagram (PlantUML)
- Bestand: `docs/sequence-demo.puml`
- Toont zowel:
  - provider startup + service registratie in registry
  - client lookup + remote `sort` call via stub/skeleton

## Voorstel voor productie-registry
Voor productie zou ik de registry vervangen door **Consul** of **etcd**:
- native service discovery + health checks
- HA/replicatie
- TTL-based registratie en automatische cleanup
- eenvoudige clientintegratie vanuit Java/Python

Als lichtgewicht alternatief: **Redis** met key TTL + pub/sub voor updates.
