package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Fgv */
/* loaded from: classes7.dex */
public final class C32996Fgv {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;

    public final void A00(Context context, FbUserSession fbUserSession, HN3 hn3, Integer num) {
        AbstractC93754aD.A1L(fbUserSession, num);
        if (context != null) {
            C273418w.A0G(this.A07);
            C34820Gfu c34820GfuA02 = ((GDQ) C273418w.A0D(this.A08)).A02(context, 2132034968, false);
            GmE gmE = new GmE(fbUserSession, c34820GfuA02, hn3, this);
            if (num == C0RG.A0Y) {
                c34820GfuA02.ABM();
                C34677GdV c34677GdV = (C34677GdV) C273418w.A0D(this.A05);
                AnonymousClass469 anonymousClass469 = c34677GdV.A01;
                ListenableFuture listenableFutureSubmit = anonymousClass469.submit(new RunnableC36070HDm(fbUserSession, gmE, c34677GdV));
                C24750yX.A0C(listenableFutureSubmit);
                ListenableFuture listenableFutureSubmit2 = anonymousClass469.submit(new RunnableC36071HDn(fbUserSession, gmE, c34677GdV));
                C24750yX.A0C(listenableFutureSubmit2);
                C1E6.A05(listenableFutureSubmit, listenableFutureSubmit2).A01(new HGL(2, gmE, listenableFutureSubmit2, c34677GdV, listenableFutureSubmit), C1E5.A01);
            }
            if (num == C0RG.A0N || num == C0RG.A0C) {
                c34820GfuA02.ABM();
                C34677GdV c34677GdV2 = (C34677GdV) C273418w.A0D(this.A05);
                AnonymousClass469 anonymousClass4692 = c34677GdV2.A01;
                ListenableFuture listenableFutureSubmit3 = anonymousClass4692.submit(new RunnableC36068HDk(fbUserSession, gmE, c34677GdV2));
                C24750yX.A0C(listenableFutureSubmit3);
                ListenableFuture listenableFutureSubmit4 = anonymousClass4692.submit(new RunnableC36069HDl(fbUserSession, gmE, c34677GdV2));
                C24750yX.A0C(listenableFutureSubmit4);
                C1E6.A05(listenableFutureSubmit3, listenableFutureSubmit4).A01(new HGL(1, gmE, listenableFutureSubmit4, c34677GdV2, listenableFutureSubmit3), C1E5.A01);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(Integer num) {
        boolean z;
        boolean z2;
        C24750yX.A0G(num, 0);
        if (num == C0RG.A0Y) {
            z = ((C34677GdV) C273418w.A0D(this.A05)).A02();
        }
        Integer num2 = C0RG.A0N;
        if (num == num2 || num == C0RG.A0C) {
            C34677GdV c34677GdV = (C34677GdV) C273418w.A0D(this.A05);
            z2 = (c34677GdV.A06.isEmpty() && c34677GdV.A07.isEmpty()) ? false : true;
        }
        return !((((C34640Gcq) C273418w.A0D(this.A06)).A00() == C0RG.A0C && num == num2) || ((C34640Gcq) C273418w.A0D(this.A06)).A00() == num) || z || z2;
    }
}
