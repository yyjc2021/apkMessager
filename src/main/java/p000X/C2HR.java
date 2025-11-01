package p000X;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* renamed from: X.2HR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HR {
    public static C2HR A01;
    public static final RootTelemetryConfiguration A02 = new RootTelemetryConfiguration(0, 0, 0, false, false);
    public RootTelemetryConfiguration A00;

    public static synchronized C2HR A00() {
        C2HR c2hr;
        c2hr = A01;
        if (c2hr == null) {
            c2hr = new C2HR();
            A01 = c2hr;
        }
        return c2hr;
    }
}
