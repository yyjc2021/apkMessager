package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INF extends C1H4 {
    public int A00;
    public NG9 A01;
    public Integer A02;
    public Integer A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Function0 function0;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, zA1b ? 1 : 0, AbstractC22363AkO.A03());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        NG9 ng9 = this.A01;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61682qx.A00(AbstractC22362AkN.A0I(null, 20.0d, zA1b ? 1 : 0), C0RG.A04, 1, AbstractC165617oR.A05());
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i = this.A00;
        Function0 function02 = this.A04;
        boolean z = this.A06;
        AbstractC165637oT.A11(1, ng9, num, function02);
        IPN ipn = new IPN();
        ipn.A01 = ng9;
        ipn.A02 = num;
        ipn.A00 = i;
        ipn.A03 = function02;
        ipn.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(ipn);
        Integer num3 = this.A02;
        if (num3 != null && (function0 = this.A05) != null) {
            int iIntValue = num3.intValue();
            C24750yX.A0H(ng9, 1, num2);
            IPN ipn2 = new IPN();
            ipn2.A01 = ng9;
            ipn2.A02 = num2;
            ipn2.A00 = iIntValue;
            ipn2.A03 = function0;
            ipn2.A04 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(ipn2);
        }
        Integer num4 = this.A03;
        if (num4 != null) {
            AbstractC36440HSv.A11(ng9, c2h4A0V2, C29W.A02, null, num4.intValue());
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
