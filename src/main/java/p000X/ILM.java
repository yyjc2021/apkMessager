package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ILM extends C1H4 {
    public Handler A00;
    public C09Z A01;
    public InterfaceC44638Kzx A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43769Kkr(this, 4));
        C62O c62oA0T = AbstractC22353AkE.A0T();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        EnumC41571rt enumC41571rt = EnumC41571rt.A0I;
        AbstractC36436HSr.A0x(contextA00, c62oA0T, enumC41571rt, C41601rw.A02);
        c62oA0T.setCornerRadius(AbstractC81593qX.A01());
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0Z = AbstractC22362AkN.A0Z(C61682qx.A00(null, C0RG.A07, 0, jA0B), AbstractC22353AkE.A0n(0, AbstractC165627oS.A0G()), 0, jA0B);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA0Z, num, c62oA0T, 2), C0RG.A08, "north_star_overflow_menu_external_browser_item", 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        JWT jwt = new JWT(this.A02.AkF(AbstractC22353AkE.A09(c2h4A0V)), null, num);
        return AbstractC165607oQ.A0Y(new C38565IQg(CallerContext.A08, enumC41571rt, null, EnumC39869IwE.A03, new K7F(SY2.ABV, EnumC40081Izv.OUTLINE, EnumC39853Ivy.A02), null, null, jwt, null, null, num, num, num, num, new C43772Kku(43, this, function1A01), null, true), c41681s6, c2h4A0V, c29xA01);
    }
}
