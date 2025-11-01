package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.56d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1082156d {
    public static final Set A00(String str, Set set, Set set2) {
        C24750yX.A0G(set, 0);
        C24750yX.A0G(set2, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            EnumC1081956b enumC1081956b = (EnumC1081956b) it.next();
            ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(set2, 10));
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                EnumC1082056c enumC1082056c = (EnumC1082056c) it2.next();
                String strA00 = str;
                C24750yX.A0G(enumC1081956b, 0);
                C24750yX.A0G(enumC1082056c, 1);
                if (str == null) {
                    int iOrdinal = enumC1081956b.ordinal();
                    strA00 = AbstractC22351AkC.A00(67);
                    switch (iOrdinal) {
                        case 0:
                        case 1:
                        case 6:
                        case 8:
                            break;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 10:
                        case 12:
                        case 13:
                        case 14:
                            strA00 = "content_provider";
                            break;
                        case 9:
                        case 11:
                        default:
                            strA00 = "";
                            break;
                    }
                }
                arrayList2.add(new C1082256e(null, C03S.A01(new C03R("resolver_type", strA00)), enumC1081956b, enumC1082056c));
            }
            AbstractC11850Vz.A05(arrayList2, arrayList);
        }
        return AbstractC12100Xa.A0x(arrayList);
    }
}
