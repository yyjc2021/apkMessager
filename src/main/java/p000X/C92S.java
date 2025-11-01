package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.92S, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C92S implements InterfaceC50457OTn {
    public C84793wt A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    @Override // p000X.InterfaceC50457OTn
    /* renamed from: ACQ */
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACR() {
        C84793wt c84793wt = this.A00;
        if (c84793wt != null) {
            C18960nH.A0G("RTCEffectsQueryResponse", AbstractC22351AkC.A00(6));
            return c84793wt;
        }
        C84783ws c84783ws = new C84783ws(C9EG.class, null, "RTCEffectsQuery", null, "fbandroid", null, 711575786, 0, 165847732L, 165847732L, false, true);
        c84783ws.A03(this.A01);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        this.A00 = c84793wtA00;
        return c84793wtA00;
    }
}
