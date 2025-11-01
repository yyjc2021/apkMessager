package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ILQ extends C1H4 {
    public FbUserSession A00;
    public String A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43425KfG.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C37927I0x c37927I0x = new C37927I0x(c41681s62);
        String str = this.A01;
        C24750yX.A0G(str, 0);
        c37927I0x.A03.A02 = str;
        c37927I0x.A07 = true;
        c37927I0x.A05 = false;
        I0X i0x = new I0X(c41681s62);
        i0x.A0q(AbstractC165627oS.A1Y(c2jgA00) ? SY2.A5L : SY2.A5R);
        i0x.A07 = AbstractC165627oS.A1Y(c2jgA00) ? "Open" : "Close";
        i0x.A06 = AbstractC165607oQ.A0b(new C43769Kkr(c2jgA00, 31));
        c37927I0x.A00 = JCJ.A00(i0x);
        c37927I0x.A0e(AnonymousClass277.BOTTOM, 8.0f);
        AbstractC42040JuP.A0C(CallerContext.A0B("CollapsableColumn"), c37927I0x, c2h4A0V);
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            this.A02.invoke(c2h4A0V);
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
