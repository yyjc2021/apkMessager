package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.QAj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53282QAj {
    public static C52502PoU A00(C6OJ c6oj) {
        c6oj.A0Y(1);
        int iA0D = c6oj.A0D();
        long j = c6oj.A01 + iA0D;
        int i = iA0D / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long jA0K = c6oj.A0K();
            if (jA0K == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jA0K;
            jArrCopyOf2[i2] = c6oj.A0K();
            c6oj.A0Y(2);
            i2++;
        }
        c6oj.A0Y((int) (j - c6oj.A01));
        C52502PoU c52502PoU = new C52502PoU();
        c52502PoU.A01 = jArrCopyOf;
        c52502PoU.A00 = jArrCopyOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52502PoU;
    }
}
