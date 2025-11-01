package p000X;

/* renamed from: X.QAq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53289QAq {
    public static long A00(C6OJ c6oj, int i, int i2) {
        c6oj.A0X(i);
        if (c6oj.A05() < 5) {
            return -9223372036854775807L;
        }
        int iA06 = c6oj.A06();
        if ((8388608 & iA06) != 0 || ((2096896 & iA06) >> 8) != i2 || (iA06 & 32) == 0 || c6oj.A0B() < 7 || c6oj.A05() < 7 || (c6oj.A0B() & 16) != 16) {
            return -9223372036854775807L;
        }
        c6oj.A0a(new byte[6], 0, 6);
        return ((r7[0] & 255) << 25) | ((r7[1] & 255) << 17) | ((r7[2] & 255) << 9) | ((r7[3] & 255) << 1) | ((255 & r7[4]) >> 7);
    }
}
