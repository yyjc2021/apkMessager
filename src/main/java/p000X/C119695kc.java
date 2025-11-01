package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.5kc */
/* loaded from: classes4.dex */
public final class C119695kc {
    public final C273418w A00 = C273518x.A00(16436);

    public final C2AH A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A05("first", 30);
        graphQlQueryParamSet.A05("picture_size", Integer.valueOf(MapboxConstants.ANIMATION_DURATION));
        C84783ws c84783ws = new C84783ws(C119855kw.class, null, "MsgrFriendRequestsQuery", null, "fbandroid", null, 675619681, 0, 2338915128L, 2338915128L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        return C2AA.A02(new Function() { // from class: X.5m9
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:82:0x020b A[PHI: r4
              0x020b: PHI (r4v2 java.lang.Integer) = (r4v1 java.lang.Integer), (r4v4 java.lang.Integer), (r4v4 java.lang.Integer), (r4v4 java.lang.Integer) binds: [B:80:0x0208, B:71:0x01d6, B:73:0x01e6, B:75:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r3v13, types: [X.0kr] */
            /* JADX WARN: Type inference failed for: r3v14 */
            /* JADX WARN: Type inference failed for: r3v16, types: [java.util.AbstractCollection, java.util.ArrayList] */
            @Override // com.google.common.base.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                Integer numValueOf;
                Integer numValueOf2;
                HT4 ht4;
                TreeJNI treeJNIA0L;
                HT4 ht42;
                HT4 ht43;
                TreeJNI treeJNIA0L2;
                HT4 ht44;
                HT4 ht45;
                HT4 ht46;
                List arrayList;
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                ImmutableList.Builder builder = ImmutableList.builder();
                if (abstractC1519679d != null && (ht44 = (HT4) abstractC1519679d.A03) != null && (ht45 = (HT4) ht44.A0L(-816631278, C122165p7.class, 1331582341)) != null && (ht46 = (HT4) ht45.A0L(2081931542, C122175p8.class, -242954615)) != null) {
                    ImmutableList immutableListA0c = ht46.A0c(96356950, C122185p9.class, 848516511);
                    C24750yX.A0C(immutableListA0c);
                    Iterator it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        C122185p9 c122185p9 = (C122185p9) it.next();
                        if (c122185p9.A0w().A0w() != null) {
                            C122205pB c122205pBA0w = c122185p9.A0w().A0w();
                            if (c122205pBA0w == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (c122205pBA0w.A0w().A0t(3355) == null) {
                                continue;
                            } else {
                                C122205pB c122205pBA0w2 = c122185p9.A0w().A0w();
                                if (c122205pBA0w2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (c122205pBA0w2.A0w().A0t(3373707) == null) {
                                    continue;
                                } else {
                                    C122205pB c122205pBA0w3 = c122185p9.A0w().A0w();
                                    if (c122205pBA0w3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String strA0t = c122205pBA0w3.A0w().A0t(3355);
                                    if (strA0t == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String strA0t2 = c122205pBA0w3.A0w().A0t(3373707);
                                    if (strA0t2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    HT4 ht47 = (HT4) c122205pBA0w3.A0w().A0L(1782764648, C122225pD.class, 1059147029);
                                    String strA0t3 = ht47 != null ? ht47.A0t(116076) : null;
                                    boolean zHasFieldValue = c122205pBA0w3.A0w().hasFieldValue(1096390062);
                                    int intValue = c122205pBA0w3.A0w().getIntValue(1096390062);
                                    Integer num = C0RG.A00;
                                    HT4 ht48 = (HT4) c122205pBA0w3.A0w().A0L(-823445795, C122235pE.class, -1627142328);
                                    String strA0t4 = ht48 != null ? ht48.A0t(3556653) : null;
                                    HT4 ht49 = (HT4) c122205pBA0w3.A0w().A0L(1003689066, C122245pF.class, -1612677288);
                                    if (ht49 != null) {
                                        ImmutableList immutableListA0c2 = ht49.A0c(104993457, C122255pG.class, 463967483);
                                        C24750yX.A0C(immutableListA0c2);
                                        arrayList = new ArrayList(AnonymousClass177.A1Q(immutableListA0c2, 10));
                                        Iterator it2 = immutableListA0c2.iterator();
                                        while (it2.hasNext()) {
                                            HT4 ht410 = (HT4) it2.next();
                                            String strA0t5 = ht410.A0t(3355);
                                            if (strA0t5 == null) {
                                                strA0t5 = "";
                                            }
                                            String strA0t6 = ht410.A0t(3373707);
                                            if (strA0t6 == null) {
                                                strA0t6 = "";
                                            }
                                            arrayList.add(new C186438pz(strA0t5, strA0t6, 0));
                                        }
                                    } else {
                                        arrayList = C17700kr.A00;
                                    }
                                    ImmutableList immutableListA0Z = c122205pBA0w3.A0w().A0Z(-1511388632);
                                    C24750yX.A0C(immutableListA0Z);
                                    builder.add((Object) new C122265pH(num, strA0t, strA0t2, strA0t3, strA0t4, arrayList, immutableListA0Z, intValue, c122185p9.A0w().getTimeValue(3560141), zHasFieldValue));
                                }
                            }
                        }
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                if (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (ht43 = (HT4) ht42.A0L(-816631278, C122165p7.class, 1331582341)) == null || (treeJNIA0L2 = ht43.A0L(2081931542, C122175p8.class, -242954615)) == null) {
                    numValueOf = null;
                    if (abstractC1519679d == null) {
                        numValueOf2 = null;
                    }
                    return new C186328po(immutableListBuild, numValueOf, numValueOf2);
                }
                numValueOf = Integer.valueOf(treeJNIA0L2.getIntValue(94851343));
                HT4 ht411 = (HT4) abstractC1519679d.A03;
                if (ht411 != null && (ht4 = (HT4) ht411.A0L(-816631278, C122165p7.class, 1331582341)) != null && (treeJNIA0L = ht4.A0L(2081931542, C122175p8.class, -242954615)) != null) {
                    numValueOf2 = Integer.valueOf(treeJNIA0L.getIntValue(419093924));
                }
                return new C186328po(immutableListBuild, numValueOf, numValueOf2);
            }
        }, C1O9.A02(fbUserSession).A06(C84793wt.A00(c84783ws)), (Executor) this.A00.A00.get());
    }
}
