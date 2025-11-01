package p000X;

/* loaded from: classes10.dex */
public final class R2J implements InterfaceC55901Rs3 {
    public final /* synthetic */ C51641Owo A00;

    public R2J(C51641Owo c51641Owo) {
        this.A00 = c51641Owo;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        this.A00.A03 = false;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsp() {
        this.A00.A03 = true;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
        this.A00.A03 = false;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
        C51641Owo c51641Owo = this.A00;
        C52836PuF c52836PuF = c51641Owo.A00;
        c51641Owo.A04 = c52836PuF != null ? AbstractC165627oS.A1V(c52836PuF.A00()) : false;
        C273418w.A0A(c51641Owo.A05).putBoolean(AbstractC40562JJd.A00, c51641Owo.A04).commit();
    }
}
