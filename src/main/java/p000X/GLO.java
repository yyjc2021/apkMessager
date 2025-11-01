package p000X;

/* loaded from: classes7.dex */
public final class GLO {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final InterfaceC12540aG A00(GLO glo) {
        return C273418w.A03(glo.A00);
    }

    public final void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2040));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("qr_unique_id", str);
            c62112rgA0A.A6X("target_user_id", C18O.A0c(str2));
            c62112rgA0A.Beo();
        }
    }

    public final void A02(String str, String str2, String str3) {
        C18P.A1I(str, str2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "qr_code_thread_id_open_fail");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("qr_unique_id", str);
            c62112rgA0A.A6X("target_user_id", C18O.A0c(str2));
            AbstractC165617oR.A13(c62112rgA0A, str3);
        }
    }

    public final void A03(String str, String str2, String str3) {
        C24750yX.A0I(str, str2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(2039));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("qr_unique_id", str);
            c62112rgA0A.A6X("target_user_id", C18O.A0c(str2));
            AbstractC165617oR.A13(c62112rgA0A, str3);
        }
    }

    public final void A04(boolean z, String str) {
        C24750yX.A0G(str, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), z ? "qr_code_camera_access_settings_dialog_allow" : "qr_code_camera_access_consent_dialog_allow");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("qr_unique_id", str);
            c62112rgA0A.Beo();
        }
    }
}
