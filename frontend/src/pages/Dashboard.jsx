import React, { useState, useEffect, useContext } from 'react';
import { AuthContext } from '../context/AuthContext';
import api from '../api/axiosConfig';
import { useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';
import { motion } from 'framer-motion';
import { LogOut, Github, Activity, Shield, Code, Clock } from 'lucide-react';

const Dashboard = () => {
  const { user, logout } = useContext(AuthContext);
  const [repoUrl, setRepoUrl] = useState('');
  const [loading, setLoading] = useState(false);
  const [history, setHistory] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    fetchHistory();
  }, []);

  const fetchHistory = async () => {
    try {
      const res = await api.get('/reviews/history');
      setHistory(res.data);
    } catch (err) {
      toast.error('Failed to fetch history');
    }
  };

  const handleAnalyze = async (e) => {
    e.preventDefault();
    if (!repoUrl) return;
    setLoading(true);
    try {
      const res = await api.post('/reviews/analyze', { repositoryUrl: repoUrl });
      toast.success('Analysis complete!');
      setHistory([res.data, ...history]);
    } catch (err) {
      toast.error('Analysis failed');
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    logout();
    navigate('/');
  };

  return (
    <div className="min-h-screen p-6">
      <div className="max-w-6xl mx-auto space-y-8">
        
        {/* Header */}
        <header className="flex justify-between items-center glass-panel p-4">
          <div className="flex items-center space-x-2 text-primary">
            <Code size={32} />
            <h1 className="text-2xl font-bold">CodeReview AI</h1>
          </div>
          <div className="flex items-center space-x-4">
            <span className="text-gray-300">Welcome, {user?.username}</span>
            <button onClick={handleLogout} className="text-danger hover:text-red-400 flex items-center">
              <LogOut size={20} className="mr-1" /> Logout
            </button>
          </div>
        </header>

        {/* Analyze Section */}
        <motion.div 
          initial={{ opacity: 0, y: 20 }}
          animate={{ opacity: 1, y: 0 }}
          className="glass-panel p-6"
        >
          <h2 className="text-xl font-semibold mb-4 flex items-center">
            <Github className="mr-2" /> Analyze Repository
          </h2>
          <form onSubmit={handleAnalyze} className="flex space-x-4">
            <input 
              type="url"
              placeholder="https://github.com/username/repo"
              value={repoUrl}
              onChange={(e) => setRepoUrl(e.target.value)}
              className="flex-1 bg-background border border-gray-600 rounded-lg py-3 px-4 focus:outline-none focus:border-primary transition"
              required
            />
            <button 
              type="submit" 
              disabled={loading}
              className="bg-primary hover:bg-blue-600 disabled:opacity-50 text-white font-bold py-3 px-6 rounded-lg transition"
            >
              {loading ? 'Analyzing...' : 'Analyze Code'}
            </button>
          </form>
        </motion.div>

        {/* History Section */}
        <div className="space-y-4">
          <h2 className="text-xl font-semibold flex items-center">
            <Clock className="mr-2" /> Recent Reviews
          </h2>
          {history.length === 0 ? (
            <div className="glass-panel p-8 text-center text-gray-400">
              No reviews yet. Submit a repository to get started.
            </div>
          ) : (
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {history.map((review, idx) => (
                <motion.div 
                  key={review.id}
                  initial={{ opacity: 0, scale: 0.95 }}
                  animate={{ opacity: 1, scale: 1 }}
                  transition={{ delay: idx * 0.1 }}
                  className="glass-panel p-6 hover:border-primary transition cursor-pointer"
                  onClick={() => navigate(`/review/${review.id}`, { state: review })}
                >
                  <h3 className="font-bold text-lg truncate mb-2" title={review.repositoryUrl}>
                    {review.repositoryUrl}
                  </h3>
                  <div className="flex space-x-4 mt-4">
                    <div className="flex items-center text-secondary">
                      <Activity size={18} className="mr-1"/> 
                      <span>Score: {review.complexityScore}</span>
                    </div>
                    <div className="flex items-center text-yellow-500">
                      <Shield size={18} className="mr-1"/> 
                      <span>Alerts</span>
                    </div>
                  </div>
                  <div className="text-xs text-gray-500 mt-4">
                    {new Date(review.createdAt).toLocaleString()}
                  </div>
                </motion.div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
