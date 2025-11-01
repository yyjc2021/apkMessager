package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Fp0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33400Fp0 {
    public static final H68 A00(HRZ hrz, C32819Fcg c32819Fcg, String str, int i, int i2) {
        H67 h67 = new H67();
        h67.A02 = c32819Fcg;
        h67.A00 = i;
        h67.A01 = hrz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        H69 h69 = new H69();
        h69.A02 = c32819Fcg;
        h69.A03 = str;
        h69.A01 = hrz;
        h69.A00 = C273318u.A01(c32819Fcg.A00, 66203);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        H66 h66 = new H66();
        h66.A01 = c32819Fcg;
        h66.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        H68 h68 = new H68();
        h68.A01 = h67;
        h68.A02 = h69;
        h68.A00 = h66;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return h68;
    }
}
