package p000X;

import java.util.List;

/* renamed from: X.AtE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22882AtE {
    public static final HTZ A00(HTZ htz) {
        int i = htz.A05;
        if (AnonymousClass001.A1P(i, 13690)) {
            return null;
        }
        if (i != 13785) {
            AbstractC36971HgL.A02("BloksScreenNavbarUtils", "Navbar should be an instance of BloksScreenNavbar or BloksScreenNavbarV2");
            return null;
        }
        List<HTZ> list = (List) HTZ.A01(htz, 40);
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (HTZ htz2 : list) {
            if (htz2 != null && htz2.A05 == 13839) {
                return htz2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(HTZ htz) {
        int i;
        int i2 = htz.A05;
        if (i2 != 13675) {
            if (AbstractC22881AtD.A00(htz)) {
                if (i2 != 13690) {
                    if (i2 == 13785) {
                        i = 35;
                    } else {
                        AbstractC36971HgL.A02("BloksScreenNavbarUtils", "Navbar should be an instance of BloksScreenNavbar or BloksScreenNavbarV2");
                    }
                }
            }
            return false;
        }
        i = 38;
        return htz.getBoolean(i, false);
    }
}
