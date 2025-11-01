package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24409BfK extends C1H4 {
    public float A00;
    public long A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A0C;
        Boolean boolValueOf = Boolean.valueOf(zA1b);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, boolValueOf, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = this.A01;
        C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(null, num, zA1b ? 1 : 0, j), AbstractC165607oQ.A0s(C0RG.A00, zA1b ? 1 : 0, j), num, boolValueOf, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A02;
        float f = this.A00;
        Function0 function0 = this.A03;
        AbstractC22360AkL.A1N(migColorScheme, function0);
        C24408BfJ c24408BfJ = new C24408BfJ();
        c24408BfJ.A02 = migColorScheme;
        c24408BfJ.A01 = j;
        c24408BfJ.A00 = f;
        c24408BfJ.A03 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24408BfJ, c41681s62, c2h4A0V2, c2h4A0V, c29xA0N);
        AbstractC22353AkE.A1K(c41681s62, c2h4A0V, AbstractC22361AkM.A0N(null, new C479229a(c41681s62), num, C01882._name_removed__res_0x7f190020, zA1b ? 1 : 0));
        return C2H5.A07(c41681s6, c2h4A0V, c29xA0d);
    }
}
