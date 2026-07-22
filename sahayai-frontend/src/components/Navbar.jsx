import { Link, useNavigate } from "react-router-dom";
import "./Navbar.css";

function Navbar() {
    const navigate = useNavigate();

    const token = localStorage.getItem("token");

    const handleLogout = () => {
        localStorage.removeItem("token");
        navigate("/login");
    };

    return (
        <nav className="custom-navbar">

            <div className="nav-container">

                <Link to="/" className="logo">

                    <span>SahayAI</span>

                </Link>

                <div className="nav-buttons">

                    {!token ? (
                        <>
                            <Link to="/login" className="nav-btn secondary">
                                Login
                            </Link>

                            <Link to="/register" className="nav-btn primary">
                                Register
                            </Link>
                        </>
                    ) : (
                        <>
                            <Link to="/profile" className="nav-btn secondary">
                                Profile
                            </Link>

                            <button
                                className="nav-btn danger"
                                onClick={handleLogout}
                            >
                                Logout
                            </button>
                        </>
                    )}

                </div>

            </div>

        </nav>
    );
}

export default Navbar;