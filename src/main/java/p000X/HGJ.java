package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGJ implements Callable {

    /* renamed from: $t */
    public final int f2063$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public HGJ(int i, int i2, Object obj, Object obj2) {
        this.f2063$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0099  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        boolean z;
        GraphQLResult graphQLResult;
        C3IA c3ia;
        IllegalArgumentException e;
        HT4 ht4A0O;
        String strA0t;
        String str;
        if (this.f2063$t != 0) {
            C36773Hd3 c36773Hd3 = (C36773Hd3) this.A02;
            C36667HbG c36667HbG = c36773Hd3.A01;
            if (c36667HbG != null) {
                InterfaceC89304El interfaceC89304El = (InterfaceC89304El) this.A01;
                long j = c36773Hd3.A00;
                C24750yX.A0G(interfaceC89304El, 0);
                C2IB c2ib = c36667HbG.A01;
                if (interfaceC89304El == c36667HbG.A00 && AbstractC49512Gc.A05(j, c2ib.A01, C2HJ.A00(c2ib.A01(), c2ib.A00()))) {
                    Map map = c36667HbG.A03;
                    Object obj = c36773Hd3.A05;
                    return new C36667HbG(interfaceC89304El, c2ib, obj != null ? obj : null, map);
                }
            }
            C36653Hb2 c36653Hb2 = C36667HbG.A04;
            C49632Go c49632GoA01 = c36653Hb2.A01(c36773Hd3.A0I, c36667HbG, c36773Hd3.A0K, c36773Hd3.A0N, this.A00);
            InterfaceC89304El interfaceC89304El2 = (InterfaceC89304El) this.A01;
            Object obj2 = c36773Hd3.A05;
            if (obj2 == null) {
                obj2 = null;
            }
            return c36653Hb2.A03(c49632GoA01, interfaceC89304El2, obj2, c36773Hd3.A00);
        }
        C34655Gd8 c34655Gd8 = (C34655Gd8) this.A02;
        FOT fot = C34655Gd8.A0I;
        C34326GIh c34326GIh = (C34326GIh) C273418w.A0D(c34655Gd8.A0C);
        FbUserSession fbUserSession = c34655Gd8.A02;
        int i = this.A00;
        BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = (BroadcastFlowRealTimeFetchParam) this.A01;
        C24750yX.A0G(fbUserSession, 0);
        if (broadcastFlowRealTimeFetchParam == null || (str = broadcastFlowRealTimeFetchParam.A03) == null || !str.equals(EnumC32463FLf.A06.toString())) {
            z = false;
        } else {
            C273418w.A0G(c34326GIh.A01);
            z = true;
            if (!C30367EJz.A00(fbUserSession)) {
            }
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        Integer numValueOf = Integer.valueOf(i);
        graphQlQueryParamSetA0U.A05("limit", numValueOf);
        graphQlQueryParamSetA0U.A07("rank_types", z ? C34326GIh.A05 : C34326GIh.A04);
        graphQlQueryParamSetA0U.A05("num_ranks", numValueOf);
        if (broadcastFlowRealTimeFetchParam != null) {
            graphQlQueryParamSetA0U.A06("share_source", broadcastFlowRealTimeFetchParam.A03);
            graphQlQueryParamSetA0U.A06("top_level_content_fbid", broadcastFlowRealTimeFetchParam.A04);
            graphQlQueryParamSetA0U.A06("top_level_content_owner_fbid", broadcastFlowRealTimeFetchParam.A05);
            graphQlQueryParamSetA0U.A06("original_content_owner_fbid", broadcastFlowRealTimeFetchParam.A01);
            graphQlQueryParamSetA0U.A06("share_content_type", broadcastFlowRealTimeFetchParam.A02);
            graphQlQueryParamSetA0U.A06("original_content_fbid", broadcastFlowRealTimeFetchParam.A00);
        }
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31379Ele.class, null, "BroadcastFlowRealtimeRankingQuery", null, "fbandroid", null, -504608598, 0, 2632093389L, 2632093389L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        try {
            C1OB c1ob = (C1OB) C1C7.A02(null, fbUserSession, 16586);
            c84793wtA0F.A07 = C34326GIh.A03;
            graphQLResult = (GraphQLResult) c1ob.A06(c84793wtA0F).get();
            e = null;
        } catch (Exception e2) {
            e = e2;
            C18960nH.A0J("BroadcastFlowTopThreadsRealTimeScoresFetcher", "Fetch scores throws exception : ", e);
            graphQLResult = null;
        }
        if (graphQLResult != null) {
            try {
                long jNow = c34326GIh.A00.now();
                EnumC36231hP enumC36231hP = AbstractC33609FsS.A00;
                HT4 ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03;
                if (ht4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C31378Eld.class, 162750404);
                if (ht4A0F == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                HT4 ht4A0J = C18N.A0J(ht4A0F, C31377Elc.class, 1432815320, 2110979618);
                if (ht4A0J == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J, C31376Elb.class, 1272751062);
                if (!C0DB.A00(immutableListA0q)) {
                    throw C18N.A0k();
                }
                C4GG c4ggA0e = C18N.A0e(immutableListA0q);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C31375Ela.class, 343509143);
                    if (ht4A0N == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (C24750yX.areEqual(ht4A0N.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730), "MESSENGER_BROADCAST_FLOW_TOP_THREADS") || C24750yX.areEqual(ht4A0N.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730), "BROADCAST_FLOW_TOP_THREADS_FB_SHARE")) {
                        HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, C31375Ela.class, 343509143);
                        if (ht4A0N2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        HT4 ht4A0J2 = C18N.A0J(ht4A0N2, C31374ElZ.class, 100526016, -1175774996);
                        if (ht4A0J2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0J2, C31373ElY.class, -252629254, 1810184681);
                        if (ht4A0K == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ImmutableList immutableListA0q2 = AbstractC22354AkF.A0q(ht4A0K, C31372ElX.class, 945406181);
                        C4GG c4ggA0e2 = C18N.A0e(immutableListA0q);
                        while (c4ggA0e2.hasNext()) {
                            HT4 ht4A0N3 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(c4ggA0e2), C31375Ela.class, 343509143);
                            if (ht4A0N3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (C24750yX.areEqual(ht4A0N3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730), "MESSENGER_BROADCAST_FLOW_TOP_THREADS") || C24750yX.areEqual(ht4A0N3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730), "BROADCAST_FLOW_TOP_THREADS_FB_SHARE")) {
                                String strA0t2 = ht4A0N3.A0t(37109963);
                                if (strA0t2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ImmutableList.Builder builder = ImmutableList.builder();
                                int size = immutableListA0q2.size();
                                if (size > 10000) {
                                    C18960nH.A0P("BroadcastFlowRealTimeScoreParser", "Received too many scores (%d) of type %s", Integer.valueOf(size), AbstractC33609FsS.A00.toString());
                                }
                                ArrayList arrayListA0v = AnonymousClass001.A0v(immutableListA0q2);
                                C0VB.A02(arrayListA0v, AbstractC33609FsS.A01);
                                for (int i2 = 0; i2 < size && i2 < 10000; i2++) {
                                    HT4 ht4A0N4 = AbstractC22353AkE.A0N((HT4) arrayListA0v.get(i2), C31371ElW.class, 792689627);
                                    if (ht4A0N4 != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0N4, C30890Edf.class, 760568278, -728264925, 964743220)) != null && (strA0t = ht4A0O.A0t(-147132913)) != null && ht4A0O.A0u(GraphQLStringDefUtil.A00(), "GraphQLMNetContactItemType") != null) {
                                        float doubleValue = (float) ht4A0O.getDoubleValue(1581128895);
                                        EnumC36231hP enumC36231hP2 = AbstractC33609FsS.A00;
                                        EnumC38231l6 enumC38231l6A00 = C3KB.A00(ht4A0O.A0u(GraphQLStringDefUtil.A00(), "GraphQLMNetContactItemType"));
                                        C24750yX.A0C(enumC38231l6A00);
                                        builder.add((Object) new C4LD(enumC38231l6A00, enumC36231hP2, strA0t, doubleValue, i2 + 1));
                                    }
                                }
                                c3ia = new C3IA(AbstractC33609FsS.A00, C1C4.A01(builder), strA0t2, jNow);
                                e = null;
                            }
                        }
                        throw AnonymousClass001.A0L("RequestId could not be found");
                    }
                }
                throw AnonymousClass001.A0L("Edge could not be found.");
            } catch (IllegalArgumentException e3) {
                e = e3;
                C18960nH.A0J("BroadcastFlowTopThreadsRealTimeScoresFetcher", "Parse scores throws exception : ", e);
                c3ia = null;
            }
        } else {
            c3ia = null;
            e = null;
        }
        ImmutableList immutableList = C34326GIh.A04;
        C32755Faw c32755Faw = new C32755Faw();
        c32755Faw.A02 = immutableList;
        c32755Faw.A00 = graphQLResult;
        c32755Faw.A03 = e;
        c32755Faw.A01 = c3ia;
        c32755Faw.A04 = e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32755Faw;
    }
}
