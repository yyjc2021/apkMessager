package p000X;

/* renamed from: X.2EP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2EP implements C4C6 {
    @Override // p000X.C4C6
    public double BLC(C4K0 c4k0) {
        int iOrdinal = c4k0.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 5 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return 1.0d;
            }
            AbstractC17300kB.A0C("NativeMemoryCacheTrimStrategy", "unknown trim type: %s", c4k0);
        }
        return 0.0d;
    }
}
