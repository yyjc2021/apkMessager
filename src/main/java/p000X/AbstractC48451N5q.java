package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.api.GraphQLInterstitialsResult;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.N5q */
/* loaded from: classes9.dex */
public abstract class AbstractC48451N5q {
    public static final ImmutableList A00(FbUserSession fbUserSession, C58462jc c58462jc, long j) {
        HT4 ht4A0F;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        C24750yX.A0G(fbUserSession, 0);
        if (c58462jc == null || (ht4A0F = AbstractC165607oQ.A0F(c58462jc, C58462jc.class, -375430191)) == null || (c58462jcA0K = C18N.A0K(ht4A0F, 439334807, -424790983)) == null || (immutableListA1K = c58462jcA0K.A1K(96356950, 378396520)) == null) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA1K);
        while (c4ggA0e.hasNext()) {
            C119095j9 c119095j9 = (C119095j9) AbstractC93734aB.A0V(c4ggA0e).A0T(C119095j9.class, -832065796);
            if (c119095j9 != null) {
                builder.add((Object) new GraphQLInterstitialsResult(c119095j9, c119095j9.A0t(-1034039159), null, c119095j9.getIntValue(3492908), c119095j9.getIntValue(-231897133), j, AnonymousClass001.A1S(c119095j9.A0t(-1034039159))));
            }
        }
        return builder.build();
    }

    public static final LinkedHashMap A01(List list) {
        HT4 ht4A0J;
        ImmutableList immutableListA0c;
        String strA0t;
        C24750yX.A0G(list, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GraphQLInterstitialsResult graphQLInterstitialsResult = (GraphQLInterstitialsResult) it.next();
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            C119095j9 c119095j9A00 = graphQLInterstitialsResult.A00();
            if (c119095j9A00 != null && (ht4A0J = C18N.A0J(c119095j9A00, C58462jc.class, 994220080, 783863446)) != null && (immutableListA0c = ht4A0J.A0c(96356950, C119115jC.class, 627135294)) != null) {
                Iterator<E> it2 = immutableListA0c.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it2), C58462jc.class, -1985266588);
                    if (ht4A0N != null && (strA0t = ht4A0N.A0t(1962741303)) != null) {
                        linkedHashSetA1B.add(C18O.A0c(strA0t));
                    }
                }
            }
            String str = graphQLInterstitialsResult.nuxID;
            if (str != null) {
                linkedHashMapA10.put(str, linkedHashSetA1B);
            }
        }
        return linkedHashMapA10;
    }
}
