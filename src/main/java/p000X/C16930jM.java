package p000X;

/* renamed from: X.0jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16930jM {
    public static boolean A00;
    public static boolean A01;
    public static boolean A02;
    public static boolean A03;
    public static boolean A04;
    public static boolean A05;
    public static String A06;

    public static void A00() {
        AbstractC20710qO abstractC20710qO = C20800qY.A00;
        int i = A03 ? 32 : 0;
        if (A00) {
            i |= 64;
        }
        if (A05) {
            i |= 128;
        }
        if (A02) {
            i |= 256;
        }
        if (A04) {
            i |= 512;
        }
        if (A01) {
            i |= 1024;
        }
        String strValueOf = String.valueOf(i);
        if (strValueOf.equals(A06)) {
            return;
        }
        A06 = strValueOf;
        abstractC20710qO.A02(AbstractC19630oQ.A7e, EnumC20320pd.CRITICAL_REPORT, strValueOf);
    }
}
