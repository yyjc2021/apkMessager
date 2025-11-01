package p000X;

/* renamed from: X.DNz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28149DNz implements InterfaceC44521Ky3 {
    public final /* synthetic */ C26199CYf A00;

    public C28149DNz(C26199CYf c26199CYf) {
        this.A00 = c26199CYf;
    }

    @Override // p000X.InterfaceC44521Ky3
    public C0X0 Apn() {
        return AbstractC22355AkG.A0C(this.A00.A01);
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW4() {
        return this.A00.A08.getParent() != null;
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW5() {
        return BW4() && this.A00.A08.getVisibility() == 0;
    }
}
