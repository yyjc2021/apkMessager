package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes10.dex */
public final class RTI implements Runnable {
    public static final String __redex_internal_original_name = "LiveStatusPoller$pollLiveVideoBroadcastStatusInBackgroundThread$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C54036Qmh A02;

    public RTI(FbUserSession fbUserSession, FbUserSession fbUserSession2, C54036Qmh c54036Qmh) {
        this.A02 = c54036Qmh;
        this.A00 = fbUserSession;
        this.A01 = fbUserSession2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54036Qmh c54036Qmh = this.A02;
        String str = c54036Qmh.A0a;
        if (str == null || str.length() == 0) {
            return;
        }
        C64352vo c64352vo = new C64352vo(17);
        c64352vo.A08(TraceFieldType.VideoId, str);
        c64352vo.A0B("enable_read_only_viewer_count", AbstractC50864Ofz.A1X(c54036Qmh.A0b ? 1 : 0));
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        AbstractC93754aD.A1B(c84793wtA00, false);
        c84793wtA00.A00 = null;
        C85303yD c85303yDA03 = C1O9.A02(this.A00).A03(c84793wtA00);
        synchronized (c54036Qmh) {
            ListenableFuture listenableFuture = c54036Qmh.A0I;
            if (listenableFuture != null && !listenableFuture.isDone()) {
                listenableFuture.cancel(false);
                Boolean boolA0b = c54036Qmh.A0L;
                if (boolA0b == null) {
                    C1BN.A0A();
                    boolA0b = C18P.A0b(C1CO.A08(), 36311298492992497L);
                    c54036Qmh.A0L = boolA0b;
                }
                C24750yX.A0K(boolA0b, "null cannot be cast to non-null type kotlin.Boolean");
                if (boolA0b.booleanValue() && !c54036Qmh.A0W) {
                    C273418w.A06(c54036Qmh.A0B).Ck2();
                    C273418w.A06(c54036Qmh.A0B).DBI(C54036Qmh.A0d, "LiveStatusPoller scheduled a new poll too early");
                    c54036Qmh.A0W = true;
                }
            }
            c54036Qmh.A0I = c85303yDA03;
        }
        C273418w.A0J(c54036Qmh.A0F, new C51732Oza(this.A01, c54036Qmh), c85303yDA03);
    }
}
