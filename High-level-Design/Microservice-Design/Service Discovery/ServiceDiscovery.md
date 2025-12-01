# Service Discovery in Microservices
- mechanism that allows a service to use another one without knowing its exact location.
## What is Service Discovery?
- A microservices-based application typically runs in virtualized or containerized environments. The number of instances of a service and its locations changes dynamically.
- need to know where these instances are and their names to allow requests to arrive at the target microservice
- **The Service Discovery mechanism helps us know where each instance is located. In this way, a Service Discovery component acts as a registry in which the addresses of all instances are tracked**
- instances have dynamically assigned network paths. Consequently, if a client wants to make a request to a service, it must use a Service Discovery mechanism.

## The need of Service Discovery
- A microservice needs to know the location (IP address and port) of every service it communicates with. 
- if not service discovert mechanism then service locations become coupled
- We could wire the locations or inject them via configuration in a traditional application, but it isn’t recommended in a modern cloud-based application of this kind.
- Dynamically determining the location of an application service isn’t a trivial matter. Things become more complicated when we consider an environment where we’re constantly destroying and distributing new instances of services

## How does service Discovery works?
- handles things in 2 parts
    - First, it provides a mechanism for an instance to register and say, “I’m here!” 
    - Second, it provides a way to find the service once it has registered.
![alt text](../../../Resources/servicediscovery.png)
- Steps
    - The location of the Service Provider is sent to the Service Registry (a database containing the locations of all available service instances).
    - The Service Consumer asks the Service Discovery Server for the location of the Service Provider.
    - The location of the Service Provider is searched by the Service Registry in its internal database and returned to the Service Consumer.
    - The Service Consumer can now make direct requests to the Service Provider.

## Implementations
### Client-side service discovery
- the Service Consumer is responsible for determining the network locations of available service instances and load balancing requests between them
- client queries the Service Register. Then the client uses a load-balancing algorithm to choose one of the available service instances and performs a request.
![Client side servide discovery](../../../Resources/clientsideservicediscovery.png)
- It’s an advantage because it saves an extra hop that we would’ve had with a dedicated load balancer. 
- It’s a disadvantage because the Service Consumer must implement the load balancing logic
- Service Consumer and the Service Registry are quite coupled. This means that Client-Side Discovery logic must be implemented for each programming language and framework used by the Service Consumers.

### Server side service discovery
- The alternate approach to Service Discovery is the Server-Side Discovery model, which uses an intermediary that acts as a Load Balancer. 
- client makes a request to a service via a load balancer that acts as an orchestrator. The load balancer queries the Service Registry and routes each request to an available service instance.
![server side service discovery](../../../Resources/serversideservicediscovery.png)
- the Load Balancer, does the job of load balancing. This is the main advantage of this approach. Indeed, creating this level of abstraction makes the Service Consumer lighter, as it doesn’t have to deal with the lookup procedure.
- no need to implement the discovery logic separately for each language and framework that the Service Consumer uses.
- On the other hand, we must set up and manage the Load Balancer, unless it’s already provided in the deployment environment.

## What is Service Registry?
-  It’s a database containing the network locations of service instances. A Service Registry must be highly available and up-to-date. Clients can cache the network paths obtained from the Service Registry; however, this information eventually becomes obsolete, and clients won’t reach the service instances. Consequently, a Service Registry consists of a cluster of servers that use a replication protocol to maintain consistency.

## Service regitration options
- self-registration
    ![self registration](../../../Resources/selfregistring.png)
    - a service instance is responsible for registering and de-registering itself in the Service Registry
    - if necessary, a service instance sends heartbeat requests to keep its registration alive.
    - One advantage is that it’s relatively simple and doesn’t require other system components as intermediaries
    - significant disadvantage is that it couples service instances to the Service Registry, which means we must implement the registration code in each language and framework used.
- Third-party registration
    ![third party registration](../../../Resources/thirdpartyregistring.png)
    - another system component known as the Service Register is responsible for registration.
    - The Service Register keeps track of changes to running instances by polling the deployment environment or subscribing to events.
    - When it detects a newly available service instance, it records it in its database. The Service Registry also de-registers terminated service instances
    - main advantages is that services are decoupled from the Service Registry.
    - One disadvantage of this model is that, unless it’s embedded in the deployment environment, it’s yet another highly available system component that needs to be set up and managed.
    