package p000X;

/* loaded from: classes9.dex */
public final class NyO implements InterfaceC50847OfJ {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // p000X.InterfaceC50847OfJ
    public C58472je AM8() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(86);
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(85);
        c58472jeA0H2.A0A("context_key", "trigger_event_type");
        String str = this.A02;
        String strA00 = C18M.A00(387);
        c58472jeA0H2.A0A(strA00, str);
        C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(85);
        c58472jeA0H3.A0A("context_key", "render_mode");
        c58472jeA0H3.A0A(strA00, this.A05);
        C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(85);
        c58472jeA0H4.A0A("context_key", "session_id");
        c58472jeA0H4.A0A(strA00, this.A06);
        C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(85);
        c58472jeA0H5.A0A("context_key", "enrollment_id");
        c58472jeA0H5.A0A(strA00, this.A01);
        C58472je c58472jeA0H6 = AbstractC22352AkD.A0H(85);
        c58472jeA0H6.A0A("context_key", "deviceId");
        c58472jeA0H6.A0A(strA00, this.A00);
        C58472je c58472jeA0H7 = AbstractC22352AkD.A0H(85);
        c58472jeA0H7.A0A("context_key", "familyDeviceId");
        c58472jeA0H7.A0A(strA00, this.A04);
        c58472jeA0H.A0B("context_data_tuples", AbstractC16250gj.A1H(c58472jeA0H2, c58472jeA0H3, c58472jeA0H4, c58472jeA0H5, c58472jeA0H6, c58472jeA0H7));
        return c58472jeA0H;
    }

    @Override // p000X.InterfaceC50847OfJ
    public Long Ad2() {
        return C18O.A0Z();
    }

    @Override // p000X.InterfaceC50469OUg
    public String BL8() {
        return AbstractC10760Rg.A0x("ServerDrivenPrompt:qpId:", this.A03, ":session:", this.A06);
    }
}
