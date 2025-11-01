package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes7.dex */
public abstract class GSR {
    public static final Comparator A00 = new C36129HFt(0);

    public static C30891Edg A00(EnumC36231hP enumC36231hP, ImmutableList immutableList) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C30891Edg c30891Edg = (C30891Edg) it.next();
            HT4 ht4A0N = AbstractC22353AkE.A0N(c30891Edg, C31642Eq5.class, -212466043);
            Preconditions.checkNotNull(ht4A0N);
            if (AbstractC29281Ij.A0B(ht4A0N.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730), C3KB.A01(enumC36231hP))) {
                return c30891Edg;
            }
        }
        return null;
    }

    public static C3IA A01(EnumC36231hP enumC36231hP, ImmutableList immutableList, String str, long j) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = immutableList.size();
        int i = 0;
        if (size > 10000) {
            C18960nH.A0P(C18M.A00(793), "Received too many scores (%d) of type %s", Integer.valueOf(size), enumC36231hP.toString());
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
        Collections.sort(arrayListA0v, A00);
        while (i < size && i < 10000) {
            C31638Eq1 c31638Eq1A0w = ((C31639Eq2) arrayListA0v.get(i)).A0w();
            Preconditions.checkNotNull(c31638Eq1A0w);
            C30890Edf c30890EdfA0w = c31638Eq1A0w.A0w();
            i++;
            builder.add((Object) new C4LD(C3KB.A00(c30890EdfA0w.A0u(GraphQLStringDefUtil.A00(), "GraphQLMNetContactItemType")), enumC36231hP, c30890EdfA0w.A0t(-147132913), (float) c30890EdfA0w.getDoubleValue(1581128895), i));
        }
        return new C3IA(enumC36231hP, builder.build(), str, j);
    }

    public static ImmutableList A02(GraphQLResult graphQLResult) {
        Preconditions.checkNotNull(graphQLResult);
        HT4 ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03;
        Preconditions.checkNotNull(ht4);
        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C30893Edi.class, -1892941202);
        Preconditions.checkNotNull(ht4A0F);
        HT4 ht4A0J = C18N.A0J(ht4A0F, C30892Edh.class, 1432815320, -843292644);
        Preconditions.checkNotNull(ht4A0J);
        ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J, C30891Edg.class, -734024658);
        Preconditions.checkArgument(C0DB.A00(immutableListA0q));
        return immutableListA0q;
    }

    public static ImmutableList A03(EnumC36231hP enumC36231hP, ImmutableList immutableList) {
        C30891Edg c30891EdgA00 = A00(enumC36231hP, immutableList);
        if (c30891EdgA00 == null) {
            throw new C79323mO(AnonymousClass001.A0Z(enumC36231hP, "Edge could not be found for score type: ", AnonymousClass001.A0k()));
        }
        C31642Eq5 c31642Eq5 = (C31642Eq5) c30891EdgA00.A0T(C31642Eq5.class, -212466043);
        Preconditions.checkNotNull(c31642Eq5);
        C31641Eq4 c31641Eq4A0w = c31642Eq5.A0w();
        Preconditions.checkNotNull(c31641Eq4A0w);
        C31640Eq3 c31640Eq3A0w = c31641Eq4A0w.A0w();
        Preconditions.checkNotNull(c31640Eq3A0w);
        return c31640Eq3A0w.A0w();
    }

    public static String A04(EnumC36231hP enumC36231hP, ImmutableList immutableList) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C31642Eq5.class, -212466043);
            Preconditions.checkNotNull(ht4A0N);
            if (AbstractC29281Ij.A0B(ht4A0N.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730), C3KB.A01(enumC36231hP))) {
                String strA0t = ht4A0N.A0t(37109963);
                Preconditions.checkNotNull(strA0t);
                return strA0t;
            }
        }
        throw AnonymousClass002.A05(enumC36231hP, "RequestId could not be found for score type: ", AnonymousClass001.A0k());
    }
}
