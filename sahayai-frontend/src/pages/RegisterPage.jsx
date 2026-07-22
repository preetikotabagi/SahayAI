import { useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { register } from "../services/authService";
import { Link } from "react-router-dom";

function RegisterPage() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    fullName: "",
    email: "",
    password: "",
    phone: "",
    state: "",
    district: "",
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
      await register(formData);

      alert("Registration Successful!");

      navigate("/login");
    } catch (error) {
        console.log(error.response);
        console.log(error.response?.data);

        alert("Registration Failed");
    }
  };

  return (
      <>
          <Navbar />

          <div
              className="container-fluid d-flex justify-content-center align-items-center"
              style={{
                  minHeight: "calc(100vh - 80px)",
                  background: "linear-gradient(135deg,#eef5ff,#dcecff)"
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

                  <div className="card-body" style={{ padding: "3rem" }}>

                      <h1
                          className="text-center fw-bold text-success mb-2"
                          style={{ fontSize: "2.8rem" }}
                      >
                          Create Account 🎉
                      </h1>

                      <p
                          className="text-center text-muted mb-5"
                          style={{ fontSize: "1.3rem" }}
                      >
                          Join <strong>SahayAI</strong> and discover government schemes made for you.
                      </p>

                      <form onSubmit={handleSubmit}>

                          <div className="mb-4">
                              <label className="form-label fw-semibold" style={{ fontSize: "1.05rem" }}>
                                  Full Name
                              </label>

                              <input
                                  type="text"
                                  name="fullName"
                                  className="form-control form-control-lg"
                                  style={{ height: "60px" }}
                                  value={formData.fullName}
                                  onChange={handleChange}
                                  required
                              />
                          </div>

                          <div className="mb-4">
                              <label className="form-label fw-semibold" style={{ fontSize: "1.05rem" }}>
                                  Email
                              </label>

                              <input
                                  type="email"
                                  name="email"
                                  className="form-control form-control-lg"
                                  style={{
                                      height: "65px",
                                      fontSize: "1.15rem"
                                  }}
                                  value={formData.email}
                                  onChange={handleChange}
                                  required
                              />
                          </div>

                          <div className="mb-4">
                              <label className="form-label fw-semibold" style={{ fontSize: "1.2rem", marginBottom: "10px" }}>
                                  Password
                              </label>

                              <input
                                  type="password"
                                  name="password"
                                  className="form-control form-control-lg"
                                  style={{ height: "60px" }}
                                  value={formData.password}
                                  onChange={handleChange}
                                  required
                              />
                          </div>

                          <div className="mb-4">
                              <label className="form-label fw-semibold" style={{ fontSize: "1.2rem", marginBottom: "10px" }}>
                                  Phone
                              </label>

                              <input
                                  type="text"
                                  name="phone"
                                  className="form-control form-control-lg"
                                  style={{ height: "60px" }}
                                  value={formData.phone}
                                  onChange={handleChange}
                                  required
                              />
                          </div>

                          <div className="row">

                              <div className="col-md-6 mb-4">

                                  <label className="form-label fw-semibold" style={{ fontSize: "1.2rem", marginBottom: "10px" }}>
                                      State
                                  </label>

                                  <input
                                      type="text"
                                      name="state"
                                      className="form-control form-control-lg"
                                      style={{ height: "60px" }}
                                      value={formData.state}
                                      onChange={handleChange}
                                      required
                                  />

                              </div>

                              <div className="col-md-6 mb-4">

                                  <label className="form-label fw-semibold" style={{ fontSize: "1.2rem", marginBottom: "10px" }}>
                                      District
                                  </label>

                                  <input
                                      type="text"
                                      name="district"
                                      className="form-control form-control-lg"
                                      style={{ height: "60px" }}
                                      value={formData.district}
                                      onChange={handleChange}
                                      required
                                  />

                              </div>

                          </div>

                          <button
                              type="submit"
                              className="btn btn-success btn-lg w-100 fw-bold"
                              style={{
                                  height: "60px",
                                  fontSize: "1.15rem"
                              }}
                          >
                              Register
                          </button>

                          <p
                              className="text-center mt-4"
                              style={{ fontSize: "1rem" }}
                          >
                              Already have an account?{" "}
                              <Link
                                  to="/login"
                                  className="fw-bold text-decoration-none"
                              >
                                  Login
                              </Link>
                          </p>

                      </form>

                  </div>

              </div>

          </div>
      </>
  );

}

export default RegisterPage;