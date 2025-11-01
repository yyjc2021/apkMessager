package p000X;

import java.util.ArrayList;
import java.util.Random;

/* renamed from: X.3pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81023pX {
    public static final Random A0A = new Random();
    public long A02;
    public long A03;
    public C1MV A04;
    public String A05;
    public final C81003pV A08;
    public final C81013pW A09;
    public String A07 = Integer.toString(Math.abs(A0A.nextInt()), 36);
    public int A01 = -1;
    public int A00 = 0;
    public int[] A06 = null;

    public C81023pX(C81003pV c81003pV, C81013pW c81013pW, C1MV c1mv) {
        this.A08 = c81003pV;
        this.A09 = c81013pW;
        this.A04 = c1mv;
    }

    public static C95134cq A00(C81023pX c81023pX, int i, long j) {
        if (c81023pX.A06 == null) {
            return null;
        }
        long j2 = c81023pX.A03;
        long j3 = c81023pX.A02;
        long jMin = j > j2 ? Math.min(64L, (j - j3) + 1) : (j2 - j3) + 1;
        C95134cq c95134cq = new C95134cq(c81023pX.A09);
        int[] iArr = c81023pX.A06;
        long j4 = (int) jMin;
        long j5 = c81023pX.A02;
        long j6 = c81023pX.A00;
        long j7 = c81023pX.A01;
        String str = c81023pX.A07;
        String str2 = c81023pX.A05;
        String str3 = i == 3 ? "clock_change" : null;
        C18O.A1N(iArr, 0, str);
        C56332fO c56332fO = c95134cq.A00;
        if (c56332fO.A00.isSampled()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (int i2 : iArr) {
                C18N.A1R(arrayListA0t, i2);
            }
            c56332fO.A0D("tos_array", arrayListA0t);
            c56332fO.A0B("tos_len", Long.valueOf(j4));
            c56332fO.A0B(AnonymousClass000.A00(264), Long.valueOf(j5));
            c56332fO.A0B("tos_cum", Long.valueOf(j6));
            c56332fO.A0B("tos_seq", Long.valueOf(j7));
            c56332fO.A0C("tos_id", str);
            c56332fO.A0C(C18M.A00(2136), str2);
            if (str3 != null) {
                c56332fO.A0C("trigger", str3);
            }
        }
        return c95134cq;
    }
}
