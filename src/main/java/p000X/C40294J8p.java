package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.J8p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40294J8p {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C273418w A06;
    public C37343HoH A07;
    public String A08;
    public InterfaceC12750aj A09;
    public boolean A0A;

    public final void A00() {
        boolean z = this.A0A;
        C41708JmD c41708JmD = (C41708JmD) this.A03.get();
        boolean zA00 = C41708JmD.A00(c41708JmD);
        if (z) {
            if (zA00) {
                C273418w.A0C(c41708JmD.A00).markerPoint(57544077, "ShareDialogCloseAfterRenderedState");
            }
            C40161J3a c40161J3a = (C40161J3a) this.A05.get();
            if (C273418w.A0C(c40161J3a.A01).isMarkerOn(57542984)) {
                C273418w.A0C(c40161J3a.A01).markerPoint(57542984, "ShareDialogCloseAfterRenderedState");
            }
        } else {
            if (zA00) {
                C273418w.A0C(c41708JmD.A00).markerEnd(57544077, (short) 4);
            }
            C40161J3a c40161J3a2 = (C40161J3a) this.A05.get();
            if (C273418w.A0C(c40161J3a2.A01).isMarkerOn(57542984)) {
                C273418w.A0C(c40161J3a2.A01).markerEnd(57542984, (short) 4);
            }
        }
        this.A01.get();
        C41880Jr0.A01(this.A07, new C42633KFc(this, 2));
    }

    public final void A01(FbUserSession fbUserSession, AbstractC40275J7u abstractC40275J7u, InterfaceC44331Kur interfaceC44331Kur, ImmutableList immutableList, String str, String str2, String str3) {
        JQU jqu;
        Object c40779JRy;
        ListenableFuture listenableFutureA03;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        if (abstractC40275J7u == null || immutableList == null || immutableList.isEmpty() || str == null || str.length() == 0 || immutableList.contains(AbstractC93754aD.A0t(str))) {
            this.A08 = str3;
            C273418w.A07(this.A06).A06(new RunnableC42955KSh(this));
            jqu = (JQU) this.A04.get();
            c40779JRy = new C40779JRy(fbUserSession, interfaceC44331Kur, this);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, jqu.A01);
            graphQlQueryParamSetA0U.A06("payload", str2);
            C84783ws c84783ws = new C84783ws(I85.class, null, "InstantGamesNTViewQuery", null, "fbandroid", null, -898181490, 0, 1318686865L, 1318686865L, false, true);
            AbstractC36441HSw.A0b(graphQlQueryParamSetA0U, c84783ws);
            C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
            AbstractC93754aD.A1B(c84793wtA07, false);
            C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
            AbstractC36438HSt.A1N(c84793wtA07);
            listenableFutureA03 = c1obA0f.A03(c84793wtA07);
            i = 23;
        } else {
            this.A08 = str3;
            C273418w.A07(this.A06).A06(new RunnableC42954KSg(this));
            jqu = (JQU) this.A04.get();
            c40779JRy = new C40795JSr(fbUserSession, abstractC40275J7u, interfaceC44331Kur, this);
            GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
            AbstractC22362AkN.A1L(graphQlQueryParamSetA0U2, jqu.A01);
            graphQlQueryParamSetA0U2.A06("payload", str2);
            C84783ws c84783ws2 = new C84783ws(I84.class, null, "InstantGamesBKViewQuery", null, "fbandroid", null, 72048076, 0, 3609751353L, 3609751353L, false, true);
            AbstractC36441HSw.A0b(graphQlQueryParamSetA0U2, c84783ws2);
            C84793wt c84793wtA072 = AbstractC22354AkF.A07(c84783ws2);
            AbstractC93754aD.A1B(c84793wtA072, false);
            C1OB c1obA0f2 = AbstractC36438HSt.A0f(fbUserSession);
            AbstractC36438HSt.A1N(c84793wtA072);
            listenableFutureA03 = c1obA0f2.A06(c84793wtA072);
            i = 22;
        }
        C273418w.A0J(jqu.A00, KJX.A01(c40779JRy, i), listenableFutureA03);
    }
}
