package p000X;

/* renamed from: X.QmR */
/* loaded from: classes10.dex */
public abstract class AbstractC54024QmR {
    public static int A02(int i) {
        return C51995PRk.A00(i << 3);
    }

    public static int A03(RKS rks) {
        int iA02 = rks.A02();
        return C51995PRk.A00(iA02) + iA02;
    }

    public static void A04(C51995PRk c51995PRk, int i) {
        c51995PRk.A04((i << 3) | 2);
    }

    public static void A05(C51995PRk c51995PRk, int i, int i2) {
        c51995PRk.A04((i << 3) | 5);
        c51995PRk.A03(i2);
    }

    public static void A06(C51995PRk c51995PRk, int i, long j) {
        c51995PRk.A04((i << 3) | 1);
        c51995PRk.A07(j);
    }

    public static void A07(C51995PRk c51995PRk, int i, long j) {
        c51995PRk.A04(i << 3);
        c51995PRk.A08(j);
    }
}
