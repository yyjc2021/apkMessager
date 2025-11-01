package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CYV {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public Long A03;
    public boolean A04;

    public final synchronized void A00(long j) {
        Long l;
        if (this.A04 && (l = this.A03) != null && l.longValue() == j) {
            this.A03 = null;
            this.A04 = false;
            C273418w.A0C(this.A02).markerEnd(this.A00, (short) 2);
        }
    }

    public final synchronized void A01(Map map, long j) {
        if (this.A04) {
            this.A03 = null;
            this.A04 = false;
            C273418w.A0C(this.A02).markerEnd(this.A00, (short) 4);
        }
        this.A03 = Long.valueOf(j);
        this.A04 = true;
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A02);
        int i = this.A00;
        quickPerformanceLoggerA0C.markerStart(i);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C273418w.A0C(this.A02).markerAnnotate(i, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
    }
}
