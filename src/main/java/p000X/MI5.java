package p000X;

/* loaded from: classes9.dex */
public enum MI5 {
    A0B(0, true),
    A0A(1, false),
    A08(2, false),
    A02(3, false),
    A05(4, false),
    A01(5, false),
    A09(6, false),
    A03(7, true),
    A0F(8, false),
    A0C(9, true),
    A04(10, false),
    A07(11, false),
    A06(12, true),
    A0E(13, false),
    A0D(14, true);

    public final boolean mEndState;
    public final MI5 mPrevState;

    MI5(int i, boolean z) {
        this.mPrevState = mi5;
        this.mEndState = z;
    }
}
