package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.CxQ */
/* loaded from: classes6.dex */
public final class C27555CxQ {
    public C0M4 A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C27493Cw3 A04;
    public ThreadKey A05;
    public ImmutableList.Builder A06;
    public ImmutableList.Builder A07;
    public String A08;
    public boolean A09;

    public static final void A00(C27555CxQ c27555CxQ) {
        C27493Cw3 c27493Cw3 = c27555CxQ.A04;
        if (c27493Cw3 != null) {
            c27493Cw3.A00(C1C4.A01(c27555CxQ.A07));
        }
        AbstractC165617oR.A1T((C133746Pz) c27555CxQ.A00.get(), 2132034469);
        c27555CxQ.A09 = true;
    }

    public final void A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        ImmutableList immutableListA0c;
        ImmutableList.Builder builder;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadKey);
        if (!threadKey.equals(this.A05) || (builder = this.A07) == null) {
            this.A07 = AbstractC93734aB.A0x();
            this.A08 = "";
            this.A05 = threadKey;
        } else if (this.A08 == null && !builder.build().isEmpty()) {
            C27493Cw3 c27493Cw3 = this.A04;
            if (c27493Cw3 != null) {
                c27493Cw3.A00(C1C4.A01(this.A07));
                return;
            }
            return;
        }
        C273418w.A07(this.A03).A01();
        C27493Cw3 c27493Cw32 = this.A04;
        if (c27493Cw32 != null) {
            C19 c19 = c27493Cw32.A01;
            C28099DLt c28099DLt = c27493Cw32.A00;
            if (c28099DLt == null || (immutableListA0c = c28099DLt.A00) == null) {
                immutableListA0c = C18N.A0c();
            }
            C24750yX.A0G(immutableListA0c, 0);
            ImmutableList.m410of();
            c19.A00(new C28099DLt(immutableListA0c, "LOADING", false));
        }
        if (this.A05 == null) {
            A00(this);
            return;
        }
        CUG cug = (CUG) C273418w.A0D(this.A02);
        ThreadKey threadKey2 = this.A05;
        if (threadKey2 == null) {
            throw AnonymousClass001.A0O();
        }
        String str = this.A08;
        if (str == null) {
            str = "";
        }
        C27172Cq3 c27172Cq3 = new C27172Cq3(fbUserSession, this);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("thread_id", C18O.A0g(threadKey2));
        graphQlQueryParamSetA0U.A05("fetch_size", 50);
        if (str.equals("")) {
            str = null;
        }
        graphQlQueryParamSetA0U.A06("cursor_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BL8.class, null, "SharedLinkHistoryQuery", null, "fbandroid", null, -1297496368, 0, 4018490300L, 4018490300L, false, zA0Q));
        String strA0z = threadKey2.A0z();
        C24750yX.A0C(strA0z);
        ((C5LB) C273418w.A0D(cug.A03)).A08(new B6K(cug.A00, fbUserSession, cug, c27172Cq3), strA0z, new HGI(10, fbUserSession, c84793wtA0F, cug));
    }
}
