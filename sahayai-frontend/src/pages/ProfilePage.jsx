import { useEffect, useState } from "react";
import { getProfile, createProfile } from "../services/profileService";
import "./profile.css";

function ProfilePage() {

    const [profile, setProfile] = useState(null);
    const [profileExists, setProfileExists] = useState(false);

    useEffect(() => {
        loadProfile();
    }, []);

    const [formData, setFormData] = useState({
        age: "",
        gender: "",
        occupation: "",
        annualIncome: "",
        category: "",

        educationLevel: "",
        student: "",
        farmer: "",
        disability: "",
        maritalStatus: "",
        employmentStatus: "",
        familySize: "",
        minorityStatus: "",
        exServiceman: "",
        bplFamily: "",
        rationCardType: "",
        landHolding: "",
        nationality: "",
    });

    const handleChange = (e) => {
        const { name, value } = e.target;

        setFormData((prev) => ({
            ...prev,
            [name]: value
        }));
    };

    const handleSave = async () => {
        try {
            await createProfile(formData);

            alert("Profile created successfully!");

            loadProfile();

        } catch (error) {
            console.log(JSON.stringify(error.response.data, null, 2));
            alert("Failed to create profile.");
        }
    };

    const loadProfile = async () => {
        try {
            const response = await getProfile();

            setProfile(response.data);
            setProfileExists(true);

        } catch (error) {

            if (error.response?.data === "Profile not found") {
                console.log("No profile exists for this user.");

                setProfile({
                    fullName: "",
                    email: "",
                    phone: "",
                    state: "",
                    district: ""
                });

                setProfileExists(false);

            } else {
                console.error(error);
            }
        }
    };

    if (!profile) {
        return (
            <div className="container mt-5">
                <h4>Loading...</h4>
            </div>
        );
    }

    return (
        <div className="container mt-5">

            <h2>My Profile</h2>

            <hr />

            <div className="mb-3">
                <label className="form-label">Full Name</label>
                <input
                    className="form-control"
                    value={profile.fullName}
                    readOnly
                />
            </div>

            <div className="mb-3">
                <label className="form-label">Email</label>
                <input
                    className="form-control"
                    value={profile.email}
                    readOnly
                />
            </div>

            <div className="mb-3">
                <label className="form-label">Phone</label>
                <input
                    className="form-control"
                    value={profile.phone}
                    readOnly
                />
            </div>

            <div className="mb-3">
                <label className="form-label">State</label>
                <input
                    className="form-control"
                    value={profile.state}
                    readOnly
                />
            </div>

            <div className="mb-3">
                <label className="form-label">District</label>
                <input
                    className="form-control"
                    value={profile.district}
                    readOnly
                />
            </div>

            {!profileExists && (
                <div className="alert alert-warning">
                    Please complete your profile to receive personalized government scheme recommendations.
                </div>
            )}

            <hr />

                <h4 className="mt-4 mb-3">Basic Eligibility</h4>

                <div className="mb-3">
                    <label className="form-label">Age</label>
                    <input
                        type="number"
                        className="form-control"
                        name="age"
                        value={formData.age}
                        onChange={handleChange}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Gender</label>
                    <select
                        className="form-select"
                        name="gender"
                        value={formData.gender}
                        onChange={handleChange}
                    >
                        <option value="">Select Gender</option>
                        <option value="MALE">Male</option>
                        <option value="FEMALE">Female</option>
                        <option value="OTHER">Other</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Occupation</label>

                    <select
                        className="form-select"
                        name="occupation"
                        value={formData.occupation}
                        onChange={handleChange}
                    >
                        <option value="">Select Occupation</option>
                        <option value="STUDENT">Student</option>
                        <option value="FARMER">Farmer</option>
                        <option value="EMPLOYEE">Employee</option>
                        <option value="BUSINESS">Business</option>
                        <option value="LABOURER">Labourer</option>
                        <option value="SELF_EMPLOYED">Self Employed</option>
                        <option value="UNEMPLOYED">Unemployed</option>
                        <option value="OTHER">Other</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Annual Income</label>
                    <input
                        type="number"
                        className="form-control"
                        name="annualIncome"
                        value={formData.annualIncome}
                        onChange={handleChange}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Category</label>
                    <select
                        className="form-select"
                        name="category"
                        value={formData.category}
                        onChange={handleChange}
                    >
                        <option value="">Select Category</option>
                        <option value="GENERAL">General</option>
                        <option value="OBC">OBC</option>
                        <option value="SC">SC</option>
                        <option value="ST">ST</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Education Level</label>

                    <select
                        className="form-select"
                        name="educationLevel"
                        value={formData.educationLevel}
                        onChange={handleChange}
                    >
                        <option value="">Select Education Level</option>
                        <option value="SCHOOL">School</option>
                        <option value="PUC">PUC / 12th</option>
                        <option value="DIPLOMA">Diploma</option>
                        <option value="UG">Undergraduate (UG)</option>
                        <option value="PG">Postgraduate (PG)</option>
                        <option value="PHD">PhD</option>
                        <option value="OTHER">Other</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Are you a Student?</label>

                    <select
                        className="form-select"
                        name="student"
                        value={formData.student}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Are you a Farmer?</label>

                    <select
                        className="form-select"
                        name="farmer"
                        value={formData.farmer}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Do you have any Disability?</label>

                    <select
                        className="form-select"
                        name="disability"
                        value={formData.disability}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Marital Status</label>

                    <select
                        className="form-select"
                        name="maritalStatus"
                        value={formData.maritalStatus}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="SINGLE">Single</option>
                        <option value="MARRIED">Married</option>
                        <option value="DIVORCED">Divorced</option>
                        <option value="WIDOW">Widow</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Employment Status</label>

                    <select
                        className="form-select"
                        name="employmentStatus"
                        value={formData.employmentStatus}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="EMPLOYED">Employed</option>
                        <option value="UNEMPLOYED">Unemployed</option>
                        <option value="SELF_EMPLOYED">Self Employed</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Family Size</label>

                    <input
                        type="number"
                        className="form-control"
                        name="familySize"
                        value={formData.familySize}
                        onChange={handleChange}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Minority Status</label>

                    <select
                        className="form-select"
                        name="minorityStatus"
                        value={formData.minorityStatus}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Ex-serviceman</label>

                    <select
                        className="form-select"
                        name="exServiceman"
                        value={formData.exServiceman}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">BPL Family</label>

                    <select
                        className="form-select"
                        name="bplFamily"
                        value={formData.bplFamily}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="true">Yes</option>
                        <option value="false">No</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Ration Card Type</label>

                    <select
                        className="form-select"
                        name="rationCardType"
                        value={formData.rationCardType}
                        onChange={handleChange}
                    >
                        <option value="">Select</option>
                        <option value="APL">APL</option>
                        <option value="BPL">BPL</option>
                        <option value="AAY">AAY</option>
                        <option value="NONE">None</option>
                    </select>
                </div>

                <div className="mb-3">
                    <label className="form-label">Land Holding (in acres)</label>

                    <input
                        type="number"
                        className="form-control"
                        name="landHolding"
                        value={formData.landHolding}
                        onChange={handleChange}
                    />
                </div>

                <div className="mb-3">
                    <label className="form-label">Nationality</label>

                    <input
                        type="text"
                        className="form-control"
                        name="nationality"
                        value={formData.nationality}
                        onChange={handleChange}
                    />
                </div>

                <button
                    className="btn btn-primary mt-3"
                    onClick={handleSave}
                >
                    Save Profile
                </button>

        </div>
    );
}

export default ProfilePage;