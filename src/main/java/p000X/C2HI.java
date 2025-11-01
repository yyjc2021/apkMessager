package p000X;

/* renamed from: X.2HI, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2HI {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(float f, int i, int i2, long j) {
        long jA04;
        if (C49502Gb.A06(j)) {
            int iA03 = C49502Gb.A03(j);
            if (i > C49502Gb.A01(j) || iA03 > i) {
                jA04 = j;
            } else {
                int iA032 = C2H7.A00((int) (j >>> 32)).A03(j);
                C4A7 c4a7A00 = C2H7.A00((int) j);
                jA04 = AbstractC49512Gc.A04(iA032, i, c4a7A00.A02(j), c4a7A00.A00(j));
            }
        }
        if (C49502Gb.A05(j)) {
            int iA02 = C49502Gb.A02(j);
            if (i2 <= C49502Gb.A00(j) && iA02 <= i2) {
                C4A7 c4a7A002 = C2H7.A00((int) (jA04 >>> 32));
                jA04 = AbstractC49512Gc.A04(c4a7A002.A03(jA04), c4a7A002.A01(jA04), C2H7.A00((int) jA04).A02(jA04), i2);
            }
        }
        return A01(f, jA04);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[PHI: r3
      0x0058: PHI (r3v5 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:56:0x00b9, B:46:0x00a4, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be A[PHI: r5
      0x00be: PHI (r5v3 int) = (r5v0 int), (r5v2 int), (r5v0 int) binds: [B:54:0x00b3, B:52:0x00b0, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A01(float f, long j) {
        int iA03;
        if (f <= 0.0f || Float.isNaN(f) || Float.isInfinite(f)) {
            return C2HK.A01;
        }
        boolean zA06 = C49502Gb.A06(j);
        if (!zA06 && !C49502Gb.A05(j)) {
            return C2HJ.A00(C49502Gb.A03(j), C49502Gb.A02(j));
        }
        int iA01 = C49502Gb.A01(j);
        int iCeil = (int) Math.ceil(iA01 / f);
        int iA00 = C49502Gb.A00(j);
        int iCeil2 = (int) Math.ceil(iA00 * f);
        boolean zA08 = C49502Gb.A08(j);
        if (zA08 || !zA06 || C49502Gb.A07(j) || !C49502Gb.A05(j)) {
            if (zA08) {
                iCeil2 = iA01;
                if (C49502Gb.A05(j) && iCeil > iA00) {
                    iCeil = iA00;
                }
            } else if (C49502Gb.A07(j)) {
                iCeil = iA00;
                if (zA06 && iCeil2 > iA01) {
                    iCeil2 = iA01;
                }
            } else if (!zA06) {
                if (!C49502Gb.A05(j)) {
                    iCeil = 0;
                    iCeil2 = 0;
                }
            }
        } else if (iCeil > iA00) {
        }
        int iA02 = Integer.MAX_VALUE;
        if (iCeil2 == Integer.MAX_VALUE) {
            iA03 = Integer.MAX_VALUE;
        } else {
            iA03 = C49502Gb.A03(j);
            int iMin = Math.min(iA01, AbstractC49512Gc.A01(j));
            if (iA03 > iMin) {
                iA03 = AbstractC066207a.A02(iCeil2, iA03, iMin);
            } else if (iCeil2 >= iA03) {
                iA03 = iCeil2;
                if (iCeil2 > iMin) {
                    iA03 = iMin;
                }
            }
        }
        if (iCeil != Integer.MAX_VALUE) {
            iA02 = C49502Gb.A02(j);
            int iMin2 = Math.min(iA00, AbstractC49512Gc.A00(j));
            if (iA02 > iMin2) {
                iA02 = AbstractC066207a.A02(iCeil, iA02, iMin2);
            } else if (iCeil >= iA02) {
                iA02 = iCeil;
                if (iCeil > iMin2) {
                    iA02 = iMin2;
                }
            }
        }
        return C2HJ.A00(iA03, iA02);
    }

    public static final long A02(int i, long j, int i2) {
        boolean zA06 = C49502Gb.A06(j);
        if (!zA06 && !C49502Gb.A05(j)) {
            return C2HJ.A00(Math.max(C49502Gb.A03(j), i), Math.max(C49502Gb.A02(j), i2));
        }
        if (zA06) {
            i = C49502Gb.A01(j);
        }
        if (C49502Gb.A05(j)) {
            i2 = C49502Gb.A00(j);
        }
        return C2HJ.A00(i, i2);
    }

    public static final long A03(long j) {
        return (C49502Gb.A08(j) && C49502Gb.A07(j)) ? C2HJ.A00(C49502Gb.A01(j), C49502Gb.A00(j)) : C2HK.A01;
    }
}
