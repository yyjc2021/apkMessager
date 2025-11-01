package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;

/* renamed from: X.Fq2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33463Fq2 {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C38050I5r A00(GraphQLResult graphQLResult) {
        Class cls;
        int i;
        int i2;
        TreeJNI treeJNIA0N;
        HT4 ht4A0O;
        Object obj = ((AbstractC1519679d) graphQLResult).A03;
        HT4 ht4 = (HT4) obj;
        if (ht4 == null || ht4.A0T(C31478EnJ.class, 974580420) == null) {
            return null;
        }
        C24750yX.A0F(obj);
        HT4 ht4A0N = AbstractC22353AkE.A0N(ht4, C31478EnJ.class, 974580420);
        C24750yX.A0F(ht4A0N);
        HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0N, C31475EnG.class, -1523556120, 2479791, -1598612265);
        if (ht4A0O2 != null) {
            cls = C31474EnF.class;
            i = 527777006;
            i2 = -1788489720;
            if (ht4A0O2.A0L(-1788489720, cls, 527777006) != null) {
                treeJNIA0N = ht4A0N.A0W(C31475EnG.class, -1523556120, 2479791, -1598612265);
            } else {
                HT4 ht42 = (HT4) ht4A0N.A0N(C31477EnI.class, 322507072);
                if (ht42 == null) {
                    return null;
                }
                cls = C31476EnH.class;
                i = 1719623070;
                i2 = -1788489720;
                if (ht42.A0L(-1788489720, cls, 1719623070) == null) {
                    return null;
                }
                treeJNIA0N = ht4A0N.A0N(C31477EnI.class, 322507072);
            }
        }
        HT4 ht43 = (HT4) treeJNIA0N;
        C24750yX.A0F(ht43);
        HT4 ht4A0K = AbstractC165647oU.A0K(ECI.A0I(ht43, cls, i2, i), C31481EnM.class, -429583240, 768596600);
        if (ht4A0K == null || AbstractC165607oQ.A0x(ht4A0K, C31480EnL.class, 890675881, 1170532522).isEmpty() || (ht4A0O = AbstractC22353AkE.A0O(AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0K, C31480EnL.class, 890675881, 1170532522), 0), C31479EnK.class, -2129545687, -1467433488, 1459019208)) == null) {
            return null;
        }
        return (C38050I5r) ht4A0O.A0L(-1681472806, C38050I5r.class, 1157416467);
    }
}
