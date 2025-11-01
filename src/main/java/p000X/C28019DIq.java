package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.DIq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28019DIq implements InterfaceC50457OTn {
    public C84793wt A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    @Override // p000X.InterfaceC50457OTn
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
        C84793wt c84793wt = this.A00;
        if (c84793wt != null) {
            C18960nH.A0G("AiStudioSearchNullStateQueryResponse", "Incorrect usage of query builder. Query should only be built once.");
            return c84793wt;
        }
        C84783ws c84783ws = new C84783ws(C38146I9j.class, null, "AiStudioSearchNullStateQuery", null, "genai-intents-android", null, 376438045, 0, 3892943397L, 3892943397L, false, true);
        c84783ws.A03(this.A01);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        this.A00 = c84793wtA00;
        C24750yX.A0F(c84793wtA00);
        return c84793wtA00;
    }
}
