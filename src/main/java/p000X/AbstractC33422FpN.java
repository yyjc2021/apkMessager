package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;

/* renamed from: X.FpN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33422FpN {
    public static final void A00(GraphQLResult graphQLResult, boolean z) {
        HT4 ht4;
        HT4 ht4A0J;
        TreeJNI treeJNIA0L;
        if (graphQLResult == null || (ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03) == null || (ht4A0J = C18N.A0J(ht4, C31415EmG.class, -2013722527, -1985620233)) == null || ht4A0J.A0L(266399994, C31414EmF.class, -387840226) == null) {
            throw new FQA("The server returned a null response");
        }
        HT4 ht4A0J2 = C18N.A0J(ht4, C31415EmG.class, -2013722527, -1985620233);
        if (ht4A0J2 == null || (treeJNIA0L = ht4A0J2.A0L(266399994, C31414EmF.class, -387840226)) == null || treeJNIA0L.getBooleanValue(-351255718) != z) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("The server was unable to fulfill the %s operation", z ? "block" : "unblock");
            C24750yX.A0C(strLocaleSafe);
            throw new FQA(strLocaleSafe);
        }
    }
}
