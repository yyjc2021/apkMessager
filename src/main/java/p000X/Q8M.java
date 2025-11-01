package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q8M {
    public static final C52872Pus A00(String str) {
        String str2;
        int i;
        if ("high".equalsIgnoreCase(str)) {
            str2 = null;
            i = 8;
        } else if ("main".equalsIgnoreCase(str)) {
            str2 = null;
            i = 2;
        } else {
            if (!"baseline".equalsIgnoreCase(str)) {
                return null;
            }
            str2 = null;
            i = 1;
        }
        Pfp pfp = Pfp.A0B;
        C52872Pus c52872Pus = new C52872Pus();
        c52872Pus.A01 = i;
        c52872Pus.A00 = 256;
        c52872Pus.A02 = pfp;
        c52872Pus.A04 = false;
        c52872Pus.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52872Pus;
    }
}
