package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DJN implements InterfaceC44261Kti {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ String A02;

    public DJN(String str, int i, int i2) {
        this.A02 = str;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC44261Kti
    public final C84793wt AqW() {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("category", this.A02);
        graphQlQueryParamSetA0U.A05(AbstractC93724aA.A00(478), Integer.valueOf(this.A01));
        graphQlQueryParamSetA0U.A05("image_width", Integer.valueOf(this.A00));
        return C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23743BKa.class, null, "IgMediaShareContentQuery", null, "fbandroid", null, -2029308042, 0, 2764042290L, 2764042290L, false, true));
    }
}
