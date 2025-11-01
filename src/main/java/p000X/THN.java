package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class THN {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(EnumC56750SUk enumC56750SUk) {
        String str;
        short s;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        if (enumC56750SUk == null || (str = enumC56750SUk.loggingName) == null) {
            str = "MISSING_ERROR_CODE";
        }
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, TraceFieldType.ErrorCode, str);
        if (enumC56750SUk == EnumC56750SUk.A0C || enumC56750SUk == EnumC56750SUk.A09) {
            s = 2;
        } else {
            s = 3;
            if (enumC56750SUk == EnumC56750SUk.A07) {
            }
        }
        lightweightQuickPerformanceLogger.markerEnd(i, i2, s);
    }

    public final void A04(String str) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, TraceFieldType.ErrorCode, str);
        lightweightQuickPerformanceLogger.markerEnd(i, i2, (short) 3);
    }

    public final void A05(String str) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "add_device_failure");
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, AbstractC22351AkC.A00(437), str);
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, str, i, i2);
    }

    public final void A06(String str, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "vesta_client_error_code", i);
        lightweightQuickPerformanceLogger.markerPoint(i2, i3, "vesta_client_error");
        lightweightQuickPerformanceLogger.markerAnnotate(i2, i3, "failure_type", "vesta_client_error");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, str, i2, i3);
    }
}
