import { useEffect, useState } from "react";
import { getProfile } from "../services/profileService";
import { getRecommendations } from "../services/recommendationService";

function RecommendationsPage() {

    const [recommendations, setRecommendations] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        loadRecommendations();
    }, []);

    const loadRecommendations = async () => {

        try {

            setLoading(true);

            const profileResponse = await getProfile();

            const profile = profileResponse.data;

            const request = {
                state: profile.state,
                gender: profile.gender,
                category: profile.category,
                occupation: profile.occupation,
                educationLevel: profile.educationLevel,
                annualIncome: profile.annualIncome,
                student: profile.student,
                farmer: profile.farmer,
                disability: profile.disability,
                minority: profile.minority,
                bpl: profile.bpl
            };

            const response = await getRecommendations(request);

            setRecommendations(response.data);

        } catch (err) {
            console.error(err);
            setError("Unable to fetch recommendations.");
        } finally {
            setLoading(false);
        }
    };

    if (loading) {
        return (
            <div
                className="d-flex justify-content-center align-items-center"
                style={{ minHeight: "80vh" }}
            >
                <h2 className="fw-bold text-primary">
                    🤖 Generating AI Recommendations...
                </h2>
            </div>
        );
    }

    if (error) {
        return (
            <div className="container mt-5">
                <div
                    className="alert alert-danger text-center"
                    style={{ fontSize: "1.3rem" }}
                >
                    {error}
                </div>
            </div>
        );
    }

    return (
        <div
            className="container py-5"
            style={{ maxWidth: "1300px" }}
        >

            <div className="d-flex justify-content-between align-items-center mb-5">

                <div>

                    <h1
                        className="fw-bold text-primary mb-2"
                        style={{ fontSize: "3.3rem" }}
                    >
                        🎯 AI Scheme Recommendations
                    </h1>

                    <p
                        className="text-muted"
                        style={{
                            fontSize: "1.45rem"
                        }}
                    >
                        Personalized Government Schemes generated using AI based on your profile.
                    </p>

                </div>

                <button
                    className="btn btn-outline-primary btn-lg px-5 py-3 fw-bold"
                    style={{
                        fontSize: "1.25rem",
                        borderRadius: "12px"
                    }}
                    onClick={() => window.location.href = "/profile"}
                >
                    ← Profile
                </button>

            </div>

            {
                recommendations.length === 0 ? (

                    <div
                        className="alert alert-warning text-center"
                        style={{ fontSize: "1.4rem" }}
                    >
                        No eligible schemes found.
                    </div>

                ) : (

                    recommendations.map((scheme, index) => (

                        <div
                            key={index}
                            className="card border-0 shadow-lg mb-5"
                            style={{
                                borderRadius: "22px"
                            }}
                        >

                            <div
                                className="card-body"
                                style={{
                                    padding: "3rem"
                                }}
                            >

                                <div className="d-flex justify-content-between align-items-center">

                                    <h2
                                        className="fw-bold text-primary"
                                        style={{
                                            fontSize: "2.3rem"
                                        }}
                                    >
                                        {scheme.schemeName}
                                    </h2>

                                    <span
                                        className="badge bg-success px-4 py-3"
                                        style={{
                                            fontSize: "1.2rem",
                                            borderRadius: "25px"
                                        }}
                                    >
                                        ✅ Eligible
                                    </span>

                                </div>

                                <hr />

                                <h4
                                    className="fw-bold mt-4"
                                    style={{
                                        fontSize: "1.7rem"
                                    }}
                                >
                                    ✔ Why you are eligible
                                </h4>

                                <ul
                                    style={{
                                        fontSize: "1.3rem",
                                        lineHeight: "2.1"
                                    }}
                                >
                                    {
                                        scheme.reasons.map((reason, i) => (
                                            <li key={i}>
                                                {reason}
                                            </li>
                                        ))
                                    }
                                </ul>

                                <h4
                                    className="fw-bold text-success mt-4"
                                    style={{
                                        fontSize: "1.7rem"
                                    }}
                                >
                                    🤖 AI Explanation
                                </h4>

                                <div
                                    className="alert alert-success mt-3"
                                    style={{
                                        fontSize: "1.25rem",
                                        lineHeight: "2",
                                        borderRadius: "18px",
                                        padding: "25px"
                                    }}
                                >
                                    {scheme.aiExplanation}
                                </div>

                                <div className="d-flex justify-content-end mt-4">

                                    {
                                        scheme.officialLink && (

                                            <a
                                                href={scheme.officialLink}
                                                target="_blank"
                                                rel="noopener noreferrer"
                                                className="btn btn-primary btn-lg px-5 py-3 fw-bold"
                                                style={{
                                                    fontSize: "1.25rem",
                                                    borderRadius: "12px"
                                                }}
                                            >
                                                🚀 Apply Now
                                            </a>

                                        )
                                    }

                                </div>

                            </div>

                        </div>

                    ))

                )
            }

        </div>
    );
}

export default RecommendationsPage;