package p000X;

import com.facebook.forker.Process;

/* renamed from: X.0ln */
/* loaded from: classes.dex */
public abstract class AbstractC18180ln extends AbstractC18190lo {
    public static final Integer A0e(String str) {
        C24750yX.A0G(str, 0);
        return A0f(str, 10);
    }

    public static final Integer A0f(String str, int i) {
        boolean z;
        int i2;
        int i3;
        C24750yX.A0G(str, 0);
        int length = str.length();
        if (length != 0) {
            int i4 = 0;
            char cCharAt = str.charAt(0);
            int iA00 = C24750yX.A00(cCharAt, 48);
            int i5 = Process.WAIT_RESULT_STOPPED;
            if (iA00 < 0) {
                i2 = 1;
                if (length != 1) {
                    if (cCharAt == '+') {
                        z = false;
                    } else if (cCharAt == '-') {
                        i5 = Integer.MIN_VALUE;
                        z = true;
                    }
                }
            } else {
                z = false;
                i2 = 0;
            }
            int i6 = -59652323;
            while (i2 < length) {
                int iDigit = Character.digit((int) str.charAt(i2), i);
                if (iDigit >= 0 && ((i4 >= i6 || (i6 == -59652323 && i4 >= (i6 = i5 / i))) && (i3 = i4 * i) >= i5 + iDigit)) {
                    i4 = i3 - iDigit;
                    i2++;
                }
            }
            return z ? Integer.valueOf(i4) : Integer.valueOf(-i4);
        }
        return null;
    }

    public static final Long A0g(String str) {
        C24750yX.A0G(str, 0);
        return A0h(str, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0058 A[PHI: r11
      0x0058: PHI (r11v2 long) = (r11v1 long), (r11v3 long) binds: [B:135:0x004a, B:139:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long A0h(String str, int i) {
        boolean z;
        C24750yX.A0G(str, 0);
        int length = str.length();
        if (length != 0) {
            int i2 = 0;
            char cCharAt = str.charAt(0);
            long j = -9223372036854775807L;
            if (C24750yX.A00(cCharAt, 48) < 0) {
                z = true;
                if (length != 1) {
                    if (cCharAt == '+') {
                        i2 = 1;
                        z = false;
                        long j2 = 0;
                        long j3 = -256204778801521550L;
                        while (i2 < length) {
                        }
                        if (z) {
                        }
                    } else if (cCharAt == '-') {
                        j = Long.MIN_VALUE;
                        i2 = 1;
                        long j22 = 0;
                        long j32 = -256204778801521550L;
                        while (i2 < length) {
                            int iDigit = Character.digit((int) str.charAt(i2), i);
                            if (iDigit >= 0) {
                                if (j22 >= j32) {
                                    long j4 = j22 * i;
                                    long j5 = iDigit;
                                    if (j4 >= j5 + j) {
                                        j22 = j4 - j5;
                                        i2++;
                                    }
                                } else if (j32 == -256204778801521550L) {
                                    j32 = j / i;
                                    if (j22 < j32) {
                                    }
                                }
                            }
                        }
                        return z ? Long.valueOf(j22) : Long.valueOf(-j22);
                    }
                }
            } else {
                z = false;
                long j222 = 0;
                long j322 = -256204778801521550L;
                while (i2 < length) {
                }
                if (z) {
                }
            }
        }
        return null;
    }

    public static final void A0i(String str) {
        throw new NumberFormatException(AbstractC10760Rg.A0a("Invalid number format: '", str, '\''));
    }
}
