import React, { useState, useEffect } from 'react';
import axios from 'axios';
import Web3 from 'web3';

const WalletConnection = () => {
  const [walletInfo, setWalletInfo] = useState(null);
  const [isConnecting, setIsConnecting] = useState(false);
  const [walletAddress, setWalletAddress] = useState('');
  const [error, setError] = useState('');
  const [web3, setWeb3] = useState(null);

  useEffect(() => {
    // Check if Metamask is installed
    if (window.ethereum) {
      const web3Instance = new Web3(window.ethereum);
      setWeb3(web3Instance);
    }

    fetchWalletInfo();
  }, []);

  const fetchWalletInfo = async () => {
    try {
      const response = await axios.get('http://localhost:8080/api/wallet/info');
      setWalletInfo(response.data);
      setWalletAddress(response.data.walletAddress || '');
    } catch (error) {
      if (error.response?.status !== 400) { // 400 means no wallet connected, which is okay
        console.error('Error fetching wallet info:', error);
      }
    }
  };

  const connectToMetamask = async () => {
    if (!web3) {
      setError('Please install MetaMask to connect your wallet');
      return;
    }

    try {
      setIsConnecting(true);
      setError('');

      // Request account access
      const accounts = await window.ethereum.request({
        method: 'eth_requestAccounts'
      });

      const address = accounts[0];
      setWalletAddress(address);

      // Connect to backend
      await axios.post('http://localhost:8080/api/wallet/connect', {
        walletAddress: address
      });

      // Fetch updated wallet info
      fetchWalletInfo();
    } catch (error) {
      setError(error.message || 'Error connecting wallet');
    } finally {
      setIsConnecting(false);
    }
  };

  const handleManualConnect = async (e) => {
    e.preventDefault();
    
    if (!walletAddress) {
      setError('Please enter a wallet address');
      return;
    }

    try {
      setIsConnecting(true);
      setError('');

      await axios.post('http://localhost:8080/api/wallet/connect', {
        walletAddress
      });

      fetchWalletInfo();
    } catch (error) {
      setError(error.response?.data?.error || 'Error connecting wallet');
    } finally {
      setIsConnecting(false);
    }
  };

  return (
    <div className="wallet-connection">
      {/* Header */}
      <header className="wallet-header">
        <div className="header-content">
          <h1>Wallet Connection</h1>
          <p>Connect your Ethereum wallet to start investing</p>
        </div>
      </header>

      {/* Main Content */}
      <main className="wallet-main">
        <div className="wallet-container">
          {/* Wallet Status */}
          <div className="wallet-status animated-card">
            <h2>Wallet Status</h2>
            {walletInfo ? (
              <div className="status-card">
                <div className="status-item">
                  <strong>Address:</strong>
                  <span className="address">{walletInfo.walletAddress}</span>
                </div>
                <div className="status-item">
                  <strong>Balance:</strong>
                  <span>{walletInfo.balance} ETH</span>
                </div>
                <div className="status-item">
                  <strong>Status:</strong>
                  <span className={walletInfo.isVerified ? 'verified' : 'not-verified'}>
                    {walletInfo.isVerified ? 'Verified' : 'Not Connected'}
                  </span>
                </div>
              </div>
            ) : (
              <div className="no-wallet">
                <p>No wallet connected yet.</p>
              </div>
            )}
          </div>

          {/* Connect Options */}
          <div className="connect-options animated-card">
            <h2>Connect Wallet</h2>
            
            {/* MetaMask Connect */}
            <div className="connect-option">
              <h3>Connect with MetaMask</h3>
              <button 
                className="metamask-btn"
                onClick={connectToMetamask}
                disabled={isConnecting}
              >
                {isConnecting ? 'Connecting...' : 'Connect to MetaMask'}
              </button>
              <p className="metamask-desc">
                Connect directly to your MetaMask wallet for the best experience.
              </p>
            </div>

            {/* Manual Connect */}
            <div className="connect-option">
              <h3>Connect Manually</h3>
              <form onSubmit={handleManualConnect} className="manual-connect-form">
                <input
                  type="text"
                  value={walletAddress}
                  onChange={(e) => setWalletAddress(e.target.value)}
                  placeholder="Enter Ethereum wallet address"
                  className="wallet-input"
                />
                <button 
                  type="submit"
                  className="connect-btn"
                  disabled={isConnecting}
                >
                  {isConnecting ? 'Connecting...' : 'Connect Wallet'}
                </button>
              </form>
              <p className="manual-desc">
                Enter your wallet address manually if you're using a different wallet.
              </p>
            </div>
          </div>

          {/* Wallet Information */}
          <div className="wallet-info animated-card">
            <h2>About Wallet Connection</h2>
            <div className="info-content">
              <p>
                Connecting your wallet allows you to invest in our blockchain investment plans
                and manage your investments securely.
              </p>
              <ul>
                <li>Secure connection to your Ethereum wallet</li>
                <li>Real-time balance tracking</li>
                <li>Direct investment processing</li>
                <li>Complete control over your funds</li>
              </ul>
              <p>
                Your wallet remains under your control at all times. We only access public
                information to verify your balance and process investments.
              </p>
            </div>
          </div>
        </div>

        {error && (
          <div className="error-banner">
            {error}
          </div>
        )}
      </main>

      <style jsx>{`
        .wallet-connection {
          min-height: 100vh;
          background: linear-gradient(135deg, #0f0c29, #302b63, #24243e);
          color: white;
          position: relative;
          overflow-x: hidden;
        }

        .wallet-connection::before {
          content: '';
          position: absolute;
          top: 0;
          left: 0;
          width: 100%;
          height: 100%;
          background: radial-gradient(circle at 30% 30%, rgba(0, 212, 255, 0.05) 0%, transparent 25%),
                      radial-gradient(circle at 70% 70%, rgba(0, 212, 255, 0.05) 0%, transparent 25%);
          animation: floatBg 30s infinite linear;
          z-index: -1;
        }

        @keyframes floatBg {
          0% {
            transform: translate(0, 0);
          }
          25% {
            transform: translate(10px, 10px);
          }
          50% {
            transform: translate(0, 0);
          }
          75% {
            transform: translate(-10px, -10px);
          }
          100% {
            transform: translate(0, 0);
          }
        }

        .wallet-header {
          background: rgba(15, 12, 41, 0.9);
          backdrop-filter: blur(10px);
          padding: 2rem 0;
          text-align: center;
        }

        .header-content h1 {
          font-size: 2.5rem;
          margin-bottom: 1rem;
          color: #00d4ff;
        }

        .wallet-main {
          max-width: 1200px;
          margin: 0 auto;
          padding: 2rem;
        }

        .wallet-container {
          display: grid;
          grid-template-columns: 1fr 1fr;
          gap: 2rem;
        }

        .wallet-status {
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

        @keyframes slideInUp {
          to {
            opacity: 1;
            transform: translateY(0);
          }
        }

        .wallet-status:hover,
        .connect-options:hover,
        .wallet-info:hover {
          transform: translateY(-5px);
          box-shadow: 0 10px 30px rgba(0, 212, 255, 0.2);
        }

        .status-card {
          margin-top: 1rem;
        }

        .status-item {
          display: flex;
          justify-content: space-between;
          padding: 0.75rem 0;
          border-bottom: 1px solid rgba(255, 255, 255, 0.1);
        }

        .status-item:last-child {
          border-bottom: none;
        }

        .address {
          font-family: monospace;
          font-size: 0.8rem;
          word-break: break-all;
        }

        .verified {
          color: #2ecc71;
        }

        .not-verified {
          color: #ff6b6b;
        }

        .connect-options {
          background: rgba(255, 255, 255, 0.05);
          backdrop-filter: blur(10px);
          border-radius: 15px;
          padding: 2rem;
          border: 1px solid rgba(255, 255, 255, 0.1);
        }

        .connect-option {
          margin-bottom: 2rem;
        }

        .connect-option:last-child {
          margin-bottom: 0;
        }

        .connect-option h3 {
          margin-bottom: 1rem;
          color: #00d4ff;
        }

        .metamask-btn, .connect-btn {
          width: 100%;
          padding: 1rem;
          background: #00d4ff;
          color: #0f0c29;
          border: none;
          border-radius: 10px;
          font-size: 1.1rem;
          font-weight: 600;
          cursor: pointer;
          transition: all 0.3s ease;
        }

        .metamask-btn:hover:not(:disabled), 
        .connect-btn:hover:not(:disabled) {
          background: #00b8e6;
          transform: translateY(-2px);
        }

        .metamask-btn:disabled, 
        .connect-btn:disabled {
          opacity: 0.6;
          cursor: not-allowed;
        }

        .metamask-desc, .manual-desc {
          margin-top: 0.5rem;
          color: #ccc;
          font-size: 0.9rem;
        }

        .wallet-input {
          width: 100%;
          padding: 1rem;
          border: 1px solid rgba(255, 255, 255, 0.2);
          border-radius: 10px;
          background: rgba(0, 0, 0, 0.2);
          color: white;
          font-size: 1rem;
          margin-bottom: 1rem;
        }

        .wallet-input:focus {
          outline: none;
          border-color: #00d4ff;
        }

        .wallet-info {
          background: rgba(255, 255, 255, 0.05);
          backdrop-filter: blur(10px);
          border-radius: 15px;
          padding: 2rem;
          border: 1px solid rgba(255, 255, 255, 0.1);
          grid-column: 1 / -1;
        }

        .info-content {
          margin-top: 1rem;
        }

        .info-content ul {
          margin: 1rem 0;
          padding-left: 1.5rem;
        }

        .info-content li {
          margin-bottom: 0.5rem;
          line-height: 1.5;
        }

        .error-banner {
          background: rgba(255, 71, 87, 0.2);
          border: 1px solid #ff4757;
          border-radius: 10px;
          padding: 1rem;
          margin-top: 1rem;
          color: #ff4757;
          text-align: center;
        }

        @media (max-width: 768px) {
          .wallet-header h1 {
            font-size: 2rem;
          }
          
          .wallet-container {
            grid-template-columns: 1fr;
          }
        }
      `}</style>
    </div>
  );
};

export default WalletConnection;