package p000X;

/* renamed from: X.Grw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35432Grw implements InterfaceC162497ip {
    public final /* synthetic */ C30608EWa A00;

    public C35432Grw(C30608EWa c30608EWa) {
        this.A00 = c30608EWa;
    }

    @Override // p000X.InterfaceC162497ip
    public void CeS(String str) {
        GC1 gc1 = (GC1) this.A00.A06.get();
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(gc1.A00), "messenger_account_settings_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, "item_impression");
            c62112rgA0A.A7f("setting_type", str);
            c62112rgA0A.Beo();
        }
    }
}
