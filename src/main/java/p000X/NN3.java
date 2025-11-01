package p000X;

/* loaded from: classes9.dex */
public final class NN3 {
    public int A00;
    public C89744Gn A01;
    public Exception A02;
    public Integer A03;
    public String A04;
    public String A05;

    public NN3(C89744Gn c89744Gn, Integer num, String str, String str2, int i) {
        this.A01 = c89744Gn;
        this.A05 = str2;
        this.A03 = num;
        this.A00 = i;
        this.A04 = str;
        this.A02 = null;
    }

    public NN3(C48162Muw c48162Muw) {
        this.A01 = c48162Muw.A01;
        this.A05 = c48162Muw.A05;
        this.A03 = c48162Muw.A03;
        this.A00 = c48162Muw.A00;
        this.A04 = c48162Muw.A04;
        this.A02 = c48162Muw.A02;
    }

    public static void A00(C0M4 c0m4, C89744Gn c89744Gn, String str, int i) {
        ((C40910JXn) c0m4.get()).A00(new NN3(c89744Gn, C0RG.A0u, null, str, -1));
        if (i != 0) {
            ((C40910JXn) c0m4.get()).A00(new NN3(c89744Gn, C0RG.A1G, null, str, -1));
        }
    }

    public static void A01(C89744Gn c89744Gn, C40910JXn c40910JXn, Integer num, String str, String str2) {
        c40910JXn.A00(new NN3(c89744Gn, num, str, str2, -1));
    }
}
