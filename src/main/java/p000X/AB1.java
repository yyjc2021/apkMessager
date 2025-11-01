package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AB1 implements InterfaceC50457OTn {
    public C84793wt A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    @NeverInline
    public AB1() {
    }

    @Override // p000X.InterfaceC50457OTn
    /* renamed from: ACQ */
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACR() {
        C84793wt c84793wt = this.A00;
        if (c84793wt != null) {
            C18960nH.A0G("MessengerPageRTCHoursQueryResponse", AbstractC22351AkC.A00(6));
            return c84793wt;
        }
        C84783ws c84783ws = new C84783ws(C194659Gf.class, null, "MessengerPageRTCHoursQuery", null, "fbandroid", null, 235217573, 0, 2454357294L, 2454357294L, false, true);
        c84783ws.A03(this.A01);
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        this.A00 = c84793wtA00;
        C24750yX.A0F(c84793wtA00);
        return c84793wtA00;
    }
}
