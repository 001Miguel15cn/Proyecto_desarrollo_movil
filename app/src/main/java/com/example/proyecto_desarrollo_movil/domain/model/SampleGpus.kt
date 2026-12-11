package com.example.proyecto_desarrollo_movil.domain.model

object SampleGpus {
    val list = listOf(
        Gpu(
            gpu = "H100", slug = "h100", vramGb = 80,
            onDemand = OnDemand(1.68, 3.90, 12.29, 31, 18),
            cheapest = Cheapest("Latitude.sh", "80GB", 1.68, "https://www.latitude.sh/pricing"),
            lastChecked = "2026-11-19"
        ),
        Gpu(
            gpu = "A100", slug = "a100", vramGb = 80,
            onDemand = OnDemand(0.95, 1.89, 5.40, 28, 15),
            cheapest = Cheapest("Proveedor ejemplo", "80GB", 0.95, "https://example.com"),
            lastChecked = "2026-11-19"
        ),
        Gpu(
            gpu = "RTX 4090", slug = "rtx-4090", vramGb = 24,
            onDemand = OnDemand(0.34, 0.55, 1.10, 22, 12),
            cheapest = Cheapest("Proveedor ejemplo", "24GB", 0.34, "https://example.com"),
            lastChecked = "2026-11-19"
        ),
        Gpu(
            gpu = "L40S", slug = "l40s", vramGb = 48,
            onDemand = OnDemand(0.79, 1.20, 2.50, 14, 9),
            cheapest = Cheapest("Proveedor ejemplo", "48GB", 0.79, "https://example.com"),
            lastChecked = "2026-11-19"
        )
    )
}