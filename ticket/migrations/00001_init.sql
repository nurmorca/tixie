-- +goose Up
CREATE TABLE IF NOT EXISTS EVENTS (
    EV_ID BIGSERIAL PRIMARY KEY,
    EV_NAME VARCHAR(255) NOT NULL,
    EV_HOST VARCHAR(255) NOT NULL,
    EV_DESCRIPTION TEXT,
    EV_VENUE VARCHAR(255) NOT NULL,
    EV_DATETIME TIMESTAMP NOT NULL,
    EV_CREATED_AT TIMESTAMP NOT NULL DEFAULT NOW(),
    EV_UPDATED_AT TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS VENUE (
    VE_ID BIGSERIAL PRIMARY KEY,
    VE_NAME VARCHAR(255) NOT NULL UNIQUE,
    VE_CAPACITY INT,
    VE_CREATED_AT TIMESTAMP NOT NULL DEFAULT NOW(),
    VE_UPDATED_AT TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS SEAT (
    se_id BIGSERIAL PRIMARY KEY,
    se_venue_id INT REFERENCES VENUE(VE_ID),
    se_seat_row VARCHAR(10),    
    se_seat_number INT,         
    se_seat_type VARCHAR(50),
    se_created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    se_updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS TICKET (
    TI_ID BIGSERIAL PRIMARY KEY,
    TI_EVENT_ID INT REFERENCES events(ev_id),
    TI_SEAT_ID INT REFERENCES seat(se_id),
    TI_PRICE DECIMAL(10, 2) NOT NULL,
    TI_STATUS VARCHAR(20) DEFAULT 'available',
    TI_CREATED_AT TIMESTAMP NOT NULL DEFAULT NOW(),
    TI_UPDATED_AT TIMESTAMP NOT NULL DEFAULT NOW()
);

ALTER TABLE TICKET ADD CONSTRAINT TI_STATUS CHECK (TI_STATUS IN ('AVAILABLE', 'SOLD', 'RESERVED'));
CREATE INDEX idx_tickets_event_id ON ticket(TI_EVENT_ID);
CREATE INDEX idx_events_date ON events(EV_DATETIME);
ALTER TABLE SEAT ADD CONSTRAINT UQ_SEAT_ROW_NUMBER UNIQUE (se_seat_row, se_seat_number);
ALTER TABLE TICKET ADD CONSTRAINT UQ_TICKET_EVENT_ID UNIQUE (TI_EVENT_ID, TI_SEAT_ID);

INSERT INTO events (ev_host, ev_name, ev_venue, ev_description, ev_created_at, ev_datetime)
VALUES (
    'daft punk',
    'istanbul music fest',
    'istanbul arena',
    'a night of live music featuring local and international artists.',
    NOW(),
    '2026-06-15 20:00:00'
);
INSERT INTO venue(VE_NAME, VE_CAPACITY) VALUES ('istanbul arena', 44);
INSERT INTO seat (se_venue_id, se_seat_row, se_seat_number, se_seat_type) 
SELECT 
    1,
    row_letter,
    seat_num,
    CASE WHEN row_letter IN ('A', 'B') THEN 'VIP' ELSE 'STANDARD' END
FROM 
    unnest(ARRAY['A','B','C','D']) AS row_letter,
    generate_series(1, 11) AS seat_num;

INSERT INTO ticket (TI_EVENT_ID, TI_SEAT_ID, TI_STATUS, TI_PRICE)
SELECT 
    1,
    se_id,
    'AVAILABLE',
    CASE WHEN se_seat_type = 'VIP' THEN 1500.00 ELSE 750.00 END
FROM seat
WHERE se_venue_id = 1;

-- +goose StatementBegin
CREATE FUNCTION set_events_updated_at() RETURNS trigger AS $$
BEGIN
    NEW.ev_updated_at = now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
-- +goose StatementEnd

CREATE TRIGGER trg_events_updated_at
BEFORE UPDATE ON events
FOR EACH ROW EXECUTE FUNCTION set_events_updated_at();

-- +goose StatementBegin
CREATE FUNCTION set_ticket_updated_at() RETURNS trigger AS $$
BEGIN
    NEW.ti_updated_at = now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
-- +goose StatementEnd

CREATE TRIGGER trg_ticket_updated_at
BEFORE UPDATE ON ticket
FOR EACH ROW EXECUTE FUNCTION set_ticket_updated_at();

-- +goose StatementBegin
CREATE FUNCTION set_seat_updated_at() RETURNS trigger AS $$
BEGIN
    NEW.se_updated_at = now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
-- +goose StatementEnd

CREATE TRIGGER trg_seat_updated_at
BEFORE UPDATE ON seat
FOR EACH ROW EXECUTE FUNCTION set_seat_updated_at();

-- +goose StatementBegin
CREATE FUNCTION set_venue_updated_at() RETURNS trigger AS $$
BEGIN
    NEW.ve_updated_at = now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;
-- +goose StatementEnd

CREATE TRIGGER trg_venue_updated_at
BEFORE UPDATE ON venue
FOR EACH ROW EXECUTE FUNCTION set_venue_updated_at();
