package p000X;

import java.util.List;

/* renamed from: X.KJo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42741KJo implements InterfaceC44481KxN {
    public final /* synthetic */ JSH A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ JA7 A02;
    public final /* synthetic */ List A03;

    public C42741KJo(JSH jsh, HTZ htz, JA7 ja7, List list) {
        this.A02 = ja7;
        this.A01 = htz;
        this.A03 = list;
        this.A00 = jsh;
    }

    @Override // p000X.InterfaceC44481KxN
    public HTZ A8w(InterfaceC44570Kyq interfaceC44570Kyq, HTZ htz) {
        InterfaceC44570Kyq interfaceC44570KyqBi1;
        C36601HaC c36601HaC = this.A02.A01;
        HTZ htz2 = this.A01;
        List list = this.A03;
        String str = this.A00.A00;
        InterfaceC44570Kyq interfaceC44570Kyq2 = htz.A01;
        if (interfaceC44570Kyq2 != null) {
            if (interfaceC44570Kyq == null) {
                interfaceC44570Kyq = htz2.A01;
            }
            interfaceC44570KyqBi1 = interfaceC44570Kyq2.Bi1(interfaceC44570Kyq);
        } else {
            interfaceC44570KyqBi1 = null;
        }
        return new HTZ(interfaceC44570KyqBi1, htz2.A02, htz, htz, list, c36601HaC.A00(htz2, htz, str));
    }

    @Override // p000X.InterfaceC44481KxN
    public void CcU(HTZ htz) {
    }
}
