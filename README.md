# Train Ticket Booking System (Java)

A beginner-friendly console-based train ticket booking project.

## Features
- View sample trains
- Search trains by source and destination
- Book a ticket
- Generate a demo PNR number
- Check booking status using PNR
- Cancel a booking and restore the seat count

## Technology
- Java 17
- Maven
- Java Collections (ArrayList)

## Requirements
- JDK 17 or later
- Maven (optional if running directly from an IDE)

## Run using Maven
Open a terminal in this project folder and run:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.codtech.train.TrainTicketBookingApp"
```

You can also open the folder as a Maven project in Eclipse or IntelliJ and run
`TrainTicketBookingApp.java`.

## Important project note
This is an educational demo only. It uses sample train data and stores bookings
in memory while the program is running. It does not connect to Indian Railways,
check live seat availability, issue official tickets, or process payments.
