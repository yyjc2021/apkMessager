package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GIp */
/* loaded from: classes7.dex */
public final class C34333GIp {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C3MN A04;

    public static C84793wt A00(ImmutableList immutableList) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05("limit", Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        graphQlQueryParamSetA0U.A07("rank_types", immutableList);
        graphQlQueryParamSetA0U.A05("num_ranks", ECH.A0s(immutableList));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30894Edj.class, null, C18M.A00(295), null, "fbandroid", null, -681094718, 0, 1315557270L, 1315557270L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        return c84793wtA0F;
    }

    public static boolean A01(C34333GIp c34333GIp) {
        if (C19510oB.A09() || !C18N.A1X(C1CO.A08(), 36315288517486191L)) {
            return false;
        }
        C0M4 c0m4 = c34333GIp.A01;
        if (c0m4.get() != null) {
            return ((C48248Mxu) c0m4.get()).A00();
        }
        return false;
    }
}
