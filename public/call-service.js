import { apiClient } from "./api.js";

export const callService = {
  async getCallById(id) {
    return apiClient.get("/get-call-by-id", { id });
  },

  async getAllCalls() {
    return apiClient.get("/get-all-calls");
  },

  async getCallsByStatuses(statusIds) {
    return apiClient.get("/get-calls-by-statuses", {
      statusIds: statusIds.join(","),
    });
  },

  async getCallsByPeriodAndStatuses(startDate, endDate, statusIds) {
    return apiClient.get("/get-calls-by-period-and-statuses", {
      startDate: startDate.toISOString().split("T")[0],
      endDate: endDate.toISOString().split("T")[0],
      statusIds: statusIds.join(","),
    });
  },

  async getCallsByManagers(managerIds) {
    return apiClient.get("/get-calls-by-managers", {
      managerIds: managerIds.join(","),
    });
  },

  async getCallsByPeriod(startDate, endDate) {
    return apiClient.get("/get-calls-by-period", {
      startDate: startDate.toISOString().split("T")[0],
      endDate: endDate.toISOString().split("T")[0],
    });
  },

  async getCallsByManagersAndPeriod(managerIds, startDate, endDate) {
    return apiClient.get("/getCallsByManagersAndPeriod", {
      managerIds: managerIds.join(","),
      startDate: startDate.toISOString().split("T")[0],
      endDate: endDate.toISOString().split("T")[0],
    });
  },

  async getCallsByManagersAndPeriodAndStatuses(
    managerIds,
    startDate,
    endDate,
    statusIds
  ) {
    return apiClient.get("/getCallsByManagersAndPeriodAndStatuses", {
      managerIds: managerIds.join(","),
      startDate: startDate.toISOString().split("T")[0],
      endDate: endDate.toISOString().split("T")[0],
      statusIds: statusIds.join(","),
    });
  },

  async addCall(dto) {
    return apiClient.post("/add-call", dto);
  },
};
