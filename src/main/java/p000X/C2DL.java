package p000X;

/* renamed from: X.2DL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2DL implements C4C6 {
    @Override // p000X.C4C6
    public double BLC(C4K0 c4k0) {
        C24750yX.A0G(c4k0, 0);
        int iOrdinal = c4k0.ordinal();
        if (iOrdinal == 0) {
            return C4K0.A03.mSuggestedTrimRatio;
        }
        if (iOrdinal == 5 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return 1.0d;
        }
        AbstractC17300kB.A0C("BitmapMemoryCacheTrimStrategy", "unknown trim type: %s", c4k0);
        return 0.0d;
    }
}
