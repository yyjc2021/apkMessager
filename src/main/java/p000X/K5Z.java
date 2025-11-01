package p000X;

/* loaded from: classes8.dex */
public final class K5Z implements InterfaceC44422KwQ {
    public boolean A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C41790Jnc A02;
    public final /* synthetic */ String A03;

    public K5Z(C41790Jnc c41790Jnc, String str, int i) {
        this.A02 = c41790Jnc;
        this.A01 = i;
        this.A03 = str;
    }

    private final void A00(String str) {
        if (!this.A00) {
            C273418w.A0C(this.A02.A01).markerPoint(744830963, this.A01, AbstractC10760Rg.A0Z(this.A03, "_end"), AbstractC93744aC.A0r(str));
        }
        this.A00 = true;
    }

    @Override // p000X.InterfaceC44422KwQ
    public void ATC() {
        A00(AbstractC10760Rg.A0Z("end ", ""));
    }

    @Override // p000X.InterfaceC44422KwQ
    public void DE1() {
        A00("success");
    }
}
