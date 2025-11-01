package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;

/* renamed from: X.NnT, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49401NnT implements InterfaceC50457OTn {
    public C84793wt A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public /* bridge */ /* synthetic */ C49401NnT A00(C58472je c58472je) {
        this.A01.A01(c58472je, AbstractC165597oP.A00(53));
        return this;
    }

    public /* bridge */ /* synthetic */ C49401NnT A01(String str) {
        C24750yX.A0G(str, 0);
        this.A01.A06("id", str);
        return this;
    }

    @Override // p000X.InterfaceC50457OTn
    /* renamed from: ACQ */
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACR() {
        C84793wt c84793wt = this.A00;
        if (c84793wt != null) {
            ECF.A1a("FetchSingleMaskEffectQueryResponse");
            return c84793wt;
        }
        C84793wt c84793wtA0V = AbstractC36436HSr.A0V(this.A01, new C84783ws(C45491Len.class, TreeWithGraphQL.class, "FetchSingleMaskEffectQuery", null, "ardelivery-android", OMJ.A00, 882327195, 0, 1989869809L, 1989869809L, false, true));
        this.A00 = c84793wtA0V;
        C24750yX.A0F(c84793wtA0V);
        return c84793wtA0V;
    }
}
