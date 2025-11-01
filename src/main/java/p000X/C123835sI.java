package p000X;

import com.facebook.papaya.mldw.ITransport;
import com.facebook.papaya.mldw.Manager;

/* renamed from: X.5sI */
/* loaded from: classes4.dex */
public final class C123835sI implements C4H3 {
    public static boolean A09;
    public static final Object A0A = new Object();
    public ITransport A00;
    public final C273418w A02 = C273318u.A00(99880);
    public final C273418w A07 = C273318u.A00(99879);
    public final C273418w A03 = C273318u.A00(68688);
    public final C273418w A04 = C273318u.A00(131938);
    public final C273418w A06 = C273318u.A00(99478);
    public final C273418w A01 = C273318u.A00(16415);
    public final C273418w A05 = C273518x.A00(49160);
    public final C273418w A08 = C273518x.A00(16431);

    public C123835sI() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    @Override // p000X.C4H3
    public void AG0() {
        synchronized (A0A) {
            Manager.unregisterHost(1);
            this.A00 = null;
            A09 = false;
        }
    }
}
