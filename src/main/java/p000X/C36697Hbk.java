package p000X;

import java.util.List;

/* renamed from: X.Hbk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36697Hbk implements InterfaceC44481KxN {
    public final /* synthetic */ C36601HaC A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ List A03;

    public C36697Hbk(C36601HaC c36601HaC, HTZ htz, String str, List list) {
        this.A00 = c36601HaC;
        this.A01 = htz;
        this.A03 = list;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC44481KxN
    public HTZ A8w(InterfaceC44570Kyq interfaceC44570Kyq, HTZ htz) {
        InterfaceC44570Kyq interfaceC44570KyqBi1;
        C24750yX.A0G(htz, 0);
        C36601HaC c36601HaC = this.A00;
        HTZ htz2 = this.A01;
        List list = this.A03;
        String str = this.A02;
        InterfaceC44570Kyq interfaceC44570Kyq2 = htz.A01;
        if (interfaceC44570Kyq2 != null) {
            if (interfaceC44570Kyq == null) {
                interfaceC44570Kyq = htz2.A01;
            }
            interfaceC44570KyqBi1 = interfaceC44570Kyq2.Bi1(interfaceC44570Kyq);
        } else {
            interfaceC44570KyqBi1 = null;
        }
        return new HTZ(interfaceC44570KyqBi1, null, htz, htz, list, c36601HaC.A00(htz2, htz, str));
    }

    @Override // p000X.InterfaceC44481KxN
    public void CcU(HTZ htz) {
    }
}
