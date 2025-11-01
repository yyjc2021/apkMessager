package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.MwP, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48225MwP {
    public final List A00(GraphQLResult graphQLResult) {
        HT4 ht4A0F;
        HT4 ht4A0J;
        C45923LmV c45923LmV;
        if (graphQLResult == null) {
            return C17700kr.A00;
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03;
        long j = ((AbstractC1519679d) graphQLResult).A00;
        if (ht4 == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, C45713Lit.class, 1882156108)) == null || (ht4A0J = C18N.A0J(ht4A0F, C45712Lis.class, 439334807, 1985024754)) == null) {
            return null;
        }
        ImmutableList immutableListA0b = ht4A0J.A0b(1464603988, C45711Lir.class);
        C24750yX.A0C(immutableListA0b);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA0b);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(c4ggA0e), C45710Liq.class, 319407007);
            if (ht4A0N != null && (c45923LmV = (C45923LmV) AbstractC165607oQ.A0H(ht4A0N, C45923LmV.class, 1989452436, 1709685376)) != null) {
                c45923LmV.A0t(-1034039159);
                String strA0t = c45923LmV.A0t(-1034039159);
                int intValue = c45923LmV.getIntValue(3492908);
                int intValue2 = c45923LmV.getIntValue(-231897133);
                C49529Nq3 c49529Nq3 = new C49529Nq3();
                c49529Nq3.A03 = c45923LmV;
                c49529Nq3.A02 = j;
                c49529Nq3.A04 = strA0t;
                c49529Nq3.A01 = intValue;
                c49529Nq3.A00 = intValue2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c49529Nq3);
            }
        }
        return builder.build();
    }
}
