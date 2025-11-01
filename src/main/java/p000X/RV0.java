package p000X;

import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RV0 implements Runnable {
    public static final String __redex_internal_original_name = "VideoRealtimeMsgPipe$publishInternal$r$1$onSuccess$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ QMe A02;
    public final /* synthetic */ C53506QKr A03;

    public RV0(QMe qMe, C53506QKr c53506QKr, int i, long j) {
        this.A03 = c53506QKr;
        this.A00 = i;
        this.A02 = qMe;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C53506QKr c53506QKr = this.A03;
        int i = this.A00;
        QMe qMe = this.A02;
        long j = this.A01;
        if (qMe != null) {
            Integer numValueOf = Integer.valueOf(i);
            Map map = c53506QKr.A07;
            long jA01 = C273418w.A01(c53506QKr.A05);
            C52540Pp9 c52540Pp9 = new C52540Pp9();
            c52540Pp9.A01 = j;
            c52540Pp9.A00 = jA01;
            c52540Pp9.A02 = qMe;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(numValueOf, c52540Pp9);
            ((ScheduledExecutorService) c53506QKr.A02.get()).schedule(new RunnableC54895RRu(c53506QKr, i), 5L, TimeUnit.SECONDS);
            P5A p5a = (P5A) qMe.A00;
            p5a.A01.get();
            if (C18N.A1X(C1CO.A0A(p5a.A00), 36311015025805340L)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "cvc_v3_mqtt_event");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("name", "mqtt_publish_success");
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
