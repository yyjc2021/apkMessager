package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3K0, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3K0 {
    public final int A00;
    public final int A01;
    public final LightweightQuickPerformanceLogger A02;

    public C3K0(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, int i, int i2) {
        this.A02 = lightweightQuickPerformanceLogger;
        this.A00 = i;
        this.A01 = i2;
    }

    public final void A00() {
        this.A02.markerEnd(this.A00, this.A01, (short) 2);
    }

    public final void A01(CP8 cp8) {
        String string;
        C23227AzL c23227AzL;
        Exception exc;
        if (cp8 instanceof C93844aN) {
            A00();
            return;
        }
        if (!(cp8 instanceof C23227AzL) || (c23227AzL = (C23227AzL) cp8) == null || (exc = c23227AzL.A00) == null || (string = exc.toString()) == null) {
            string = "Empty response from api";
        }
        A04(string);
    }

    public final void A02(String str) {
        this.A02.markerAnnotate(this.A00, this.A01, "request_uuid", str);
    }

    public final void A03(String str) {
        this.A02.markerAnnotate(this.A00, this.A01, TraceFieldType.TransportType, str);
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
        boolean zIsMarkerOn = lightweightQuickPerformanceLogger.isMarkerOn(i, false);
        int i2 = this.A01;
        lightweightQuickPerformanceLogger.markerStartWithCancelPolicy(i, false, i2, -1L, TimeUnit.NANOSECONDS);
        if (zIsMarkerOn) {
            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "is_parallel_request", true);
        }
        if (str != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, Property.SYMBOL_Z_ORDER_SOURCE, str);
        }
    }
}
