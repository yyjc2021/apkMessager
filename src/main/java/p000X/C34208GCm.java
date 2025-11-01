package p000X;

import android.widget.BaseAdapter;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.GCm */
/* loaded from: classes7.dex */
public final class C34208GCm {
    public final C06A A00;
    public final C273418w A01;
    public final C273418w A02;
    public final G5W A03;

    public C34208GCm() {
        C273418w c273418wA00 = C273318u.A00(101165);
        this.A02 = c273418wA00;
        this.A00 = ECF.A0E(0);
        C273418w.A0G(c273418wA00);
        G5W g5w = new G5W();
        g5w.A01 = 20000L;
        g5w.A07 = (C46M) C272118f.A01(65608);
        g5w.A03 = AbstractC93734aB.A0d();
        g5w.A04 = C273518x.A00(16426);
        g5w.A05 = (C27X) C272118f.A01(68311);
        g5w.A06 = new C30228EDz(g5w, 6);
        g5w.A02 = new C0SN(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = g5w;
        this.A01 = AbstractC93734aB.A0W();
    }

    public final void A00(BaseAdapter baseAdapter, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, baseAdapter);
        G1D g1d = new G1D(baseAdapter, this);
        this.A00.put(baseAdapter, g1d);
        G5W g5w = this.A03;
        synchronized (g5w) {
            C0SN c0sn = g5w.A02;
            if (c0sn.isEmpty()) {
                C46M c46m = g5w.A07;
                c46m.A7L(g5w.A06);
                c46m.A64(g5w);
            }
            c0sn.add(g1d);
        }
    }

    public final void A01(BaseAdapter baseAdapter, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, baseAdapter);
        Object objRemove = this.A00.remove(baseAdapter);
        G5W g5w = this.A03;
        synchronized (g5w) {
            C0SN c0sn = g5w.A02;
            c0sn.remove(objRemove);
            if (c0sn.isEmpty()) {
                C46M c46m = g5w.A07;
                c46m.CpP(g5w.A06);
                c46m.Col(g5w);
            }
        }
    }
}
