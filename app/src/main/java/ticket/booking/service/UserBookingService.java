package ticket.booking.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.entities.Ticket;
import ticket.booking.util.UserServiceUtil;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class UserBookingService {

    private ObjectMapper objectMapper = new ObjectMapper();

    private List<User> userList;

    private User user;

    private final String USER_FILE_PATH = "app/src/main/java/ticket/booking/localDb/users.json";

    public UserBookingService(User user) throws IOException {
        this.user = user;
        loadUserListFromFile();
    }

    public UserBookingService() throws IOException {
        loadUserListFromFile();
    }

    private void loadUserListFromFile() throws IOException {
        userList = objectMapper.readValue(new File(USER_FILE_PATH), new TypeReference<List<User>>() {});
    }

    // 🔥 IMPORTANT: always get actual user from list
    private User getLoggedInUserFromList() {
        return userList.stream()
                .filter(u -> u.getName().equals(user.getName()) &&
                        UserServiceUtil.checkPassword(user.getPassword(), u.getHashedPassword()))
                .findFirst()
                .orElse(null);
    }

    public Boolean loginUser() {
        User actualUser = getLoggedInUserFromList();
        return actualUser != null;
    }

    public Boolean signUp(User user1) {
        try {
            userList.add(user1);
            saveUserListToFile();
            return true;
        } catch (IOException ex) {
            return false;
        }
    }

    private void saveUserListToFile() throws IOException {
        File usersFile = new File(USER_FILE_PATH);
        objectMapper.writeValue(usersFile, userList);
    }

    public void fetchBookings() {
        User actualUser = getLoggedInUserFromList();

        if (actualUser == null) {
            System.out.println("User not found. Please login again.");
            return;
        }

        actualUser.printTickets();
    }

    public Boolean cancelBooking(String ticketId) {

        if (ticketId == null || ticketId.isEmpty()) {
            System.out.println("Ticket ID cannot be null or empty.");
            return false;
        }

        User actualUser = getLoggedInUserFromList();

        if (actualUser == null) {
            System.out.println("User not found.");
            return false;
        }

        boolean removed = actualUser.getTicketsBooked()
                .removeIf(ticket -> ticket.getTicketId().equals(ticketId));

        if (removed) {
            try {
                saveUserListToFile();
            } catch (IOException e) {
                return false;
            }
            System.out.println("Ticket canceled.");
            return true;
        } else {
            System.out.println("No ticket found.");
            return false;
        }
    }

    public List<Train> getTrains(String source, String destination) {
        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source, destination);
        } catch (IOException ex) {
            return new ArrayList<>();
        }
    }

    public List<List<Integer>> fetchSeats(Train train) {
        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat) {
        try {
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getSeats();

            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {

                if (seats.get(row).get(seat) == 0) {

                    // ✅ mark seat booked
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    trainService.addTrain(train);

                    // 🔥 FIX: add ticket to actual user from list
                    User actualUser = getLoggedInUserFromList();

                    if (actualUser == null) {
                        System.out.println("User not found. Please login again.");
                        return false;
                    }

                    Ticket ticket = new Ticket(
                            UUID.randomUUID().toString(),
                            actualUser.getUserId(),
                            "bangalore",   // you can improve later
                            "delhi",
                            "2026-01-01",
                            train
                    );

                    if (actualUser.getTicketsBooked() == null) {
                        actualUser.setTicketsBooked(new ArrayList<>());
                    }

                    actualUser.getTicketsBooked().add(ticket);

                    saveUserListToFile();

                    return true;

                } else {
                    return false; // already booked
                }

            } else {
                return false; // invalid seat
            }

        } catch (IOException ex) {
            return false;
        }
    }
}