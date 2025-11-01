package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class GPX {
    public static GPX A01;
    public static final FhK A02 = new FhK();
    public final List A00 = AnonymousClass001.A0t();

    public static final synchronized GPX A00() {
        GPX gpx;
        synchronized (A02) {
            gpx = A01;
            if (gpx == null) {
                gpx = new GPX();
                A01 = gpx;
            }
            C24750yX.A0F(gpx);
        }
        return gpx;
    }
}
