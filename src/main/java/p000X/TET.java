package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TET {
    public AnonymousClass033 A00 = new AnonymousClass033(10);

    public TET() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final long[] A00() {
        AnonymousClass033 anonymousClass033 = this.A00;
        int iA01 = anonymousClass033.A01();
        long[] jArr = new long[iA01];
        for (int i = 0; i < iA01; i++) {
            jArr[i] = anonymousClass033.A03(i);
        }
        return jArr;
    }
}
