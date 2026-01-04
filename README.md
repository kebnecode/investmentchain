# Nigeria Investment Chain Abuja 2026 - Blockchain Investment Platform

A blockchain-based investment platform built with Spring Boot, React, and Web3 integration for Nigeria.

## Features

- User registration and authentication with JWT
- Investment plans with Naira and Ethereum support
- Web3 wallet integration (MetaMask)
- Secure investment management
- Responsive UI with animations

## Tech Stack

- **Backend**: Spring Boot 3.x, Java 17
- **Frontend**: React 18, Vite, Tailwind CSS
- **Database**: H2 (in-memory)
- **Blockchain**: Web3j for Ethereum integration
- **Authentication**: JWT, Spring Security

## Setup Instructions

### Backend Setup

1. Navigate to the backend directory:
```bash
cd backend
```

2. Build and run the Spring Boot application:
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user
- `GET /api/auth/profile` - Get user profile (requires authentication)

### Investment Plans
- `GET /api/plans` - Get all active investment plans
- `GET /api/plans/all` - Get all investment plans
- `GET /api/plans/{id}` - Get specific plan by ID
- `POST /api/plans` - Create a new plan (admin only)

### Wallet
- `POST /api/wallet/connect` - Connect wallet to user account
- `GET /api/wallet/info` - Get connected wallet info

### Investments
- `POST /api/investments` - Create a new investment
- `GET /api/investments` - Get user's investments
- `GET /api/investments/active` - Get user's active investments

## Project Structure

```
investmentchain/
├── backend/
│   ├── src/main/java/com/investmentchain/
│   │   ├── controller/     # REST controllers
│   │   ├── entity/         # JPA entities
│   │   ├── repository/     # JPA repositories
│   │   ├── service/        # Business logic
│   │   ├── dto/            # Data transfer objects
│   │   └── config/         # Configuration classes
│   └── pom.xml
└── frontend/
    ├── src/
    │   ├── components/     # React components
    │   ├── context/        # React context
    │   └── App.jsx         # Main app component
    ├── package.json
    └── vite.config.js
```

## Environment Configuration

The application uses the following configuration in `application.properties`:

```properties
# Server
server.port=8080

# H2 Database
spring.datasource.url=jdbc:h2:mem:investmentdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=password

# JWT
jwt.secret=investmentChainSecretKeyForJWTTokenGenerationWhichShouldBeLongEnough
jwt.expiration=86400000

# Web3 (update with your Infura project ID)
web3.provider-url=https://mainnet.infura.io/v3/YOUR_INFURA_PROJECT_ID
```

## Running Tests

To run backend tests:
```bash
mvn test
```

## Notes

- The application uses an in-memory H2 database for simplicity
- For production, replace with a persistent database
- Update the Web3 provider URL with your own Infura project ID
- The wallet connection feature simulates blockchain interaction