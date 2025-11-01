package p000X;

/* renamed from: X.2Gb */
/* loaded from: classes2.dex */
public final class C49502Gb {
    public static final C49502Gb $redex_init_class = null;
    public final long A00;

    static {
        AbstractC49512Gc.A04(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
    }

    public static final int A00(long j) {
        return C2H7.A00((int) j).A00(j);
    }

    public static final int A01(long j) {
        return C2H7.A00((int) (j >>> 32)).A01(j);
    }

    public static final int A02(long j) {
        return C2H7.A00((int) j).A02(j);
    }

    public static final int A03(long j) {
        return C2H7.A00((int) (j >>> 32)).A03(j);
    }

    public static String A04(long j) {
        C4A7 c4a7A00 = C2H7.A00(C18N.A02(j));
        int iA01 = c4a7A00.A01(j);
        Object objValueOf = iA01 == Integer.MAX_VALUE ? "Infinity" : Integer.valueOf(iA01);
        C4A7 c4a7A002 = C2H7.A00((int) j);
        int iA00 = c4a7A002.A00(j);
        Object objValueOf2 = iA00 != Integer.MAX_VALUE ? Integer.valueOf(iA00) : "Infinity";
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SizeConstraints[minWidth = ");
        sbA0k.append(c4a7A00.A03(j));
        sbA0k.append(", maxWidth = ");
        sbA0k.append(objValueOf);
        sbA0k.append(", minHeight = ");
        sbA0k.append(c4a7A002.A02(j));
        sbA0k.append(", maxHeight = ");
        sbA0k.append(objValueOf2);
        return C18P.A0p(sbA0k);
    }

    public static final boolean A05(long j) {
        return C2H7.A00((int) j).A00(j) != Integer.MAX_VALUE;
    }

    public static final boolean A06(long j) {
        return C2H7.A00((int) (j >>> 32)).A01(j) != Integer.MAX_VALUE;
    }

    public static final boolean A07(long j) {
        C4A7 c4a7A00 = C2H7.A00((int) j);
        return c4a7A00.A00(j) == c4a7A00.A02(j);
    }

    public static final boolean A08(long j) {
        C4A7 c4a7A00 = C2H7.A00((int) (j >>> 32));
        return c4a7A00.A01(j) == c4a7A00.A03(j);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C49502Gb) && this.A00 == ((C49502Gb) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A04(this.A00);
    }
}
