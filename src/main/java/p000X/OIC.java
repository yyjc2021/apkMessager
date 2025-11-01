package p000X;

/* loaded from: classes9.dex */
public final class OIC implements C48M, InterfaceC50857OfT {
    public InterfaceC50857OfT A00;
    public Throwable A01;
    public InterfaceC09530Lf A02;
    public C48M A03;

    @Override // p000X.C48M
    public boolean BYt() {
        return this.A03.BYt();
    }

    @Override // p000X.C48M
    public Object Bej(InterfaceC09350Kg interfaceC09350Kg) {
        return this.A03.Bej(interfaceC09350Kg);
    }

    @Override // p000X.InterfaceC50857OfT
    public InterfaceC44831L7o CiQ(String str) {
        C24750yX.A0G(str, 0);
        return this.A00.CiQ(str);
    }

    @Override // p000X.C48M
    public boolean DG7() {
        return this.A03.DG7();
    }

    @Override // p000X.C48M
    public void DGa(Object obj) {
        this.A03.DGa(null);
    }

    @Override // p000X.InterfaceC50857OfT, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }

    public String toString() {
        return this.A00.toString();
    }
}
