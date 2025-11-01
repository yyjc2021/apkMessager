package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38444ILp extends C1H4 {
    public C29X A00;
    public Function1 A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List<String> list = (List) C2J4.A00(c479229a, new C43761Kkj(c479229a, 0), AbstractC22352AkD.A1b(c479229a));
        long jA05 = AbstractC42038JuL.A05(c479229a, EnumC40029Iyt.A0A);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA0i = AbstractC36438HSt.A0i(null, 0, jA05);
        long jA0P = AbstractC36437HSs.A0P();
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (String str : list) {
            Function1 function1 = this.A02;
            Function1 function12 = this.A01;
            long j = C38535IPc.A05;
            long jA08 = AbstractC22358AkJ.A08();
            AbstractC93764aE.A0k(1, str, function1, function12);
            C38535IPc c38535IPc = new C38535IPc();
            c38535IPc.A02 = str;
            c38535IPc.A00 = jA08;
            c38535IPc.A04 = function1;
            c38535IPc.A03 = function12;
            c38535IPc.A01 = jA05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c38535IPc);
        }
        return AbstractC165607oQ.A0a(new BtZ(C2H5.A0U(c41681s62, c2h4A0V2), c29xA0i, null, null, null, 1, jA04, jA0P, false, true), c41681s6, c2h4A0V, c29x);
    }
}
