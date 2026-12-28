-- V7: change shows.ticket_price from DECIMAL(10, 2) to DECIMAL(6, 2) -> max 9999.99 (2 digits after the point).
-- New migration instead of editing V6, because V6 has already run (editing it would break its checksum).
ALTER TABLE shows MODIFY ticket_price DECIMAL(6, 2);
