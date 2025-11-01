package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.DIx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28026DIx implements InterfaceC50457OTn {
    public C84793wt A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    @Override // p000X.InterfaceC50457OTn
    /* renamed from: ACQ */
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACR() {
        C84793wt c84793wt = this.A00;
        if (c84793wt != null) {
            C18960nH.A0G("MSGRWriteWithAiDeidentifiedQueryResponse", "Incorrect usage of query builder. Query should only be built once.");
            return c84793wt;
        }
        C84783ws c84783ws = new C84783ws(BHR.class, null, "MSGRWriteWithAiDeidentifiedQuery", null, "fbandroid", null, 349771306, 1536, 1748400649L, 1748400649L, false, true);
        c84783ws.A03(this.A01);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        this.A00 = c84793wtA00;
        C24750yX.A0F(c84793wtA00);
        return c84793wtA00;
    }
}
