import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Address{
	
	private String area;
	private String city;
	private String state;
	int pincode;
	
	public Address(String area, String city, String state, int pincode) {
		super();
		this.area = area;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public void getAddressInfo() {
		System.out.println("\n Address Info");
		System.out.println("Area: " +area +", City: "+city+", State: "+state+", Pincode: "+pincode);
	}
}
class lDriver{
	
	private String name;
	private long contact;
	private String liscense;
	private Address address;
	
	public lDriver(String name, long contact, String liscense) {
		super();
		this.name = name;
		this.contact = contact;
		this.liscense = liscense;
		this.address = new Address("Sector-12 Bhosari","Pune","Maharashtra",411026);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public String getLiscense() {
		return liscense;
	}

	public void setLiscense(String liscense) {
		this.liscense = liscense;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	public void getDriverInfo() {
		System.out.println("\n DRIVER Info");
		System.out.println("Name: " +name +", Contact: "+contact+", Liscense: "+liscense);
	}
}
class Manager{
	private String name;
	private long contact;
	private String pass;
	public Manager(String name, long contact, String pass) {
		super();
		this.name = name;
		this.contact = contact;
		this.pass = pass;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public String getPassword() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	
	public void getManagerInfo() {
		System.out.println("\n MANAGER Info");
		System.out.println("Name: " +name +", Contact: "+contact);
	}
}
class Passenger{
	private String firstName;
	private String lastName;
	private String password;
	private long contact;
	private String email;
	private String gender;
	private int age;
	private String seatNumber;
	private double price = 1500;

	
	public Passenger(String firstName,String lastName ,String password, long contact, String email, String gender, int age) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.password = password;
		this.contact = contact;
		this.email = email;
		this.gender = gender;
		this.age = age;
		
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getContact() {
		return this.contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}
	public double getTicketPrice() {
		return this.price;
	}
	
	public void getPassengerInfo(){
		
		System.out.println("\n PASSENGER INFO");
		System.out.println("First Name: "+firstName);
		System.out.println("Last Name: "+lastName);
		System.out.println("Contact: "+contact);
		System.out.println("Email: "+email);
		System.out.println("Gender: "+gender);
		System.out.println("Age: "+age);
	}
	
	
	
}
class Bus{
	private static String busNumber = "MH - 12 - AA - 1234";
	private static String arrivalTime = "7:30pm";
	private static String location = "Deccan Pune";
	private lDriver driver;
	private Manager manager;
	private final static int CAPACITY =40;
	private int passengerIndx = 0;
	private Passenger[] passengerList = new Passenger[CAPACITY];
	private String [][] seats = new String[10][4];
	
	{
		char ch = 'A';
		for(int rows = 0; rows<10; rows++) {
			for(int columns = 0; columns<4; columns++) {
				seats[rows][columns] = (" "+ch+(columns+1));
			}
			ch++;
		}
	}
	
	{
		driver  = new lDriver("Champak",9876543219l,"DL-985988435854");
	}
	
	public void addManager(Manager manager) {
		this.manager = manager;
		
	}
	public Manager getManager() {
		return this.manager;
	}
	public String[][] getSeats(){
		return this.seats;
	}
	public void addPassenger(Passenger passenger, String seatNumber) {
		passengerList[passengerIndx++] = passenger;
		passenger.setSeatNumber(seatNumber);
	}
	public lDriver getDriver() {
		return this.driver;
	}
	public void getBusInfo() {
		System.out.println("\n BUS INFO");
		System.out.println("Number: "+busNumber);
		System.out.println("Location: "+location);
		System.out.println("arrivalTime: "+arrivalTime);
	}
	public Passenger[] getPassengerList() {
		return this.passengerList;
	}
}
class Application{
	
	private Bus bus = new Bus();
	private ArrayList<Passenger> passengerList = new ArrayList<Passenger>();
	
	public void launch() {
		for(; ;) {
			System.out.println("\n **** WELCOME ****");
			System.out.println("\n LAL_PARI BOOKING SYSTEM");
			System.out.println("1. Login");
			System.out.println("2. Create Account");
			System.out.println("3. Exit");
			
			System.out.println("Enter your Option: ");
			int option  = new Scanner(System.in).nextInt();
			
			switch(option) {
			 	case 1-> login();
			 	case 2 -> createAccount();
			 	default -> System.out.println("\n INVALID OPTION");
			}
		}
	}
	
	public void createAccount() {
		System.out.println("\n CREATE ACCOUNT MODULE");
		System.out.println("1. Passenger");
		System.out.println("2. Manager");
		System.out.println("Enter your option: ");
		int option = new Scanner(System.in).nextInt();
		
		switch(option) {
			case 1 -> passengerAccountCreation();
			case 2 -> managerAccountCreation();
			default ->System.out.println("\n INVALID OPTION");
		}
	}
	private void managerAccountCreation() {
		if(bus.getManager() != null) {
			System.out.println("\n MANAGER ACCOUNT ALREADY EXIST \n");
			return;
		}
		System.out.println("\n MANAGER ACCOUNT CREATION MODULE");
		
		System.out.println("Name: ");
		String name = new Scanner(System.in).nextLine();
		
		System.out.println("Contact: ");
		long contact = new Scanner(System.in).nextLong();
		
		System.out.println("Password: ");
		String password = new Scanner(System.in).next();
		
		Manager manager = new Manager(name,contact,password);
		bus.addManager(manager);
	}
	
	public void passengerAccountCreation() {
		System.out.println("\n Passenger ACCOUNT CREATION MODULE");
		System.out.println("FirstName: ");
		String firstName = new Scanner(System.in).nextLine();
		
		System.out.println("FirstName: ");
		String lastName = new Scanner(System.in).nextLine();
		System.out.println("Password: ");
		String password = new Scanner(System.in).next();
		
		System.out.println("Contact: ");
		long contact = new Scanner(System.in).nextLong();
		
		//validate email
		String mail = null;
		outerLoop: for(; ;)
		{
			System.out.println("Email: ");
			mail = new Scanner(System.in).next();
			
			for(Passenger ele : passengerList)
			{
				if(mail.equals(ele.getEmail())) {
					System.out.println("\n MAIL IS ALREADY EXIST \n");
					String [] suggestion = suggestions(firstName);
					System.out.println(Arrays.toString(suggestion));
					continue outerLoop;
				}
			}
			break;
		}
		System.out.println("Gender: ");
		String gender = new Scanner(System.in).nextLine();
		
		System.out.println("Age: ");
		int age = new Scanner(System.in).nextInt();
		
		Passenger passenger = new Passenger(firstName,lastName,password,contact,mail,gender,age);
		for(Passenger ele : passengerList) {
			if(ele.getContact() == contact) {
				System.out.println("\n PASSENGER ACCOUNT ALREADY EXIST \n");
				break;
			}
			
		}
		passengerList.add(passenger);
		
	}
	
	public String[] suggestions(String firstName) {
	
		String [] suggestion = new String[3];
		for(int i =0; i<3; i++)
		{
			String randomeNumber  = "";
			for(int j = 1; j<=4; j++)
			{
				int dgt = (int)(Math.random()*10);
				randomeNumber += dgt;
			}
			String gmail  = firstName +randomeNumber +"@gmail.com";
		
		
			for(Passenger ele : passengerList)
			{
				if(gmail.equals(ele.getEmail())) {
					i--;
					continue;
				}
			}
			suggestion[i] = gmail;
		}
			return suggestion;
	}
	public void login() {
		System.out.println("\n LOGIN MODULE");
		System.out.println("Contact: ");
		long contact = new Scanner(System.in).nextLong();
		System.out.println("Password: ");
		
		String password = new Scanner(System.in).next();
		
		if(bus.getManager() !=null) {
			if(contact == bus.getManager().getContact() && password.equals(bus.getManager().getPassword()))
			{
				managerHome();
			}
		}
		for( Passenger ele : passengerList) {
			if(ele.getContact() == contact && ele.getPassword().equals(password)) {
				homePassenger(ele);
				break;
			}
		}
		System.out.println("\n INVALID CRED \n");
	}

	

	public void managerHome() {
		
		for( ; ;) {
			
			System.out.println("\n MANAGER HOME MODULE");
			System.out.println("1. view All Ticket");
			System.out.println("2. EXIT");
			System.out.println("Enter your option: ");
			int option = new Scanner(System.in).nextInt();
			
			switch(option) {
			
			
			case 1 -> viewAllTicket();
			case 2 -> exit();
			default -> System.out.println("\n INVALID OPTION \n");
			}
		}
			
		
	}

	
	public void viewAllTicket() {
		
		System.out.println("\n ALL TICKETS \n");
		for(Passenger ele: bus.getPassengerList()) {
			
			if(ele == null)break;
			ele.getPassengerInfo();
			
			System.out.println("-------------------------------------------------");
		}
	}
	public void exit() {
		launch();
		
	}
	public void homePassenger(Passenger passenger) {
		
		for(; ;) {
			System.out.println("\n PASSENGER HOME MODULE");
			System.out.println("1. Book Seat");
			System.out.println("2. view Ticket");
			System.out.println("3. Cancel Tickets");
			System.out.println("4. History");
			System.out.println("5. Exit");
			System.out.println("Enter Your Option: ");
			
			int option = new Scanner(System.in).nextInt();
			
			switch(option) {
			
				case 1 -> bookSeat(passenger);
				case 2 -> viewTicket(passenger);
				case 3 -> cancelTicket();
				case 4 -> history();
				case 5 -> exit();
				default -> System.out.println("\n INVALID OPTION \n");
			
			}
		}
		
	}

	public void bookSeat(Passenger passenger) {
		
		System.out.println("\n Seat Booking Module");
		viewSeats();
		System.out.println("Enter your seat number: ");
		String seatNumber =  new Scanner(System.in).next();
		boolean flag = checkSeatAvail(seatNumber);
		
		if(flag) {
			System.out.println("\n YOUR SEAT IS CONFIRMED \n");
			bus.addPassenger(passenger, seatNumber);
		}else {
			System.out.println("\n Seat ALREADY BOOKED / INVALID \n");
		}
	}
	
	public boolean checkSeatAvail(String seatNumber) {
		String [] [] seats = bus.getSeats();
		
		int i =0;
		for(String [] rows : seats) {
			int j =0;
			for(String seat : rows) {
				if(seat.equals(seatNumber)) {
					
					seats[i][j] = "-";
					return true;
				}
				j++;
			}
			i++;
		}
		return false;
	}
	
	public void viewSeats() {
		System.out.println("\n ******* SEATS ****** \n");
		
		String[] [] seats = bus.getSeats();
		for(int i =0; i<10; i++) {
			int cnt = 1;
			System.out.println("  ");
			for(int j =0; j<4; j++) {
				System.out.println(seats[i][j]+" ");
				
				if(cnt ==2)System.out.println(" ");
				cnt++;
			}
			System.out.println();
		}
	}
	
	public void viewTicket(Passenger passenger) {
		System.out.println("\n  VIEW TICKET ");
		bus.getBusInfo();
		bus.getDriver().getDriverInfo();
		bus.getManager().getManagerInfo();
		System.out.println("Ticket price: "+passenger.getTicketPrice());
	}
	
	public void cancelTicket() {
		System.out.println("\n TICKET MODULE IS IN TESTING PHASE \n");
	}
	
	public void history() {
		System.out.println("\n HISTORY MODULE WILL BE ADDED IN NEXT UPDATE...!!!!");
	}
	

}
public class LalPariDriver {

	public static void main(String[] args) {
		Application application = new Application();
		application.launch();

	}

}