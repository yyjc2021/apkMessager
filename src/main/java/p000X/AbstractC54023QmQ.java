package p000X;

/* renamed from: X.QmQ */
/* loaded from: classes10.dex */
public abstract class AbstractC54023QmQ {
    public static int A03(int i) {
        return PPN.A00(i << 3);
    }

    public static int A04(RKR rkr) {
        int iA02 = rkr.A02();
        return PPN.A00(iA02) + iA02;
    }

    public static void A05(PPN ppn, int i) {
        ppn.A05((i << 3) | 2);
    }

    public static void A06(PPN ppn, int i, int i2) throws C52144Pcu {
        ppn.A05((i << 3) | 5);
        ppn.A04(i2);
    }

    public static void A07(PPN ppn, int i, long j) throws C52144Pcu {
        ppn.A05((i << 3) | 1);
        ppn.A08(j);
    }

    public static void A08(PPN ppn, int i, long j) throws C52144Pcu {
        ppn.A05(i << 3);
        ppn.A09(j);
    }
}
