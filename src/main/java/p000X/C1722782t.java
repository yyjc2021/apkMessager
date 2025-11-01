package p000X;

/* renamed from: X.82t */
/* loaded from: classes5.dex */
public final class C1722782t implements InterfaceC93394Yz {
    public DialogC39082Ift A00;
    public C207949tw A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05 = C273518x.A00(16421);
    public final C273418w A06;
    public final C1Ae A07;

    public C1722782t(C1Ae c1Ae) {
        this.A07 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = C273318u.A03(interfaceC76673fl, 69538);
        this.A03 = C273318u.A03(interfaceC76673fl, 83192);
        this.A02 = C273318u.A03(interfaceC76673fl, 99573);
        this.A06 = C273318u.A03(interfaceC76673fl, 66697);
    }

    @Override // p000X.InterfaceC93394Yz
    public void dismiss() {
        DialogC39082Ift dialogC39082Ift = this.A00;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.dismiss();
        }
        this.A00 = null;
    }
}
