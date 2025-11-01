package p000X;

/* loaded from: classes8.dex */
public final class JVZ {
    public final /* synthetic */ C41793Jng A00;

    public JVZ(C41793Jng c41793Jng) {
        this.A00 = c41793Jng;
    }

    public void A00() {
        C41793Jng c41793Jng = this.A00;
        c41793Jng.A0e.AHf(new C39007Ief(c41793Jng, 4), c41793Jng.A0q);
        if (C24750yX.areEqual(c41793Jng.A0k, "qr_code")) {
            GLO glo = c41793Jng.A0a;
            boolean z = c41793Jng.A0p;
            String str = c41793Jng.A0l;
            C24750yX.A0G(str, 1);
            C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), z ? "qr_code_camera_access_settings_dialog_view" : "qr_code_camera_access_consent_dialog_view");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("qr_unique_id", str);
                c62112rgA0A.Beo();
            }
        }
    }
}
