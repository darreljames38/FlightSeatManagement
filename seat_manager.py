# seat_manager.py

seats = {
    "1A": "Available",
    "1B": "Available",
    "1C": "Available",
    "2A": "Available",
    "2B": "Available",
    "2C": "Available"
}

def display_seats():
    for seat, status in seats.items():
        print(f"{seat}: {status}")

def book_seat(seat):
    if seat in seats and seats[seat] == "Available":
        seats[seat] = "Booked"
        print(f"Seat {seat} booked successfully.")
    else:
        print(f"Seat {seat} is not available.")

def cancel_seat(seat):
    if seat in seats and seats[seat] == "Booked":
        seats[seat] = "Available"
        print(f"Seat {seat} is now available.")
    else:
        print(f"Seat {seat} cannot be canceled.")

if __name__ == "__main__":
    import sys
    action = sys.argv[1]
    seat = sys.argv[2] if len(sys.argv) > 2 else None

    if action == "view":
        display_seats()
    elif action == "book":
        book_seat(seat)
    elif action == "cancel":
        cancel_seat(seat)
