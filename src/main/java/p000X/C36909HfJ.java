package p000X;

/* renamed from: X.HfJ */
/* loaded from: classes8.dex */
public final class C36909HfJ implements InterfaceC44481KxN {
    public final /* synthetic */ C40704JOx A00;
    public final /* synthetic */ HTZ A01;

    public C36909HfJ(C40704JOx c40704JOx, HTZ htz) {
        this.A01 = htz;
        this.A00 = c40704JOx;
    }

    @Override // p000X.InterfaceC44481KxN
    public HTZ A8w(InterfaceC44570Kyq interfaceC44570Kyq, HTZ htz) {
        InterfaceC44570Kyq interfaceC44570Kyq2 = htz.A01;
        if (interfaceC44570Kyq2 == null && this.A00 == null) {
            return htz;
        }
        return new HTZ(interfaceC44570Kyq2 != null ? interfaceC44570Kyq2.Bi1(interfaceC44570Kyq) : null, this.A00, htz, htz.A08, htz.A0A, htz.A04);
    }

    @Override // p000X.InterfaceC44481KxN
    public void CcU(HTZ htz) {
    }
}
