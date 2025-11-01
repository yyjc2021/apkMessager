package p000X;

import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.0sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22080sk implements InterfaceC21720s7 {
    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A0Y) {
            c20970qr.A06(EnumC20320pd.LARGE_REPORT, new InterfaceC20940qo() { // from class: X.0sj
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    C0v3 c0v3A05 = c21070r1.A05();
                    File fileA03 = c0v3A05.A03(c0v3A05.A07);
                    if (fileA03 == null) {
                        return null;
                    }
                    C20200pQ c20200pQ = new C20200pQ();
                    c20200pQ.A00 = fileA03;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c20200pQ;
                }
            });
        }
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
    }
}
