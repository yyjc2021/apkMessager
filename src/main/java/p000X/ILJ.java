package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILJ extends C1H4 {
    public NG9 A00;
    public Function0 A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        NG9 ng9 = this.A00;
        boolean z = this.A02;
        Function0 function0 = this.A01;
        HTR htr = new HTR(1, c479229a, this);
        C18O.A1L(ng9, 1, function0);
        IMA ima = new IMA();
        ima.A00 = ng9;
        ima.A03 = z;
        ima.A02 = function0;
        ima.A01 = htr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ima;
    }
}
