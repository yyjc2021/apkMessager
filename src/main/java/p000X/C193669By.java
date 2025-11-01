package p000X;

/* renamed from: X.9By */
/* loaded from: classes5.dex */
public final class C193669By extends A9L {
    public final boolean A00;
    public final /* synthetic */ AAU A01;

    public C193669By(AAU aau, boolean z) {
        this.A01 = aau;
        this.A00 = z;
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A01.A07(th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        boolean z = this.A00;
        AAU aau = this.A01;
        if (!z) {
            ((C175338Gh) C1C7.A04(aau.A0R, 66073)).A00(null);
            return;
        }
        InterfaceC22263Aij interfaceC22263AijA06 = aau.A06();
        aau.A08 = interfaceC22263AijA06;
        interfaceC22263AijA06.CfF(new A9A(aau));
    }
}
