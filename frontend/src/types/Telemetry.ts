export interface Telemetry {
    deviceId: string;
    cpuUsage: number;
    memoryUsage: number;
    throughput: number;
    latency: number;
    packetLoss: number;
    status: string;
    timestamp: number;
}