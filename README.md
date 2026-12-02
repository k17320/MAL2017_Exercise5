**Shared Office Booking App (Exercise 5)**

Android UI prototype for booking meeting and seminar rooms, built with Java and XML in Android Studio. It has two roles, Employee and Manager, each with its own screens and navigation. Data is held in memory (no backend), so it resets when the app closes.

**How to run**

Install Android Studio.

Clone the repository:
git clone (https://github.com/k17320/MAL2017_Exercise5.git)

In Android Studio choose File > Open and select the project root folder (the one containing settings.gradle.kts).

Wait for Gradle Sync to finish. If it does not start, use File > Sync Project with Gradle Files.

Choose an emulator or a connected phone and press Run.

Test login

Any valid email and a password of 6 or more characters will work, for example:

**Email	                  |  Password**
------------------------------------------
test@gmail.com	          |   123456


Log in (employee) opens the Employee screens.
Log in (manager) opens the Manager screens.


**What you can try**

**Employee**

- Browse available rooms and change the date and time.
- Request a booking, then view it under My bookings.
- Cancel a pending booking, or request cancellation of an approved one.

**Manager**

- See which rooms are booked or vacant at a chosen time.
- Book a room for yourself or for an employee.
- Approve or reject booking and cancellation requests.
- Try booking a room that is already taken to see the conflict screen.
