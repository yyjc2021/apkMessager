package p000X;

/* renamed from: X.GKe */
/* loaded from: classes7.dex */
public final class C34368GKe {
    public final C35291fi A00 = (C35291fi) C272118f.A01(65723);

    private final void A00(C2R7 c2r7) {
        c2r7.A0E("pigeon_reserved_keyword_module", "mswitch_accounts");
        C35291fi c35291fi = this.A00;
        if (C30486EPr.A00 == null) {
            synchronized (C30486EPr.class) {
                if (C30486EPr.A00 == null) {
                    C30486EPr.A00 = new C30486EPr(c35291fi);
                }
            }
        }
        C30486EPr.A00.A03(c2r7);
    }

    public final void A01(String str) {
        A00(ECF.A0H(str));
    }

    public final void A02(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        C2R7 c2r7A0H = ECF.A0H(AbstractC10760Rg.A0Z(str2, str));
        if (str3 != null) {
            c2r7A0H.A0E("extra", str3);
        }
        A00(c2r7A0H);
    }
}
