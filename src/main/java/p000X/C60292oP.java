package p000X;

/* renamed from: X.2oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60292oP {
    public final C57662i9 A00;
    public final C0Js A01;

    public C60292oP(C0Js c0Js, C57662i9 c57662i9) {
        this.A00 = c57662i9;
        this.A01 = c0Js;
    }

    public void A00(long j, long j2) {
        if (j >= 20000 && j2 >= 20) {
            int iMin = (int) Math.min(j / 10000, j2 / 10);
            long j3 = iMin;
            long j4 = j / j3;
            long j5 = j2 / j3;
            int i = iMin - 1;
            while (i > 0) {
                if ((j4 >= 10000 && j5 >= 10) || (j4 >= 50000 && j5 > 0)) {
                    this.A00.A04(j4, j5);
                }
                i--;
                j -= j4;
                j2 -= j5;
            }
        }
        if ((j < 10000 || j2 < 10) && ((j < 50000 || j2 <= 0) && (j < 10000 || j2 <= 0))) {
            return;
        }
        this.A00.A04(j, j2);
    }
}
