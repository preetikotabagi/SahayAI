import Navbar from "../components/Navbar";
import "./homePage.css";
import { Link } from "react-router-dom";

function HomePage() {
  return (
    <>
      <Navbar />

      <section className="hero-section">

        <div className="hero-overlay"></div>

        <div className="hero-content container">

          <div className="row align-items-center">

            <div className="col-lg-6 hero-left">

              <span className="hero-badge">
                🚀 AI Powered Government Assistant
              </span>

              <h1 className="hero-title">
                Find the Perfect
                <br />
                Government Scheme
                <br />
                in Seconds
              </h1>

              <p className="hero-subtitle">
                SahayAI uses Artificial Intelligence to instantly analyze
                your profile and recommend the most suitable Central and
                State Government schemes with official application links.
              </p>

              <Link to="/profile" className="hero-btn">
                   Find My Schemes
              </Link>

              <div className="hero-features">

                <div className="feature">
                  🧠 AI Recommendations
                </div>

                <div className="feature">
                  🏛 Official Government Schemes
                </div>

                <div className="feature">
                  ⚡ Instant Eligibility Check
                </div>

              </div>

            </div>

            <div className="col-lg-6 hero-right">

              <div className="hero-art">

                <div className="blob blob1"></div>

                <div className="blob blob2"></div>

                <div className="blob blob3"></div>

                <div className="glass-circle"></div>

                <div className="glass-square"></div>

                <div className="glass-square second"></div>

            </div>

            </div>

          </div>

        </div>

      </section>

    </>
  );
}

export default HomePage;