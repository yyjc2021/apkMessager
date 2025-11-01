package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class THA {
    public static final AtomicInteger A03 = AbstractC36437HSs.A16();
    public int A00;
    public int A01;
    public LightweightQuickPerformanceLogger A02;

    public final void A00() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "invalid_island_ed25519_key");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, "invalid_island_ed25519_key", i, i2);
    }

    public final void A01() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "invalid_island_opaque_pub_key");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, "invalid_island_opaque_pub_key", i, i2);
    }

    public final void A02() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "invalid_island_rsa_key");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, "invalid_island_rsa_key", i, i2);
    }

    public final void A03(int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "vesta_service_error_code", i);
        lightweightQuickPerformanceLogger.markerPoint(i2, i3, "vesta_service_error");
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "failure_reason", String.valueOf(i));
    }

    public final void A04(String str, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "vesta_client_error_code", i);
        lightweightQuickPerformanceLogger.markerPoint(i2, i3, "vesta_client_error");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, str, i2, i3);
    }
}
