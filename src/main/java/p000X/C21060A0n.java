package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.A0n */
/* loaded from: classes5.dex */
public final class C21060A0n {
    public float A00;
    public Integer A01;
    public int[] A02;

    public C21060A0n(Integer num, int[] iArr) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A02 = iArr;
        this.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C21060A0n() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
