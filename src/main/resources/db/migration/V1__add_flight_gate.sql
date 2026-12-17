-- Adds flight gate assignment and prevents two flights sharing a gate at the same departure time.
-- Existing gate values are NULL, so existing rows do not conflict during this migration.
ALTER TABLE flight ADD COLUMN gate VARCHAR(20) NULL;
CREATE UNIQUE INDEX uq_flight_gate_departure ON flight (gate, departure_time);
