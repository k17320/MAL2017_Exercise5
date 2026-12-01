package com.shiftclaimer.ecercise5v1;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory data shared by the Employee and Manager screens.
 * Exercise 5 only assesses the UI, so there is no database or backend:
 * edit the seed() method below to change the demo data.
 */
final class BookingStore {

    static final String EMPLOYEE_NAME = "Sam (Employee)";
    static final String MANAGER_NAME = "Manager";

    enum Role { EMPLOYEE, MANAGER }

    private static final List<Room> ROOMS = new ArrayList<>();
    private static final List<Booking> BOOKINGS = new ArrayList<>();
    private static TimeSlot selectedSlot = new TimeSlot("Tue 18 Nov", 14, 0);
    private static Role role = Role.EMPLOYEE;
    private static String preselectedRoom;

    static { seed(); }

    private BookingStore() { }

    private static void seed() {
        ROOMS.add(new Room("Meeting Room 1", "Meeting room", 4));
        ROOMS.add(new Room("Meeting Room 2", "Meeting room", 6));
        ROOMS.add(new Room("Meeting Room 3", "Meeting room", 6));
        ROOMS.add(new Room("Meeting Room 4", "Meeting room", 8));
        ROOMS.add(new Room("Meeting Room 5", "Meeting room", 10));
        ROOMS.add(new Room("Seminar Room 1", "Seminar room", 30));
        ROOMS.add(new Room("Seminar Room 2", "Seminar room", 50));

        TimeSlot busy = new TimeSlot("Tue 18 Nov", 14, 0);
        // Already booked at the default time (shown as "Booked" to managers)
        BOOKINGS.add(new Booking("Meeting Room 1", busy, "Colleague", Booking.Status.APPROVED));
        BOOKINGS.add(new Booking("Meeting Room 3", busy, "Colleague", Booking.Status.APPROVED));
        BOOKINGS.add(new Booking("Seminar Room 1", busy, "Colleague", Booking.Status.APPROVED));

        // The logged-in employee's bookings
        BOOKINGS.add(new Booking("Meeting Room 2", busy, EMPLOYEE_NAME, Booking.Status.PENDING));
        BOOKINGS.add(new Booking("Seminar Room 1", new TimeSlot("Fri 21 Nov", 10, 0), EMPLOYEE_NAME, Booking.Status.APPROVED));
        BOOKINGS.add(new Booking("Meeting Room 4", new TimeSlot("Mon 17 Nov", 9, 0), EMPLOYEE_NAME, Booking.Status.REJECTED));

        // Other employees' requests waiting for the manager
        BOOKINGS.add(new Booking("Meeting Room 2", new TimeSlot("Tue 19 Nov", 14, 0), "Ali (Employee)", Booking.Status.PENDING));
        BOOKINGS.add(new Booking("Seminar Room 2", new TimeSlot("Fri 21 Nov", 10, 0), "Mei (Employee)", Booking.Status.PENDING));

        // The manager's own bookings
        BOOKINGS.add(new Booking("Meeting Room 3", new TimeSlot("Wed 19 Nov", 9, 0), MANAGER_NAME, Booking.Status.APPROVED));
        BOOKINGS.add(new Booking("Seminar Room 2", new TimeSlot("Thu 20 Nov", 13, 0), MANAGER_NAME, Booking.Status.APPROVED));
    }

    static List<Room> getRooms() { return new ArrayList<>(ROOMS); }

    static TimeSlot getSelectedSlot() { return selectedSlot; }
    static void setSelectedSlot(TimeSlot slot) { selectedSlot = slot; }

    static Role getRole() { return role; }
    static void setRole(Role newRole) { role = newRole; }

    static String getCurrentOwner() {
        return role == Role.EMPLOYEE ? EMPLOYEE_NAME : MANAGER_NAME;
    }

    /** A room is taken when an approved booking (or one awaiting cancellation) overlaps the slot. */
    static boolean isRoomBooked(String roomName, TimeSlot slot) {
        for (Booking b : BOOKINGS) {
            boolean active = b.getStatus() == Booking.Status.APPROVED
                    || b.getStatus() == Booking.Status.CANCEL_REQUESTED;
            if (active && b.getRoomName().equals(roomName) && b.getSlot().overlaps(slot)) {
                return true;
            }
        }
        return false;
    }

    static List<Room> getAvailableRooms(TimeSlot slot) {
        List<Room> result = new ArrayList<>();
        for (Room room : ROOMS) {
            if (!isRoomBooked(room.getName(), slot)) {
                result.add(room);
            }
        }
        return result;
    }

    static List<Booking> getBookingsOf(String owner) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : BOOKINGS) {
            if (b.getOwner().equals(owner)) {
                result.add(b);
            }
        }
        return result;
    }

    static List<Booking> getBookingsWithStatus(Booking.Status status) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : BOOKINGS) {
            if (b.getStatus() == status) {
                result.add(b);
            }
        }
        return result;
    }

    static void addBooking(Booking booking) { BOOKINGS.add(booking); }
    static void removeBooking(Booking booking) { BOOKINGS.remove(booking); }

    /** Set when a manager taps a vacant room, so the Book screen opens with it selected. */
    static void setPreselectedRoom(String roomName) { preselectedRoom = roomName; }

    static String takePreselectedRoom() {
        String value = preselectedRoom;
        preselectedRoom = null;
        return value;
    }
}
