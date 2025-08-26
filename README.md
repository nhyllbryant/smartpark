# SmartPark

A simple parking management REST API using Spring Boot 2.7.x, Java 8, H2, and JWT.

## Build & Run

By default the app runs on `http://localhost:8080` and exposes H2 console at `/h2-console`.

### Static Credentials
Configured in `application.yml`

- username: `admin`
- password: `admin123`

## Quick Test with curl

Import Postman API Collection located in /postman folder and test the following:
1) Login to get JWT
2) Register a lot
3) Register a vehicle
4) Check-in
5) Lot Status and Vehicles
6) Check-out (returns cost based on minutes * costPerMinute)

### Auto-Removal after 15 minutes
A scheduler runs every minute and auto-checkouts any active parking sessions older than 15 minutes, freeing a spot and recording the cost.

## Notes / Assumptions
- One active session per vehicle is enforced.
- Occupancy is derived from check-ins/outs on the lot and guarded against overfill.
- Cost is `ceil(minutes) * costPerMinute` with a minimum of 1 minute charged.
- Input/output is JSON, errors return JSON with an `error` message.
- Optional: import the included collection of sample curl commands from this README into your Postman.
