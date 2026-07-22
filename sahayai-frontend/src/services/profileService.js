import api from "./api";

export const getProfile = () => {
    return api.get("/profile");
};

export const createProfile = (profileData) => {
    return api.post("/profile", profileData);
};

export const updateProfile = (profileData) => {
    return api.put("/profile", profileData);
};