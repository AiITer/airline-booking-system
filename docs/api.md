# Airline Booking API

## Scheduled Flights

### Create a scheduled flight

`POST /api/flights`

Creates a new scheduled flight.

### Get a scheduled flight

`GET /api/flights/{id}`

Returns the scheduled flight with the given ID.

- `200 OK` — flight found
- `404 Not Found` — flight does not exist

### Search scheduled flights

`GET /api/flights?origin=YYZ&destination=YVR&date=2026-12-09`

Searches scheduled flights by origin, destination, and departure date.

- `200 OK` — returns matching flights
- An empty array `[]` means no matching flights were found
- The `date` query parameter uses ISO format: `YYYY-MM-DD`.