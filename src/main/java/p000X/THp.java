package p000X;

/* loaded from: classes11.dex */
public abstract class THp {
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(int i, int i2, int i3, int i4) {
        int iMin;
        int i5;
        int i6 = 262142;
        int iMin2 = Math.min(i3, 262142);
        if (i4 != Integer.MAX_VALUE) {
            iMin = Math.min(i4, 262142);
            i5 = iMin;
            if (iMin == Integer.MAX_VALUE) {
            }
            if (i5 >= 8191) {
                if (i5 < 32767) {
                    i6 = 65534;
                } else if (i5 < 65535) {
                    i6 = 32766;
                } else {
                    if (i5 >= 262143) {
                        throw AbstractC10760Rg.A05("Can't represent a size of ", " in Constraints", i5);
                    }
                    i6 = 8190;
                }
            }
            return TVn.A05(Math.min(i6, i), i2 != Integer.MAX_VALUE ? Math.min(i6, i2) : Integer.MAX_VALUE, iMin2, iMin);
        }
        iMin = Integer.MAX_VALUE;
        i5 = iMin2;
        if (i5 >= 8191) {
        }
        return TVn.A05(Math.min(i6, i), i2 != Integer.MAX_VALUE ? Math.min(i6, i2) : Integer.MAX_VALUE, iMin2, iMin);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A01(int i, int i2, int i3, int i4) {
        int iMin;
        int i5;
        int i6 = 262142;
        int iMin2 = Math.min(i, 262142);
        if (i2 != Integer.MAX_VALUE) {
            iMin = Math.min(i2, 262142);
            i5 = iMin;
            if (iMin == Integer.MAX_VALUE) {
            }
            if (i5 >= 8191) {
                if (i5 < 32767) {
                    i6 = 65534;
                } else if (i5 < 65535) {
                    i6 = 32766;
                } else {
                    if (i5 >= 262143) {
                        throw AbstractC10760Rg.A05("Can't represent a size of ", " in Constraints", i5);
                    }
                    i6 = 8190;
                }
            }
            return TVn.A05(iMin2, iMin, Math.min(i6, i3), i4 != Integer.MAX_VALUE ? Math.min(i6, i4) : Integer.MAX_VALUE);
        }
        iMin = Integer.MAX_VALUE;
        i5 = iMin2;
        if (i5 >= 8191) {
        }
        return TVn.A05(iMin2, iMin, Math.min(i6, i3), i4 != Integer.MAX_VALUE ? Math.min(i6, i4) : Integer.MAX_VALUE);
    }
}
