# Server Side Discovery in microservices
- The client (Service-A) makes a request to a server that is it may be a Router, Load Balancer, or Middleman. In this case, it's a Load Balancer.
- The server (Load Balancer) does a query with a Discovery Service
- The Discovery Service responded back with available numbers of instances of Service-B that the Load Balancer can call.
- Then the Load Balancer server picks up one of the Service-B instances and makes a call.
- Here the Service-A(Client) doesn't talk to the Discovery Service directly. It calls another server (Load Balancer) which helps to discover Service-B URL info.

## Advantages
- Load Balancer does the job of load balancing
- developing this level of abstraction makes the Service Consumer more lightweight, as it doesn’t have to deal with the lookup procedure. So there’s no need to implement the discovery logic individually for each language and framework that the Service Consumer uses.
## Disadvantage
- disadvantage is we must set up and operate the Load Balancer unless it’s already given by the deployment environment.
## Example
- NGINX
- AWS ELB
