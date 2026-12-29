package com.example.demo;
import javafx.application.Application;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;


public class HelloApplication extends Application {
    public HBox roomRow1,roomRow2,roomRow3,roomRow4,roomRow5;
    public final int allFieldsSize=130;
    public final String defueltMassage = "Fill the blanks to add a Guest";
    public Hotel AlMaarefHotel = new Hotel();


    @Override
    public void start(Stage stage) throws IOException {

        stage.setTitle("Al Maaref Hotel");
        Image alMaarefLogo = new Image("logo.png");
        stage.getIcons().add(alMaarefLogo);

        TabPane tabs = new TabPane();
        VBox guestContent = new VBox(15);
        guestContent.setPadding(new Insets(20));
        guestContent.setAlignment(Pos.TOP_LEFT);
        guestContent.setFillWidth(false);

        TextField firstNameField = new TextField();
        firstNameField.setPrefWidth(allFieldsSize);
        firstNameField.setPromptText("First name");

        TextField lastNameField = new TextField();
        lastNameField.setPrefWidth(allFieldsSize);
        lastNameField.setPromptText("Last name");

        TextField phoneField = new TextField();
        phoneField.setPrefWidth(allFieldsSize);
        phoneField.setPromptText("Phone Number");

        Label lable = new Label("Add and view guest");
        Label massage = new Label(defueltMassage);

        //VBox.setMargin(firstNameField, new Insets(10, 0, 0, 125));
        //VBox.setMargin(lastNameField, new Insets(-30, 0, 0, 400));
        //VBox.setMargin(addGuest, new Insets(10,0,0,37));
        //ListView<Guest> guestList = new ListView<>(AlMaarefHotel.guests);
        TableView<Guest> guestTable = new TableView<>();
        guestTable.setItems(AlMaarefHotel.guests);
        guestTable.setPrefWidth(700);

        TableColumn<Guest, String> idColumn =
                new TableColumn<>("Guest ID");
        idColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getGuestID()));

        TableColumn<Guest, String> firstNameColumn =
                new TableColumn<>("First Name");
        firstNameColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getFirstName()));

        TableColumn<Guest, String> lastNameColumn =
                new TableColumn<>("Last Name");
        lastNameColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getLastName()));

        TableColumn<Guest, String> phoneColumn =
                new TableColumn<>("Phone");
        phoneColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getPhone()));

        TableColumn<Guest, String> checkColumn =
                new TableColumn<>("Status");
        checkColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getStatus()));

        guestTable.getColumns().addAll(idColumn, firstNameColumn, lastNameColumn, phoneColumn, checkColumn);

        /// test Field==================================
        Button searchButton = new Button("Search Guest");

        searchButton.setOnAction(event -> {
            Stage searchStage = new Stage();
            searchStage.initModality(Modality.APPLICATION_MODAL);
            searchStage.setTitle("Search Guest");
            searchStage.setResizable(false);

            TextField searchField = new TextField();
            searchField.setPromptText("Enter guest Identification");

            Label result = new Label();

            Button findButton = new Button("Search");
            findButton.setOnAction(e -> {
                Guest guest = AlMaarefHotel.checkGuest(searchField.getText().trim());

                if(guest == null){
                    result.setText("Guest not found");
                }else {
                    result.setText("ID:" + guest.getGuestID() + "\nName:" +guest.getFirstName() + " " + guest.getLastName() + "\nPhone:" + guest.getPhone());
                }
            });

            HBox searchRow = new HBox(10,searchField,findButton);
            VBox layout = new VBox(10,searchRow, result);
            layout.setPadding(new Insets(15));

            searchStage.setScene(new Scene(layout, 250, 200));
            searchStage.showAndWait();
        });

        /// end test Field=============================================

        Button checkButton = new Button("Check");
        checkButton.setOnAction(e ->{
            Guest selectedGuest = guestTable.getSelectionModel().getSelectedItem();
            if(selectedGuest.isCheckIn()){
                selectedGuest.setCheckIn(false);
            }else {
                selectedGuest.setCheckIn(true);
            }
            guestTable.refresh();

        });

        Button deleteButton = new Button("Delete");
        deleteButton.setOnAction(event -> {
            Guest selectedGuest = guestTable.getSelectionModel().getSelectedItem();
            if(selectedGuest == null){
                massage.setText("Sellect guest to detete!");
            }
            else {AlMaarefHotel.removeGuest(selectedGuest);
                massage.setText(defueltMassage);
            }


        });
        Button settingButton = new Button(":");

        Button addGuest = new Button("Add Guest");
        addGuest.setOnAction(event -> {
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty()) {
                massage.setText("Please fill in all guest details.");
                return;
            }

            Guest guest = new Guest(firstName, lastName, phone);
            AlMaarefHotel.addGuest(guest);

            massage.setText("Guest added: " + guest.getGuestID());
        });

        HBox nameRow = new HBox(10, new Label("First name:"), firstNameField,new Label("Last name:"), lastNameField);

        HBox phoneRow = new HBox(10, new Label("Phone:"), phoneField);
        phoneRow.setMargin(phoneField, new Insets(0,0,0,20));

        HBox massageRow = new HBox(10, massage);

        HBox buttonRow = new HBox(10,addGuest,checkButton,deleteButton,searchButton);
        buttonRow.setMargin(searchButton,new Insets(0,0,0,10));//400
        buttonRow.setMargin(deleteButton,new Insets(0,0,0,350));

        guestContent.getChildren().addAll(lable, nameRow, phoneRow, massageRow, buttonRow,guestTable);



        /// ====================ROOM Content====================================================================
        ///ListView<Room> roomList = new ListView<>();
        TableView<Room> roomTable = new TableView<>();
        roomTable.setItems(AlMaarefHotel.rooms);
        roomTable.setPrefWidth(700);
        ChoiceBox<String> roomTypeChoice = new ChoiceBox<>();
        roomTypeChoice.getItems().addAll("All rooms","Standard","Available Standard","Suite","Available Suite");
        roomTypeChoice.setValue("All rooms");

        TableColumn<Room, Number> numberColumn =
                new TableColumn<>("Room No.");
        numberColumn.setCellValueFactory(cell ->
                new SimpleIntegerProperty(
                        cell.getValue().getRoomNumber()));

        TableColumn<Room, String> typeColumn =
                new TableColumn<>("Type");
        typeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getRoomType()));

        TableColumn<Room, Number> priceColumn =
                new TableColumn<>("Price");
        priceColumn.setCellValueFactory(cell ->
                new SimpleDoubleProperty(
                        cell.getValue().getPrice()));

        TableColumn<Room, String> statusColumn =
                new TableColumn<>("Status");
        statusColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().isAvailable() ? "Available" : "Booked"));

        TableColumn<Room, String> amenitiesColumn =
                new TableColumn<>("Amenities");
        amenitiesColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().amenitiesToString()));
        //amenities
        TableColumn<Room, String> guestColumn =
                new TableColumn<>("Guest ID");
        guestColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getBookedGuestID() == null
                                ? "-"
                                : cell.getValue().getBookedGuestID()));

        TextField amenitiesField = new TextField();
        amenitiesField.setPrefWidth(allFieldsSize);
        amenitiesField.setPromptText("Amenities");

        TextField priceField = new TextField();
        priceField.setPrefWidth(allFieldsSize);
        priceField.setPromptText("Price");

        TextField bookField = new TextField();
        bookField.setPrefWidth(allFieldsSize);
        bookField.setPromptText("Booked ID");

        Label roomLabel =new Label("Room Section");
        Label massage2 = new Label(defueltMassage);

        Button addroom = new Button("Add Room");
        Button book = new Button("Book");
        Button unBook = new Button("Unbook");
        Button removeRoom = new Button("Delete");

        removeRoom.setOnAction(e ->{
            massage2.setText("Select room first!");
            Room selectedRoom = roomTable.getSelectionModel().getSelectedItem();
            AlMaarefHotel.removeroom(selectedRoom);
            massage2.setText("You removed room num "+selectedRoom.getRoomNumber());
        });

        addroom.setOnAction(e ->{
            String[] tarray = new String[5];
            massage2.setText("Incorrect Input");
            String roomType =roomTypeChoice.getValue();
            int price = Integer.parseInt(priceField.getText().trim());
            if(roomType.equals("Standard")){
                System.out.println("new standard room added");
                AlMaarefHotel.addRoom(new StandardRoom(price));
                massage2.setText("New standard room Added");}
            else if (roomType.equals("Suite")) {
                System.out.println("new suite room added");
                AlMaarefHotel.addRoom(new SuiteRoom(price,amenitiesField.getText().split(",")));
                massage2.setText("New suite room Added");
            }
            roomTable.refresh();});

        book.setOnAction(e ->{
            String bookID = bookField.getText().trim();
            Room selectedRoom = roomTable.getSelectionModel().getSelectedItem();
            massage2.setText("Something is Wrong!");
            Guest guest= AlMaarefHotel.checkGuest(bookID);
            if(guest==null){massage2.setText("No such ID");}
            else{
            if(selectedRoom.isAvailable()){
                AlMaarefHotel.bookroom(bookID, selectedRoom.getRoomNumber());
                //AlMaarefHotel.checkIn(guest.getGuestID(),true);
                massage2.setText("You Booked a room");
            }
            else{massage2.setText("This room is already booked");}}
            guestTable.refresh();
            roomTable.refresh();});

        unBook.setOnAction(e ->{
            massage2.setText("Please select room first!");
            Room selectedRoom = roomTable.getSelectionModel().getSelectedItem();
            if(selectedRoom.isAvailable()){
                massage2.setText("This room is not even booked");
            }else{
                massage2.setText("You unbooked room " + selectedRoom.getRoomNumber());
                //AlMaarefHotel.checkIn(selectedRoom.getBookedGuestID(),false);
                AlMaarefHotel.cancelBooking(selectedRoom);
                //selectedRoom.setAvailable(true);
            }
            guestTable.refresh();
            roomTable.refresh();});

        HBox roomRow1 = new HBox(15,roomLabel);
        HBox roomRow2 = new HBox(15,new Label("Type:         "),roomTypeChoice);
        HBox roomRow3 = new HBox(15,new Label("Price:         "),priceField,addroom,removeRoom);
        HBox roomRow4 = new HBox(15,new Label("Booked ID:"),bookField,book,unBook);
        HBox roomRow8 = new HBox(15,massage2);
        HBox roomRow9 = new HBox(15,roomTable);
        VBox roomContent = new VBox(15,roomRow1,roomRow2,roomRow3,roomRow4,roomRow8,roomRow9);
        roomContent.setPadding(new Insets(20));
        roomContent.setAlignment(Pos.TOP_LEFT);

        roomTypeChoice.setOnAction(event -> {
            String choice = roomTypeChoice.getValue();
            ObservableList<Room> filteredRooms = FXCollections.observableArrayList();

            if (choice.equals("Standard")) {
                roomRow4.getChildren().remove(amenitiesField);

                roomTable.setItems(AlMaarefHotel.rooms.filtered(room -> room instanceof StandardRoom));
            }
            else if (choice.equals("Available Standard")) {
                for(int i=0;i<AlMaarefHotel.rooms.size();i++){
                    if(AlMaarefHotel.rooms.get(i).isAvailable() && AlMaarefHotel.rooms.get(i).getRoomType()=="Standard"){
                        filteredRooms.add(AlMaarefHotel.rooms.get(i));
                    }
                }
                roomTable.setItems(filteredRooms);
            }
            else if (choice.equals("Suite")) {
                roomRow4.getChildren().add(amenitiesField);
                roomTable.setItems(AlMaarefHotel.rooms.filtered(room -> room instanceof SuiteRoom));
                //AlMaarefHotel.rooms.filtered(room -> room.isAvailable());"Available Standard"
                //AlMaarefHotel.rooms.filtered(room -> room instanceof SuiteRoom)
            }
            else if (choice.equals("Available Suite")) {
                roomRow4.getChildren().remove(amenitiesField);

                for(int i=0;i<AlMaarefHotel.rooms.size();i++){
                    if(AlMaarefHotel.rooms.get(i).isAvailable() && AlMaarefHotel.rooms.get(i).getRoomType()=="Suite"){
                        filteredRooms.add(AlMaarefHotel.rooms.get(i));
                    }
                }
                roomTable.setItems(filteredRooms);
            }
            else {roomRow4.getChildren().remove(amenitiesField);
                roomTable.setItems(AlMaarefHotel.rooms);
            }
        });

        /// ==================================================================================
        roomTable.getColumns().addAll(numberColumn, typeColumn, priceColumn, statusColumn, guestColumn,amenitiesColumn);
        Tab guestsTab = new Tab("Guests",guestContent);
        Tab roomsTab = new Tab("Rooms",roomContent);
        Tab logInTab = new Tab("Login");

        guestsTab.setClosable(false);
        roomsTab.setClosable(false);
        logInTab.setClosable(false);


        Scene scene = new Scene(tabs, 900, 600);
        guestTable.setId("guest-list");
        roomTable.setId("room-list");
        scene.getStylesheets().add(getClass().getResource("/hotel.css").toExternalForm()); // I use ChatGPT soo much in this part

        tabs.getTabs().addAll(guestsTab, roomsTab,logInTab);
        tabs.setSide(Side.LEFT);
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }

}
