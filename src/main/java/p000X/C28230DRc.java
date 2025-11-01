package p000X;

/* renamed from: X.DRc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28230DRc implements E8M {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;

    public C28230DRc(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
    }

    @Override // p000X.E8M
    public void BnT(boolean z) {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        if (interfaceC44543KyP != null) {
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A02(Boolean.valueOf(z));
            AbstractC36680HbT.A00(this.A00, c36443HSz.A01(), interfaceC44543KyP);
        }
    }
}
