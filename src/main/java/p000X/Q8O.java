package p000X;

import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class Q8O {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C54044Qmv c54044Qmv, C54044Qmv c54044Qmv2) {
        boolean z;
        PfR pfR = PfR.A05;
        if (AbstractC54086QoK.A0C(c54044Qmv.A0E(pfR), c54044Qmv2.A0E(pfR))) {
            z = C24750yX.areEqual(c54044Qmv.A0C(pfR), c54044Qmv2.A0C(pfR)) ^ true;
        }
        if (!z) {
            PfR pfR2 = PfR.A02;
            HashMap mapA0E = c54044Qmv.A0E(pfR2);
            HashMap mapA0E2 = c54044Qmv2.A0E(pfR2);
            if (mapA0E == null) {
                if (mapA0E2 == null) {
                    return true;
                }
            } else if (mapA0E2 != null && mapA0E.size() == mapA0E2.size()) {
                Iterator itA0t = C18O.A0t(mapA0E);
                while (itA0t.hasNext()) {
                    Object next = itA0t.next();
                    C53778Qax c53778Qax = (C53778Qax) mapA0E.get(next);
                    C53778Qax c53778Qax2 = (C53778Qax) mapA0E2.get(next);
                    if (c53778Qax == null || c53778Qax2 == null || !C24750yX.areEqual(c53778Qax.A02, c53778Qax2.A02) || !AnonymousClass001.A0v(c53778Qax.A04).equals(AnonymousClass001.A0v(c53778Qax2.A04)) || !AnonymousClass001.A0v(c53778Qax.A06).equals(AnonymousClass001.A0v(c53778Qax2.A06)) || c53778Qax.A01 != c53778Qax2.A01 || c53778Qax.A00 != c53778Qax2.A00) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
