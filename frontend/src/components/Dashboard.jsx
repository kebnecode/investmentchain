import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import axios from 'axios';

const Dashboard = () => {
  const { user, logout } = useAuth();
  const [walletInfo, setWalletInfo] = useState(null);
  const [investments, setInvestments] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchUserData();
  }, []);

  const fetchUserData = async () => {
    try {
      // Fetch wallet info
      const walletResponse = await axios.get('http://localhost:8080/api/wallet/info');
      setWalletInfo(walletResponse.data);

      // In a real app, you would fetch user's investments here
      // For now, we'll set an empty array
      setInvestments([]);
    } catch (error) {
      console.error('Error fetching user data:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    logout();
  };

  if (loading) {
    return (
      <div className="dashboard">
        <div className="loading">Loading dashboard...</div>
      </div>
    );
  }

  return (
    <div className="dashboard">
      {/* Header */}
      <header className="dashboard-header">
        <div className="header-content">
          <h1>Dashboard</h1>
          <div className="user-info">
            <span>Welcome, {user?.fullName}</span>
            <button onClick={handleLogout} className="logout-btn">Logout</button>
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="dashboard-main">
        {/* Wallet Section */}
        <section className="wallet-section">
          <div className="wallet-card animated-card">
            <h3>Wallet Information</h3>
            {walletInfo ? (
              <div className="wallet-details">
                <div className="wallet-address">
                  <strong>Address:</strong> {walletInfo.walletAddress}
                </div>
                <div className="wallet-balance">
                  <strong>Balance:</strong> {walletInfo.balance} ETH
                </div>
                <div className="wallet-status">
                  <strong>Status:</strong> {walletInfo.isVerified ? 'Verified' : 'Not Connected'}
                </div>
              </div>
            ) : (
              <div className="no-wallet">
                <p>No wallet connected yet.</p>
                <Link to="/wallet" className="connect-wallet-btn">
                  Connect Wallet
                </Link>
              </div>
            )}
          </div>
        </section>

        {/* Quick Actions */}
        <section className="quick-actions">
          <h3>Quick Actions</h3>
          <div className="actions-grid">
            <Link to="/plans" className="action-card">
              <div className="action-icon">📈</div>
              <h4>Investment Plans</h4>
              <p>View and select investment plans</p>
            </Link>
            <Link to="/wallet" className="action-card">
              <div className="action-icon">👛</div>
              <h4>Connect Wallet</h4>
              <p>Connect your Ethereum wallet</p>
            </Link>
            <Link to="/wallet" className="action-card">
              <div className="action-icon">💼</div>
              <h4>View Investments</h4>
              <p>Track your investments</p>
            </Link>
          </div>
        </section>

        {/* Recent Activity */}
        <section className="recent-activity">
          <h3>Recent Activity</h3>
          <div className="activity-list">
            {investments.length > 0 ? (
              investments.map((investment, index) => (
                <div key={index} className="activity-item">
                  <div className="activity-info">
                    <h4>{investment.planName}</h4>
                    <p>{investment.amount} {investment.currency}</p>
                  </div>
                  <div className="activity-status">
                    <span className={`status ${investment.status.toLowerCase()}`}>
                      {investment.status}
                    </span>
                  </div>
                </div>
              ))
            ) : (
              <div className="no-activity">
                <p>No recent activity yet. Start by connecting your wallet and making your first investment!</p>
              </div>
            )}
          </div>
        </section>
      </main>

      <style jsx>{`
        .dashboard {
          min-height: 100vh;
          background: linear-gradient(135deg, #0f0c29, #302b63, #24243e);
          color: white;
          position: relative;
          overflow-x: hidden;
        }

        .dashboard::before {
          content: '';
          position: absolute;
          top: 0;
          left: 0;
          width: 100%;
          height: 100%;
          background: radial-gradient(circle at 10% 20%, rgba(0, 212, 255, 0.05) 0%, transparent 20%),
                      radial-gradient(circle at 90% 80%, rgba(0, 212, 255, 0.05) 0%, transparent 20%);
          animation: floatBg 20s infinite linear;
          z-index: -1;
        }

        @keyframes floatBg {
          0% {
            transform: translate(0, 0);
          }
          50% {
            transform: translate(10px, 10px);
          }
          100% {
            transform: translate(0, 0);
          }
        }

        .dashboard-header {
          background: rgba(15, 12, 41, 0.9);
          backdrop-filter: blur(10px);
          padding: 1rem 2rem;
          border-bottom: 1px solid rgba(255, 255, 255, 0.1);
        }

        .header-content {
          max-width: 1200px;
          margin: 0 auto;
          display: flex;
          justify-content: space-between;
          align-items: center;
        }

        .user-info {
          display: flex;
          align-items: center;
          gap: 1rem;
        }

        .logout-btn {
          background: #ff4757;
          color: white;
          border: none;
          padding: 0.5rem 1rem;
          border-radius: 5px;
          cursor: pointer;
          transition: all 0.3s ease;
        }

        .logout-btn:hover {
          background: #ff2e43;
        }

        .dashboard-main {
          max-width: 1200px;
          margin: 0 auto;
          padding: 2rem;
        }

        .wallet-section {
          margin-bottom: 2rem;
        }

        .wallet-card {
          background: rgba(255, 255, 255, 0.05);
          backdrop-filter: blur(10px);
          border-radius: 15px;
          padding: 2rem;
          border: 1px solid rgba(255, 255, 255, 0.1);
          transition: transform 0.3s ease, box-shadow 0.3s ease;
        }

        .animated-card {
          animation: slideInUp 0.6s ease forwards;
          opacity: 0;
          transform: translateY(20px);
        }

        .animated-card:nth-child(1) { animation-delay: 0.1s; }
        .animated-card:nth-child(2) { animation-delay: 0.2s; }
        .animated-card:nth-child(3) { animation-delay: 0.3s; }
        .animated-card:nth-child(4) { animation-delay: 0.4s; }

        @keyframes slideInUp {
          to {
            opacity: 1;
            transform: translateY(0);
          }
        }

        .action-card:hover {
          transform: translateY(-5px);
          box-shadow: 0 10px 30px rgba(0, 212, 255, 0.2);
        }

        .wallet-card h3 {
          margin-bottom: 1rem;
          color: #00d4ff;
        }

        .wallet-details {
          display: grid;
          gap: 0.5rem;
        }

        .no-wallet {
          text-align: center;
          padding: 2rem;
        }

        .connect-wallet-btn {
          display: inline-block;
          margin-top: 1rem;
          background: #00d4ff;
          color: #0f0c29;
          padding: 0.75rem 1.5rem;
          border-radius: 10px;
          text-decoration: none;
          font-weight: 600;
          transition: all 0.3s ease;
        }

        .connect-wallet-btn:hover {
          background: #00b8e6;
          transform: translateY(-2px);
        }

        .quick-actions {
          margin-bottom: 2rem;
        }

        .quick-actions h3 {
          margin-bottom: 1rem;
          color: #00d4ff;
        }

        .actions-grid {
          display: grid;
          grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
          gap: 1.5rem;
        }

        .action-card {
          background: rgba(255, 255, 255, 0.05);
          border-radius: 10px;
          padding: 1.5rem;
          text-decoration: none;
          color: white;
          transition: all 0.3s ease;
          border: 1px solid rgba(255, 255, 255, 0.1);
        }

        .action-card:hover {
          transform: translateY(-5px);
          background: rgba(255, 255, 255, 0.1);
          border-color: rgba(0, 212, 255, 0.3);
        }

        .action-icon {
          font-size: 2rem;
          margin-bottom: 1rem;
        }

        .action-card h4 {
          margin-bottom: 0.5rem;
          color: #00d4ff;
        }

        .recent-activity h3 {
          margin-bottom: 1rem;
          color: #00d4ff;
        }

        .activity-list {
          background: rgba(255, 255, 255, 0.05);
          border-radius: 10px;
          padding: 1rem;
          border: 1px solid rgba(255, 255, 255, 0.1);
        }

        .activity-item {
          display: flex;
          justify-content: space-between;
          align-items: center;
          padding: 1rem;
          border-bottom: 1px solid rgba(255, 255, 255, 0.1);
        }

        .activity-item:last-child {
          border-bottom: none;
        }

        .status {
          padding: 0.25rem 0.75rem;
          border-radius: 15px;
          font-size: 0.8rem;
          font-weight: 600;
        }

        .status.active {
          background: rgba(46, 204, 113, 0.2);
          color: #2ecc71;
        }

        .status.completed {
          background: rgba(52, 152, 219, 0.2);
          color: #3498db;
        }

        .no-activity {
          text-align: center;
          padding: 2rem;
          color: #ccc;
        }

        .loading {
          display: flex;
          align-items: center;
          justify-content: center;
          height: 100vh;
          color: white;
          font-size: 1.2rem;
        }

        @media (max-width: 768px) {
          .header-content {
            flex-direction: column;
            gap: 1rem;
            text-align: center;
          }

          .actions-grid {
            grid-template-columns: 1fr;
          }
        }
      `}</style>
    </div>
  );
};

export default Dashboard;