# User Stories

## Flight Search

**As a traveler, I want to search for available flights by origin, destination, and departure date, so that I can find a suitable flight for my trip.**

### Acceptance Criteria

- The user can provide an origin, destination, and departure date.
- Matching scheduled flights are returned.
- Each result includes basic flight information and seat availability.
- If no flights match the search criteria, an empty result list is returned.
- Search results are returned in a consistent list format, even when only one flight matches.
- The returned flight details include the current number of available seats.
- Search results include both departure and arrival times for each matching flight.

## View Flight Details

**As a traveler, I want to view the details of a specific scheduled flight, so that I can evaluate whether it fits my travel plans.**

### Acceptance Criteria

- A scheduled flight can be retrieved by its ID.
- The response includes its route, departure and arrival times, and seat availability.
- If the flight does not exist, the API returns `404 Not Found`.
- Required flight information is validated before the flight is created.
- A newly created flight starts with `availableSeats` equal to `totalSeats`.

- ## Create Scheduled Flight

**As an administrator, I want to create a scheduled flight, so that it becomes available for search and booking.**

### Acceptance Criteria

- A successfully created flight can be retrieved by its generated ID.
- The creation response includes the generated flight ID.
- A successfully created flight returns `201 Created`.

