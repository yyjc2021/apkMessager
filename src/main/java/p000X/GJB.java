package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GJB {
    public static final String A09;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public BT0 A04;
    public Map A05;
    public Map A06;
    public Map A07;
    public Map A08;

    static {
        Map map = C08O.A03;
        A09 = AbstractC069208n.A01(GJB.class);
    }

    public static final void A00(GJB gjb, List list, Function1 function1) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07("ids", ECI.A0k(ImmutableList.builder(), list));
        graphQlQueryParamSetA0U.A03("fetch_all_cards");
        C1OB c1obA0M = AbstractC22353AkE.A0M(gjb.A01);
        C84783ws c84783ws = new C84783ws(C31131EhZ.class, null, "FetchMultipleStoryBucketsQuery", null, "fbandroid", null, -227927176, 0, 4010254996L, 4010254996L, false, true);
        AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
        SettableFuture settableFutureA06 = c1obA0M.A06(AbstractC22354AkF.A07(c84783ws));
        C273418w.A0J(gjb.A02, ED8.A00(gjb, function1, 38), settableFutureA06);
    }
}
