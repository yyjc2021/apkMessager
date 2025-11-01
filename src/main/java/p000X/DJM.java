package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DJM implements InterfaceC44261Kti {
    public final /* synthetic */ C8IE A00;

    public DJM(C8IE c8ie) {
        this.A00 = c8ie;
    }

    @Override // p000X.InterfaceC44261Kti
    public final C84793wt AqW() {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("apps_paginated_first", Integer.valueOf(this.A00.A01));
        return C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23532BBx.class, null, "CoplaySupportedAppsPaginatedQuery", null, "fbandroid", null, 350582153, 0, 1964874365L, 1964874365L, false, true));
    }
}
