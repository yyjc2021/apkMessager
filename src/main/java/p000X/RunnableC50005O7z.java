package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.O7z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50005O7z implements Runnable {
    public static final String __redex_internal_original_name = "GooglePlayFbLocationManager$ClientCallback$1";
    public final /* synthetic */ O2E A00;

    public RunnableC50005O7z(O2E o2e) {
        this.A00 = o2e;
    }

    @Override // java.lang.Runnable
    public void run() {
        short s;
        String str;
        String str2;
        C46175Lsk c46175Lsk = this.A00.A00;
        synchronized (c46175Lsk) {
            if (c46175Lsk.A06) {
                s = 2;
                if (!c46175Lsk.A0I()) {
                    if (c46175Lsk.A0H() && c46175Lsk.A0B.A05 != null) {
                        str = "cached location used and minimizeLocationAccess";
                        str2 = "end_reason";
                    } else if (c46175Lsk.A0B.A05 != null && C18N.A1X(C1CO.A08(), 36310671429928068L)) {
                        str = "OS Subscriptions are disabled";
                        str2 = "end_reason";
                    }
                    c46175Lsk.A0E(str2, str);
                }
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c46175Lsk.A0D;
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerPoint(794437326, "os_subscribed");
                }
                c46175Lsk.A0G((short) 2);
                c46175Lsk.A05.execute(new RunnableC50004O7y(c46175Lsk));
            } else {
                C46175Lsk.A00(c46175Lsk, true);
                c46175Lsk.A0E("end_reason", "stopped");
                s = 3;
            }
            c46175Lsk.A0G(s);
        }
    }
}
