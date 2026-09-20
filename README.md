Broker Architecture Examples
============================
This repository contains several modules implementing the Broker Architecture pattern:
* module-corba (using JacORB 3.9)
* module-rmi
* module-xmlrpc (using Apache XML-RPC)
* module-grpc (using gRPC)
* module-tcp-broker (using TCP sockets)

Prerequisites
-------------
* Maven 3.6 or higher
* JDK8 (OpenJDK) and JDK13
* A [toolchains.xml](https://dzone.com/articles/guide-for-supporting-multiple-versions-of-java-8-1) file in ~/.m2 referrring to both JDKs with versions "8" and "13"
* JacORB [version 3.9](https://www.jacorb.org/download.html). Download and extract to a location (in this README we refer to this location as JACORB_DOWNLOAD_LOCATION)

How to run
----------
TCP Broker:
* Using IntelliJ: Run RegistryServer first, then SorterProvider, then SorterClient.
* There is a Python client available in the py folder.
* Use the sequence diagram in the docs folder to understand the interactions between the components.

GRPC:
* Using IntelliJ: Run SorterProvider first, then SorterClient. In case of compile errors, run `mvn clean install` in the module-grpc-java folder first to generate the grpc stubs/skeletons.

RMI & XMLRPC: 
* Using IntelliJ: Run SorterProvider first, then SorterClient
* For XMLRPC there is also a Python client available in module-xmlrpc-python-client.

CORBA:
* Go to module-corba/target/classes
* Run the server: JACORB_DOWNLOAD_LOCATION/bin/jaco nl.aim.asd.broker.corba.SorterProvider ref.txt
* Run the client: JACORB_DOWNLOAD_LOCATION/bin/jaco nl.aim.asd.broker.corba.SorterClient ref.txt
