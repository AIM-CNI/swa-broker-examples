Broker Architecture Examples
============================
This repository contains three modules implementing the Broker Architecture pattern:
* module-corba (using JacORB 3.9)
* module-rmi
* module-xmlrpc (using Apache XML-RPC)

Prerequisites
-------------
* Maven 3.6 or higher
* JDK8 (OpenJDK) and JDK13
* A [toolchains.xml](https://dzone.com/articles/guide-for-supporting-multiple-versions-of-java-8-1) file in ~/.m2 referrring to both JDKs with versions "8" and "13"
* JacORB [version 3.9](https://www.jacorb.org/download.html). Download and extract to a location (in this README we refer to this location as JACORB_DOWNLOAD_LOCATION)

How to run
----------
RMI & XMLRPC: 
* Using IntelliJ: Run SorterProvider first, then SorterClient

CORBA:
* Go to module-corba/target/classes
* Run the server: JACORB_DOWNLOAD_LOCATION/bin/jaco nl.aim.asd.broker.corba.SorterProvider ref.txt
* Run the client: JACORB_DOWNLOAD_LOCATION/bin/jaco nl.aim.asd.broker.corba.SorterClient ref.txt
