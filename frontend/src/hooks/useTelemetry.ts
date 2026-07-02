import { useEffect, useState } from "react";
import client from "../services/websocket";
import type { Telemetry } from "../types/Telemetry";

export function useTelemetry() {
    const [telemetry, setTelemetry] = useState<Record<string, Telemetry>>({});

    useEffect(() => {

        client.onConnect = () => {

            console.log("Connected to WebSocket");

            client.subscribe("/topic/telemetry", (message) => {

                const data: Record<string, Telemetry> = JSON.parse(message.body);

                setTelemetry(data);
            });
        };

        client.activate();

        return () => {
            client.deactivate();
        };

    }, []);

    return telemetry;
}