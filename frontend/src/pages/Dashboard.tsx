import { useTelemetry } from "../hooks/useTelemetry";

export default function Dashboard() {

    const telemetry = useTelemetry();

    return (
        <div style={{ padding: "20px" }}>
            <h1>Network Telemetry Dashboard</h1>

            <pre>
                {JSON.stringify(telemetry, null, 2)}
            </pre>
        </div>
    );
}