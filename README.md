# event ticketing system

a microservices-based event ticketing platform where users can register, browse events, and book tickets. the goal is to build something that handles the full ticketing flow, from user auth all the way to booking and seat management, while keeping each concern in its own service.

---

## tech stack

- user service: spring boot (java) + postgresql
- ticket service: go + postgresql + redis
- booking service: spring boot (java) + postgresql
- activity service (coming up): go + mongodb


**infrastructure:** docker + docker compose, rabbitmq (async messaging) (not yet here), redis (seat locking)

**this project is NOT vibe-coded. just wanted to note it down.** 

---

## progress

**what's cooking:** going through backlog and fixing what is broken/needs to change after auth and api gateway added.

### v0.9
- added auth to ticket service. flow is: event searching (event requeests related with reads/get requests) can be simply done with user jt token. event posting/patching is only available to admin. ticket requests only accepts booking-service-created tokens with the role service.  
- added trafeik aka the api gateway. right now, everything goes thru the 80 port (requests look like POST http://localhost/api/auth/login). rate limit is also implemented. 
- added k6 test script for load testing. this is just a starter on the test side of things, i'll try to add some new scripts for race conditions and do a stress test as well.
- added db migrations tools (flyway for spring services and goose for go service). wrote v1 scripts.
- added updated ats and created ats where they lack. set them automatic so there isn't boilerplate code everywhere to update them.

### v0.8
- added auth to booking service. going jwt based, we now don't put userId in the request body and instead retrieve it from the auth token! amazing stuff. rn don't have the logic which adds auth token in as a header and calls that service but if i deem it necessary that's going to be added. that's all.

### v0.7
- added auth to user service. 

### v0.6
- added a new state to booking which is: 'abandoned'. abandoned bookings are the ones that user didn't complete the payment for and didn't make an attempt on it for the last 5 minutes. 
- added new fields for booking entity for this change, with changes to service and controller side.
- also added a call to ticket service which sets the tickets assigned to booking from 'reserved' to 'available' again if the booking is now abandoned.
- tested both services to make sure they are working in rhythm together.


### v0.5
- changed the implementation of locking and releasing tickets, with special changes on dto and method names ('seat' -> 'ticket')
- added a new endpoint for ticket service which checks if tickets are reserved for user.
- added a logic which sets ticket statuses as sold while making a booking
- added a confirmation logic for bookings, so that after payment the booking can be fully complete.
- fixed booking flow, now it reaches ticket service and gets booking item information there

### v0.4
- added restclient and its plumbing so that services can talk to each other (in booking service)
- removed event_seat dto from ticket as it feels like "over-engineering"
- removed reserving tickets for users in ticket service as it is now fully booking service's job.

### v0.3 
- booking service up and running with **lots** of bugs to fix, later
- ticket service is now fully on docker

### v0.2 
- ticket service: both event and ticket crud completed
- booking service: in progress

### v0.1 
- user service: basic crud done
- ticket inventory: events crud in progress
- services are running independently via docker compose
- each service has its own database
