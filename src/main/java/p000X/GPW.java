package p000X;

/* loaded from: classes7.dex */
public final class GPW {
    public final C273418w A00 = ECG.A0G();

    public static final void A00(C2R7 c2r7, GPW gpw) {
        c2r7.A0E("pigeon_reserved_keyword_module", "edit_profile_options");
        C35291fi c35291fiA08 = ECH.A08(gpw.A00);
        if (EPZ.A00 == null) {
            synchronized (EPZ.class) {
                if (EPZ.A00 == null) {
                    EPZ.A00 = new EPZ(c35291fiA08);
                }
            }
        }
        EPZ.A00.A03(c2r7);
    }

    public static void A01(GPW gpw, String str) {
        A00(new C2R7(str), gpw);
    }
}
