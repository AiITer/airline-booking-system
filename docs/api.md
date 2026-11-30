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