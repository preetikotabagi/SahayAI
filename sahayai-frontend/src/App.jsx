import { BrowserRouter, Routes, Route } from "react-router-dom";
import ProtectedRoute from "./components/ProtectedRoute";

import HomePage from "./pages/HomePage";
import LoginPage from "./pages/LoginPage";
import RegisterPage from "./pages/RegisterPage";

import ProfilePage from "./pages/ProfilePage";
import RecommendationsPage from "./pages/RecommendationsPage";
import FavoritesPage from "./pages/FavoritesPage";
import ApplicationsPage from "./pages/ApplicationsPage";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<HomePage />} />
        <Route path="/login" element={<LoginPage />} />
        <Route path="/register" element={<RegisterPage />} />
        <Route
            path="/profile"
            element={
                <ProtectedRoute>
                    <ProfilePage />
                </ProtectedRoute>
            }
        />

        <Route
            path="/recommendations"
            element={
                <ProtectedRoute>
                    <RecommendationsPage />
                </ProtectedRoute>
            }
        />

        <Route
            path="/favorites"
            element={
                <ProtectedRoute>
                    <FavoritesPage />
                </ProtectedRoute>
            }
        />

        <Route
            path="/applications"
            element={
                <ProtectedRoute>
                    <ApplicationsPage />
                </ProtectedRoute>
            }
        />
      </Routes>
    </BrowserRouter>
  );
}

export default App;