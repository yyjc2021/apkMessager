package p000X;

/* renamed from: X.SjN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57236SjN {
    public TA0 A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int[] A00() {
        TRt tRt = this.A00.A00;
        int[] iArr = tRt.A0D;
        if (iArr != null) {
            return iArr;
        }
        int i = tRt.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(TRt.A00(tRt) ? 1 : 0);
            int i3 = A1N;
            if (TRt.A01(tRt)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (TRt.A02(tRt)) {
                i4 = i3 + 1;
            }
            tRt.A00 = i4;
            i2 = i4;
        }
        int[] iArr2 = new int[i2];
        boolean zA1W = AbstractC56224RyX.A1W(iArr2, TRt.A00(tRt) ? 1 : 0);
        ?? r2 = zA1W;
        if (TRt.A01(tRt)) {
            int i5 = (zA1W ? 1 : 0) + 1;
            iArr2[zA1W ? 1 : 0] = 2;
            r2 = i5;
        }
        if (TRt.A02(tRt)) {
            iArr2[r2] = 3;
        }
        tRt.A0D = iArr2;
        return iArr2;
    }
}
