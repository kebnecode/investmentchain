import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import axios from 'axios';

const InvestmentPlans = () => {
  const [plans, setPlans] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedPlan, setSelectedPlan] = useState(null);
  const [investmentAmount, setInvestmentAmount] = useState('');
  const [currency, setCurrency] = useState('NAIRA');
  const navigate = useNavigate();

  useEffect(() => {
    fetchInvestmentPlans();
  }, []);

  const fetchInvestmentPlans = async () => {
    try {
      const response = await axios.get('http://localhost:8080/api/plans');
      setPlans(response.data);
    } catch (error) {
      console.error('Error fetching investment plans:', error);
    } finally {
      setLoading(false);
    }
  };

  const handlePlanSelect = (plan) => {
    setSelectedPlan(plan);
    setInvestmentAmount('');
  };

  const handleInvest = async () => {
    if (!selectedPlan || !investmentAmount) {
      alert('Please select a plan and enter an investment amount');
      return;
    }

    try {
      const response = await axios.post('http://localhost:8080/api/investments', {
        planId: selectedPlan.id,
        amount: parseFloat(investmentAmount),
        currencyType: currency
      });
      
      if (response.status === 200) {
        alert('Investment created successfully!');
        // Reset form
        setSelectedPlan(null);
        setInvestmentAmount('');
      } else {
        alert('Error creating investment: ' + response.data.error);
      }
    } catch (error) {
      console.error('Error creating investment:', error);
      alert('Error creating investment: ' + (error.response?.data?.error || error.message));
    }
  };

  if (loading) {
    return (
      <div className="investment-plans">
        <div className="loading">Loading investment plans...</div>
      </div>
    );
  }

  return (
    <div className="investment-plans">
      {/* Header */}
      <header className="investment-header">
        <div className="header-content">
          <h1>Investment Plans</h1>
          <p>Choose from our variety of investment plans tailored to your financial goals</p>
        </div>
      </header>

      {/* Plans Grid */}
      <main className="investment-main">
        <div className="plans-grid">
          {plans.map((plan) => (
            <div 
              key={plan.id} 
              className={`plan-card ${selectedPlan?.id === plan.id ? 'selected' : ''} animated-card`}
              onClick={() => handlePlanSelect(plan)}
            >
              <div className="plan-header">
                <h3>{plan.name}</h3>
                <span className="plan-rate">{plan.interestRate}% APY</span>
              </div>
              
              <div className="plan-body">
                <p className="plan-description">{plan.description}</p>
                
                <div className="plan-details">
                  <div className="detail-item">
                    <strong>Duration:</strong> {plan.durationDays} days
                  </div>
                  <div className="detail-item">
                    <strong>Min Investment:</strong> 
                    <div className="investment-range">
                      <span>{plan.minAmountNaira.toLocaleString()} NGN</span>
                      <span>{plan.minAmountEthereum} ETH</span>
                    </div>
                  </div>
                  <div className="detail-item">
                    <strong>Max Investment:</strong> 
                    <div className="investment-range">
                      <span>{plan.maxAmountNaira.toLocaleString()} NGN</span>
                      <span>{plan.maxAmountEthereum} ETH</span>
                    </div>
                  </div>
                </div>
              </div>
              
              <div className="plan-footer">
                <button className="select-btn">
                  {selectedPlan?.id === plan.id ? 'Selected' : 'Select Plan'}
                </button>
              </div>
            </div>
          ))}
        </div>

        {/* Investment Form */}
        {selectedPlan && (
          <div className="investment-form">
            <h3>Invest in {selectedPlan.name}</h3>
            
            <div className="form-group">
              <label>Select Currency:</label>
              <div className="currency-selector">
                <button
                  className={`currency-btn ${currency === 'NAIRA' ? 'active' : ''}`}
                  onClick={() => setCurrency('NAIRA')}
                >
                  Naira (NGN)
                </button>
                <button
                  className={`currency-btn ${currency === 'ETHEREUM' ? 'active' : ''}`}
                  onClick={() => setCurrency('ETHEREUM')}
                >
                  Ethereum (ETH)
                </button>
              </div>
            </div>

            <div className="form-group">
              <label>Investment Amount:</label>
              <input
                type="number"
                value={investmentAmount}
                onChange={(e) => setInvestmentAmount(e.target.value)}
                placeholder={`Enter amount in ${currency === 'NAIRA' ? 'NGN' : 'ETH'}`}
                className="amount-input"
              />
            </div>

            <div className="investment-summary">
              <div className="summary-item">
                <span>Plan:</span>
                <span>{selectedPlan.name}</span>
              </div>
              <div className="summary-item">
                <span>Interest Rate:</span>
                <span>{selectedPlan.interestRate}%</span>
              </div>
              <div className="summary-item">
                <span>Duration:</span>
                <span>{selectedPlan.durationDays} days</span>
              </div>
              <div className="summary-item total">
                <span>Estimated Return:</span>
                <span>
                  {investmentAmount 
                    ? (parseFloat(investmentAmount) * (1 + selectedPlan.interestRate / 100)).toFixed(2)
                    : '0.00'} {currency === 'NAIRA' ? 'NGN' : 'ETH'}
                </span>
              </div>
            </div>

            <button className="invest-btn" onClick={handleInvest}>
              Invest Now
            </button>
          </div>
        )}
      </main>

      <style jsx>{`
        .investment-plans {
          min-height: 100vh;
          background: linear-gradient(135deg, #0f0c29, #302b63, #24243e);
          color: white;
          position: relative;
          overflow-x: hidden;
        }

        .investment-plans::before {
          content: '';
          position: absolute;
          top: 0;
          left: 0;
          width: 100%;
          height: 100%;
          background: radial-gradient(circle at 20% 80%, rgba(0, 212, 255, 0.05) 0%, transparent 20%),
                      radial-gradient(circle at 80% 20%, rgba(0, 212, 255, 0.05) 0%, transparent 20%);
          animation: floatBg 25s infinite linear;
          z-index: -1;
        }

        @keyframes floatBg {
          0% {
            transform: translate(0, 0);
          }
          50% {
            transform: translate(15px, -15px);
          }
          100% {
            transform: translate(0, 0);
          }
        }

        .investment-header {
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

        .investment-main {
          max-width: 1200px;
          margin: 0 auto;
          padding: 2rem;
          display: grid;
          grid-template-columns: 2fr 1fr;
          gap: 2rem;
        }

        .plans-grid {
          display: grid;
          grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
          gap: 1.5rem;
        }

        .plan-card {
          background: rgba(255, 255, 255, 0.05);
          backdrop-filter: blur(10px);
          border-radius: 15px;
          padding: 1.5rem;
          border: 1px solid rgba(255, 255, 255, 0.1);
          cursor: pointer;
          transition: all 0.3s ease;
          position: relative;
          overflow: hidden;
        }

        .plan-card::before {
          content: '';
          position: absolute;
          top: -50%;
          left: -50%;
          width: 200%;
          height: 200%;
          background: conic-gradient(transparent, rgba(0, 212, 255, 0.2), transparent 30%);
          animation: rotate 6s linear infinite;
          z-index: -1;
        }

        .plan-card:hover {
          transform: translateY(-5px);
          border-color: rgba(0, 212, 255, 0.3);
          box-shadow: 0 10px 30px rgba(0, 212, 255, 0.2);
        }

        .plan-card.selected {
          border-color: #00d4ff;
          background: rgba(0, 212, 255, 0.1);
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

        @keyframes rotate {
          100% {
            transform: rotate(360deg);
          }
        }

        .plan-card:hover {
          transform: translateY(-5px);
          border-color: rgba(0, 212, 255, 0.3);
        }

        .plan-card.selected {
          border-color: #00d4ff;
          background: rgba(0, 212, 255, 0.1);
        }

        .plan-header {
          display: flex;
          justify-content: space-between;
          align-items: center;
          margin-bottom: 1rem;
        }

        .plan-rate {
          background: rgba(46, 204, 113, 0.2);
          color: #2ecc71;
          padding: 0.25rem 0.75rem;
          border-radius: 15px;
          font-weight: 600;
        }

        .plan-body {
          margin-bottom: 1rem;
        }

        .plan-description {
          margin-bottom: 1rem;
          color: #ccc;
          line-height: 1.5;
        }

        .plan-details {
          display: flex;
          flex-direction: column;
          gap: 0.5rem;
        }

        .detail-item {
          display: flex;
          flex-direction: column;
          gap: 0.25rem;
        }

        .investment-range {
          display: flex;
          flex-direction: column;
          gap: 0.25rem;
          font-size: 0.9rem;
          color: #aaa;
        }

        .select-btn {
          width: 100%;
          padding: 0.75rem;
          background: #00d4ff;
          color: #0f0c29;
          border: none;
          border-radius: 8px;
          font-weight: 600;
          cursor: pointer;
          transition: all 0.3s ease;
        }

        .select-btn:hover {
          background: #00b8e6;
        }

        .investment-form {
          background: rgba(255, 255, 255, 0.05);
          backdrop-filter: blur(10px);
          border-radius: 15px;
          padding: 2rem;
          border: 1px solid rgba(255, 255, 255, 0.1);
          height: fit-content;
        }

        .investment-form h3 {
          margin-bottom: 1.5rem;
          color: #00d4ff;
        }

        .form-group {
          margin-bottom: 1.5rem;
        }

        .form-group label {
          display: block;
          margin-bottom: 0.5rem;
          font-weight: 500;
        }

        .currency-selector {
          display: flex;
          gap: 1rem;
        }

        .currency-btn {
          flex: 1;
          padding: 0.75rem;
          border: 1px solid rgba(255, 255, 255, 0.2);
          background: transparent;
          color: white;
          border-radius: 8px;
          cursor: pointer;
          transition: all 0.3s ease;
        }

        .currency-btn.active {
          background: #00d4ff;
          color: #0f0c29;
          border-color: #00d4ff;
        }

        .amount-input {
          width: 100%;
          padding: 0.75rem;
          border: 1px solid rgba(255, 255, 255, 0.2);
          border-radius: 8px;
          background: rgba(0, 0, 0, 0.2);
          color: white;
          font-size: 1rem;
        }

        .amount-input:focus {
          outline: none;
          border-color: #00d4ff;
        }

        .investment-summary {
          background: rgba(0, 0, 0, 0.2);
          border-radius: 10px;
          padding: 1rem;
          margin-bottom: 1.5rem;
        }

        .summary-item {
          display: flex;
          justify-content: space-between;
          padding: 0.5rem 0;
          border-bottom: 1px solid rgba(255, 255, 255, 0.1);
        }

        .summary-item:last-child {
          border-bottom: none;
        }

        .summary-item.total {
          font-weight: 600;
          color: #00d4ff;
        }

        .invest-btn {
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

        .invest-btn:hover {
          background: #00b8e6;
          transform: translateY(-2px);
        }

        .loading {
          display: flex;
          align-items: center;
          justify-content: center;
          height: 100vh;
          color: white;
          font-size: 1.2rem;
        }

        @media (max-width: 992px) {
          .investment-main {
            grid-template-columns: 1fr;
          }
        }

        @media (max-width: 768px) {
          .investment-header h1 {
            font-size: 2rem;
          }
          
          .plans-grid {
            grid-template-columns: 1fr;
          }
          
          .currency-selector {
            flex-direction: column;
          }
        }
      `}</style>
    </div>
  );
};

export default InvestmentPlans;