package p000X;

/* loaded from: classes9.dex */
public final class O4U implements C4LW {
    public C48622NCu A00;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C48622NCu c48622NCu = this.A00;
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A04("FAILURE", 0);
        c36443HSzA0Y.A03(th.getMessage());
        InterfaceC44543KyP interfaceC44543KyP = c48622NCu.A01;
        AbstractC36680HbT.A00(c48622NCu.A00, c36443HSzA0Y.A01(), interfaceC44543KyP);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C48622NCu c48622NCu = this.A00;
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A02("SUCCESS");
        c36443HSzA0Y.A03("");
        InterfaceC44543KyP interfaceC44543KyP = c48622NCu.A01;
        AbstractC36680HbT.A00(c48622NCu.A00, c36443HSzA0Y.A01(), interfaceC44543KyP);
    }
}
