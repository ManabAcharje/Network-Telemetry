const BASE_URL = "http://localhost:8080";

export async function getDevices() {
    const response = await fetch(`${BASE_URL}/api/devices`);

    if (!response.ok) {
        throw new Error("Failed to fetch devices");
    }

    return response.json();
}