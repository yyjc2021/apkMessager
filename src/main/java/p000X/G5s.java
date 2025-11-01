package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G5s {
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public EVW A0B;

    public static final void A00(G5s g5s) {
        C34055G2f c34055G2f = (C34055G2f) C273418w.A0D(g5s.A08);
        FbUserSession fbUserSession = g5s.A01;
        C22446Alm c22446Alm = new C22446Alm(g5s, 34);
        C24750yX.A0G(fbUserSession, 0);
        G0D g0d = (G0D) C273418w.A0D(c34055G2f.A01);
        C34241GEk c34241GEk = g0d.A01;
        C0M4 c0m4 = g0d.A00;
        Object objA01 = C272118f.A01(67386);
        Integer num = C0RG.A0C;
        C2BG c2bg = C2BG.A00;
        AbstractC93764aE.A0k(1, c34241GEk, c0m4, objA01);
        C24750yX.A0G(num, 6);
        C24750yX.A0G(c2bg, 12);
        C24750yX.A0G(C0RG.A00, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ListenableFuture listenableFutureA00 = C34241GEk.A00(fbUserSession, null, 4L, 0);
        if (!c2bg.equals(c2bg)) {
            listenableFutureA00 = AbstractC33076FjY.A00(c2bg, listenableFutureA00);
        }
        C48402Bh c48402BhA00 = AbstractC48372Be.A00(c0m4, listenableFutureA00, "OpFetchOrcaContactList failed", "OpFetchOrcaContactList failed", new C36188HIk(objA01, 0));
        C273418w.A0G(c34055G2f.A00);
        C273418w.A0J(c34055G2f.A02, new H8D(c22446Alm, 1), c48402BhA00);
    }
}
