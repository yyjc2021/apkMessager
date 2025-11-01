package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SmS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57388SmS {
    public static final TGF A00(int i) {
        int i2;
        if (i == 1) {
            i2 = 2;
        } else if (i == 2) {
            i2 = 1;
        } else if (i == 17) {
            i2 = 3;
        } else if (i == 33) {
            i2 = 5;
        } else if (i == 66) {
            i2 = 4;
        } else {
            if (i != 130) {
                return null;
            }
            i2 = 6;
        }
        TGF tgf = new TGF();
        tgf.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tgf;
    }
}
