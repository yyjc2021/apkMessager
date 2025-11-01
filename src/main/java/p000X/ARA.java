package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.battery.instrumentation.BatteryMetricsReporter;

/* loaded from: classes5.dex */
public final class ARA implements Runnable {
    public static final String __redex_internal_original_name = "BatteryMetadataReporter$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C8MR A01;

    public ARA(FbUserSession fbUserSession, C8MR c8mr) {
        this.A01 = c8mr;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C8MR c8mr = this.A01;
        FbUserSession fbUserSession = this.A00;
        synchronized (c8mr) {
            BatteryMetricsReporter.A01(fbUserSession, (BatteryMetricsReporter) c8mr.A05.get(), "foreground");
            C8MS c8ms = c8mr.A02;
            c8ms.A01 = false;
            c8ms.A00 = null;
            c8ms.A02 = false;
        }
    }
}
