import { useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { login } from "../services/authService";
import { Link } from "react-router-dom";

function LoginPage() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    email: "",
    password: "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const response = await login(formData);

      localStorage.setItem("token", response.data.token);

      alert("Login Successful!");

      navigate("/");
    } catch (error) {
      alert(error.response?.data?.message || "Login Failed");
    }
  };

  return (
      <>
          <Navbar />

          <div
              className="container-fluid d-flex justify-content-center align-items-center"
              style={{
                  minHeight: "calc(100vh - 80px)",
                  background:
                      "linear-gradient(135deg,#eef5ff,#dcecff)"
              }}
          >

              <div
                  className="card border-0 shadow-lg"
                  style={{
                      width: "100%",
                      maxWidth: "650px",
                      borderRadius: "18px"
                  }}
              >

                  <div className="card-body p-5 px-5 py-5">

                      <h1
                          className="text-center fw-bold text-primary mb-2"
                          style={{ fontSize: "2.4rem" }}
                      >
                          Welcome Back 👋
                      </h1>

                      <p
                          className="text-center text-muted mb-5"
                          style={{ fontSize: "1.1rem" }}
                      >
                          Login to continue to <strong>SahayAI</strong>
                      </p>

                      <form onSubmit={handleSubmit}>

                          <div className="mb-4">

                              <label
                                  className="form-label fw-semibold"
                                  style={{ fontSize: "1.05rem" }}
                              >
                                  Email
                              </label>

                              <input
                                  type="email"
                                  name="email"
                                  className="form-control form-control-lg"
                                  placeholder="Enter your email"
                                  value={formData.email}
                                  onChange={handleChange}
                                  required
                              />

                          </div>

                          <div className="mb-4">

                              <label
                                  className="form-label fw-semibold"
                                  style={{ fontSize: "1.05rem" }}
                              >
                                  Password
                              </label>

                              <input
                                  type="password"
                                  name="password"
                                  className="form-control form-control-lg"
                                  placeholder="Enter your password"
                                  value={formData.password}
                                  onChange={handleChange}
                                  required
                              />

                          </div>

                          <button
                              type="submit"
                              className="btn btn-primary btn-lg w-100 fw-bold"
                              style={{
                                  height: "55px",
                                  fontSize: "1.1rem"
                              }}
                          >
                              Login
                          </button>

                          <p
                              className="text-center mt-4"
                              style={{ fontSize: "1rem" }}
                          >
                              Don't have an account?{" "}
                              <Link
                                  to="/register"
                                  className="fw-bold text-decoration-none"
                              >
                                  Register
                              </Link>
                          </p>

                      </form>

                  </div>

              </div>

          </div>
      </>
  );

}

export default LoginPage;