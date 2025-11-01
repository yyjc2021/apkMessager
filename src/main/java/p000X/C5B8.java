package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5B8 */
/* loaded from: classes4.dex */
public final class C5B8 implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5B9 c5b9 = (C5B9) interfaceC162277iT;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c5b9, 2);
        ExC exC = new ExC();
        C7K8 c7k8 = new C7K8(exC, c41681s6, 0, 0);
        String[] strArrA1b = AbstractC93744aC.A1b();
        c7k8.A03 = strArrA1b;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7k8.A02 = bitSetA1D;
        c7k8.A01 = exC;
        c7k8.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        exC.A00 = fbUserSession;
        bitSetA1D.set(0);
        exC.A01 = c5b9;
        AbstractC93744aC.A1G(c7k8, bitSetA1D, strArrA1b, zA0Q ? 1 : 0, 2);
        ExC exC2 = c7k8.A01;
        C24750yX.A0C(exC2);
        return exC2;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5B9.class;
    }
}
