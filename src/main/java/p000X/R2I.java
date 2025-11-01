package p000X;

/* loaded from: classes10.dex */
public final class R2I implements InterfaceC55901Rs3 {
    public final /* synthetic */ R4I A00;

    public R2I(R4I r4i) {
        this.A00 = r4i;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        C24750yX.A0G(exc, 0);
        C18960nH.A0H("LiteCameraViewCoordinator457", "onCameraError", exc);
        this.A00.A0B.BtU();
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsp() {
        R4I r4i = this.A00;
        R4I.A03(r4i);
        r4i.A0B.Btj();
        R4I.A04(r4i);
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
        C24750yX.A0I(str, str2);
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
        R4I r4i = this.A00;
        R4I.A03(r4i);
        R4I.A04(r4i);
    }
}
