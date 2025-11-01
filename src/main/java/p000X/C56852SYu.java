package p000X;

/* renamed from: X.SYu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56852SYu extends Exception {
    public final SUT error;

    public C56852SYu(int i) {
        this.error = (i < 1 || i >= 20) ? SUT.UNKNOWN_ERROR_CODE : SUT.values()[i];
    }

    public static String A00(C56852SYu c56852SYu) {
        StringBuilder sb = new StringBuilder();
        sb.append("VestaClientException: ");
        sb.append(c56852SYu.error);
        return sb.toString();
    }

    public static void A01(THN thn, C56852SYu c56852SYu) {
        SUT sut = c56852SYu.error;
        thn.A06(sut.name(), sut.ordinal());
    }

    public static void A02(THA tha, C56852SYu c56852SYu) {
        SUT sut = c56852SYu.error;
        tha.A04(sut.name(), sut.ordinal());
    }

    public static void A03(C56852SYu c56852SYu, String str, String str2) {
        C18960nH.A0H(str2, AbstractC10760Rg.A0Z(str, c56852SYu.error.name()), c56852SYu);
    }
}
