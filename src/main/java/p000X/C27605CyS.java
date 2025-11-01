package p000X;

/* renamed from: X.CyS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27605CyS {
    public int A00;
    public int A01;
    public String A04;
    public boolean A05 = true;
    public InterfaceC36401HRb A03 = InterfaceC36401HRb.A01;
    public S2B A02 = S2B.A01;

    public final C27357CtL A00() {
        String str = this.A04;
        int i = this.A01;
        boolean z = this.A05;
        return new C27357CtL(null, this.A02, this.A03, str, i, this.A00, z, true, false);
    }

    public final void A01(InterfaceC36401HRb interfaceC36401HRb) {
        this.A03 = interfaceC36401HRb;
        this.A05 = false;
    }
}
