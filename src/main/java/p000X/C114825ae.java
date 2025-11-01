package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.5ae */
/* loaded from: classes4.dex */
public final class C114825ae {
    public InterfaceC09450Kv A00;
    public boolean A01;
    public final C0Js A02;
    public final Map A03;
    public final Set A04;
    public final ScheduledExecutorService A05;

    public C114825ae() {
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        Set setA0A = AbstractC272018e.A0A(16976);
        C24750yX.A0C(setA0A);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(16417);
        C18P.A1J(c0Js, scheduledExecutorService);
        this.A02 = c0Js;
        this.A04 = setA0A;
        this.A05 = scheduledExecutorService;
        this.A03 = AnonymousClass001.A0w();
    }

    public final synchronized void A00(int i) {
        Map map = this.A03;
        ScheduledFuture scheduledFuture = (ScheduledFuture) map.remove(Integer.valueOf(i));
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            if (map.isEmpty()) {
                if (!this.A01) {
                    throw C18N.A0k();
                }
                this.A01 = false;
                this.A02.now();
                Iterator it = this.A04.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
