package p000X;

/* renamed from: X.Nyt */
/* loaded from: classes9.dex */
public final class C49790Nyt implements InterfaceC50527OWy {
    public final /* synthetic */ NH0 A00;

    public C49790Nyt(NH0 nh0) {
        this.A00 = nh0;
    }

    @Override // p000X.InterfaceC50527OWy
    public void C7K(N3O n3o, String str) {
        NH0 nh0 = this.A00;
        ECF.A0M(nh0.A01).A04(new OE1(nh0, n3o, str));
    }

    @Override // p000X.InterfaceC50527OWy
    public void C7M(Throwable th) {
        OYC oyc = this.A00.A07;
        if (oyc != null) {
            oyc.C7L(th);
        }
    }
}
