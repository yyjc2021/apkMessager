package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.GiA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34957GiA implements InterfaceC44261Kti {

    /* renamed from: $t */
    public final int f1837$t;
    public final String A00;

    public C34957GiA(String str, int i) {
        this.f1837$t = i;
        this.A00 = str;
    }

    @Override // p000X.InterfaceC44261Kti
    public final C84793wt AqW() {
        if (this.f1837$t == 0) {
            C34874Ggp c34874Ggp = new C34874Ggp();
            c34874Ggp.A01.A06("thread_jid", this.A00);
            return (C84793wt) c34874Ggp.ACR();
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        String str = this.A00;
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("item_id", str);
        return C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31040Eg5.class, null, "MSGRSupportInboxDetailQuery", null, "fbandroid", null, 392184385, 0, 627237371L, 627237371L, false, true));
    }
}
