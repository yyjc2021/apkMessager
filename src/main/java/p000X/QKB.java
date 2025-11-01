package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QKB {
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05 = 0;
    public int A00 = 0;

    public QKB(int i, int i2, int i3, int i4) {
        this.A02 = i;
        this.A01 = i2;
        this.A04 = i3;
        this.A03 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
