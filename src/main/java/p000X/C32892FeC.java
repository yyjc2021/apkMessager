package p000X;

/* renamed from: X.FeC */
/* loaded from: classes7.dex */
public final class C32892FeC {
    public InterfaceC12540aG A00;
    public C0NX A01;
    public boolean A02;

    public void A00(String str, String str2, boolean z) {
        if (this.A02) {
            C62112rg c62112rgA0A = C18O.A0A(this.A00, "android_privacy_xapp_outgoing_intent_logging");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("uri_scheme", str2);
                c62112rgA0A.A7f("uri_authority", str);
                c62112rgA0A.A5N("has_detected_uii", Boolean.valueOf(z));
                c62112rgA0A.Beo();
            }
        }
    }
}
