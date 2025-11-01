package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1ZH */
/* loaded from: classes2.dex */
public final class C1ZH {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final HashMap A04;

    public C1ZH() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new C271818c(131160);
        this.A02 = new C271918d(16419);
        this.A03 = new C271818c(16431);
        this.A04 = new HashMap();
    }

    public synchronized C1ZI A00(String str) {
        C1ZI c1zi;
        if (!str.equals("mqtt_instance") && !str.equals("notification_instance")) {
            throw AbstractC10760Rg.A04("Unknown log type: ", str);
        }
        HashMap map = this.A04;
        c1zi = (C1ZI) map.get(str);
        if (c1zi == null) {
            C28051Cd c28051Cd = C1ZI.A05;
            Context context = this.A00;
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.A03.get();
            c1zi = new C1ZI(context, (InterfaceC17960lN) this.A01.get(), str, (ExecutorService) this.A02.get(), scheduledExecutorService);
            map.put(str, c1zi);
        }
        return c1zi;
    }
}
