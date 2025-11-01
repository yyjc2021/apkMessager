package p000X;

/* renamed from: X.DNy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28148DNy implements InterfaceC44521Ky3 {
    public final /* synthetic */ CEU A00;

    public C28148DNy(CEU ceu) {
        this.A00 = ceu;
    }

    @Override // p000X.InterfaceC44521Ky3
    public C0X0 Apn() {
        return AbstractC22355AkG.A0C(this.A00.A00);
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW4() {
        return this.A00.A05.getParent() != null;
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW5() {
        return BW4() && this.A00.A05.getVisibility() == 0;
    }
}
