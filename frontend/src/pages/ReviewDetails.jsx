import React from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import { motion } from 'framer-motion';
import { ArrowLeft, ShieldAlert, CheckCircle, Target } from 'lucide-react';

const ReviewDetails = () => {
  const { state: review } = useLocation();
  const navigate = useNavigate();

  if (!review) {
    return (
      <div className="flex justify-center items-center h-screen">
        <p>Review not found. <button onClick={() => navigate('/dashboard')} className="text-primary underline">Go back</button></p>
      </div>
    );
  }

  return (
    <div className="min-h-screen p-6 max-w-5xl mx-auto space-y-6">
      <button 
        onClick={() => navigate('/dashboard')}
        className="flex items-center text-gray-400 hover:text-white transition"
      >
        <ArrowLeft size={20} className="mr-2" /> Back to Dashboard
      </button>

      <motion.div 
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        className="glass-panel p-8"
      >
        <h1 className="text-2xl font-bold mb-2 break-all">{review.repositoryUrl}</h1>
        <p className="text-sm text-gray-400 mb-8">Analyzed on: {new Date(review.createdAt).toLocaleString()}</p>

        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
          <div className="glass-panel p-4 flex flex-col items-center bg-surface/50 border-secondary">
            <Target className="text-secondary mb-2" size={32} />
            <span className="text-xl font-bold text-secondary">{review.complexityScore}/100</span>
            <span className="text-sm text-gray-400">Complexity Score</span>
          </div>
          <div className="glass-panel p-4 flex flex-col items-center bg-surface/50 border-danger">
            <ShieldAlert className="text-danger mb-2" size={32} />
            <span className="text-xl font-bold text-danger">Alerts Found</span>
            <span className="text-sm text-gray-400">Security Check</span>
          </div>
          <div className="glass-panel p-4 flex flex-col items-center bg-surface/50 border-primary">
            <CheckCircle className="text-primary mb-2" size={32} />
            <span className="text-xl font-bold text-primary">Completed</span>
            <span className="text-sm text-gray-400">Status</span>
          </div>
        </div>

        <div className="space-y-6">
          <section>
            <h2 className="text-xl font-semibold mb-3 text-primary border-b border-gray-700 pb-2">Analysis Results</h2>
            <div className="bg-background/50 p-4 rounded-lg whitespace-pre-wrap font-mono text-sm leading-relaxed">
              {review.analysisResult}
            </div>
          </section>

          <section>
            <h2 className="text-xl font-semibold mb-3 text-danger border-b border-gray-700 pb-2">Security Alerts</h2>
            <div className="bg-background/50 p-4 rounded-lg whitespace-pre-wrap font-mono text-sm leading-relaxed text-red-200">
              {review.securityAlerts}
            </div>
          </section>
        </div>
      </motion.div>
    </div>
  );
};

export default ReviewDetails;
