package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANE implements InterfaceC165467o1 {
    public C4H5 A00;
    public InterfaceC21901AcL A01;
    public C71W A02;

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C200949g7 c200949g7;
        C24750yX.A0J(c1gb, interfaceC21908AcS);
        C9IU c9iu = (C9IU) ((C131016Ek) interfaceC21908AcS).A00.B09(AM6.A00);
        if (c9iu == null || (c200949g7 = (C200949g7) c9iu.A00) == null) {
            return c1gb;
        }
        C4H5 c4h5 = this.A00;
        C71W c71w = this.A02;
        C18O.A1M(c4h5, 2, c71w);
        C9L6 c9l6 = new C9L6();
        c9l6.A00 = c1gb;
        c9l6.A02 = c4h5;
        c9l6.A01 = c200949g7;
        c9l6.A03 = c71w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9l6;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A01;
    }
}
