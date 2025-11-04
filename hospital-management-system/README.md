# Hospital Management System

A comprehensive Java-based Hospital Management System using JDBC and MySQL for managing patients, appointments, medical records, and pharmacy inventory.

## Features

### 1. Patient Registration and Medical Records
- Patient registration with personal details
- Medical history tracking
- Patient information management
- Emergency contact management

### 2. Doctor Scheduling and Appointments
- Appointment scheduling system
- Doctor availability management
- Appointment status tracking (Scheduled, Completed, Cancelled)
- Patient appointment history

### 3. Billing and Insurance Processing
- Bill generation for treatments
- Insurance claim processing
- Payment status tracking
- Itemized billing system

### 4. Pharmacy Inventory Management
- Medicine inventory tracking
- Stock level monitoring
- Low stock alerts
- Expiry date management
- Medicine categorization

## Technology Stack

- **Java 8+** - Core programming language
- **JDBC** - Database connectivity
- **MySQL** - Database management system
- **Maven** - Dependency management (optional)

## Project Structure

```
hospital-management-system/
├── src/
│   └── com/
│       └── hospital/
│           ├── model/          # Data models (Patient, Doctor, Appointment, etc.)
│           ├── dao/            # Data Access Objects
│           ├── service/        # Business logic layer
│           ├── util/           # Utility classes (Database connection)
│           └── ui/             # User interface classes
├── database/
│   └── schema.sql             # Database schema and sample data
├── lib/                       # External JAR files
└── README.md
```

## Setup Instructions

### Prerequisites
- Java 8 or higher
- MySQL Server 5.7 or higher
- MySQL JDBC Driver (mysql-connector-java)

### Database Setup
1. Install and start MySQL server
2. Create the database and tables:
   ```sql
   mysql -u root -p < database/schema.sql
   ```

### Application Setup
1. Clone or download the project
2. Download MySQL JDBC Driver and place it in the `lib/` folder
3. Update database connection details in `DatabaseConnection.java`:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/hospital_management";
   private static final String USERNAME = "your_username";
   private static final String PASSWORD = "your_password";
   ```

### Compilation and Execution
```bash
# Compile the project
javac -cp "lib/*" -d . src/com/hospital/**/*.java

# Run the application
java -cp ".:lib/*" com.hospital.ui.HospitalManagementSystem
```

## Usage

### Main Menu Options
1. **Patient Management**
   - Register new patients
   - View patient details
   - List all patients

2. **Appointment Management**
   - Schedule appointments
   - View doctor schedules
   - Complete appointments

3. **Pharmacy Management**
   - Add medicines to inventory
   - View current inventory
   - Update stock levels
   - Check low stock alerts

## Database Schema

### Key Tables
- `patients` - Patient information and contact details
- `doctors` - Doctor profiles and specializations
- `appointments` - Appointment scheduling and status
- `medical_records` - Patient medical history
- `pharmacy_inventory` - Medicine stock management
- `bills` - Billing and payment tracking
- `bill_items` - Itemized bill details

## Sample Data

The system comes with sample data including:
- 3 doctors with different specializations
- Basic medicine inventory
- Sample appointment and billing records

## Future Enhancements

- Web-based user interface
- Role-based access control
- Report generation
- Email notifications
- Integration with external systems
- Mobile application support

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is open source and available under the MIT License.

## Contact

For questions or support, please create an issue in the GitHub repository.