package p000X;

/* renamed from: X.9CE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9CE extends C9CA implements InterfaceC22298AjL {
    public InterfaceC22202Aha A00;
    public volatile boolean A01;

    @Override // p000X.C9CA, p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public boolean ADS(long j, long j2) {
        return this.A00.ADq(C8EM.VIDEO, j, j2) && super.ADS(j, j2);
    }

    @Override // p000X.InterfaceC22298AjL
    public InterfaceC55820RqG B9j() {
        return new AHI();
    }

    @Override // p000X.InterfaceC22298AjL
    public InterfaceC55820RqG B9k() {
        return new AHJ();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void CYg() {
        super.CYg();
        this.A01 = true;
    }
}
