package p000X;

import android.os.Process;

/* renamed from: X.2nR */
/* loaded from: classes2.dex */
public final class C59732nR {
    public final C0M4 A00 = new C271818c(65723);

    public synchronized void A00(String str, long j, String str2) {
        C35291fi c35291fi = (C35291fi) this.A00.get();
        if (C66212zB.A00 == null) {
            synchronized (C66212zB.class) {
                if (C66212zB.A00 == null) {
                    C66212zB.A00 = new C66212zB(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C66212zB.A00.A00.A3q("contacts_waited_on_collection");
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("call_site", str);
            abstractC62122riA3q.A08("wait_time_ms", j);
            abstractC62122riA3q.A08("process_uptime_ms", Process.getElapsedCpuTime());
            abstractC62122riA3q.A09("error", str2);
            abstractC62122riA3q.A03();
        }
    }
}
