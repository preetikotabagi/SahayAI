import api from "./api";

export const getRecommendations = (request) => {
    return api.post("/recommendations/filter", request);
};