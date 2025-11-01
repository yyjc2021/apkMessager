package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SIK extends SgI {
    public static final C273418w A00 = C273518x.A00(67762);

    public SIK(int i, String str, String str2) {
        this.A00 = i;
        this.A02 = str;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
