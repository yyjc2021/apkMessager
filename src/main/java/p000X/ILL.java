package p000X;

import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ILL extends C1H4 {
    public Handler A00;
    public C09Z A01;
    public C49086NgH A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43769Kkr(this, 3));
        C2JG c2jgA00 = C2JB.A00(c479229a, C43418Kf9.A00);
        C42341K3u c42341K3u = new C42341K3u(c2jgA00);
        C49086NgH c49086NgH = this.A02;
        c49086NgH.A09.add(c42341K3u);
        if (((C70173Jq) c2jgA00.A00()).A00 != 0) {
            return null;
        }
        Integer num = C0RG.A00;
        JWT jwt = new JWT(c49086NgH.AkF(C41681s6.A00(c479229a.A06)), null, num);
        K7F k7f = new K7F(SY2.ABF, EnumC40081Izv.OUTLINE, EnumC39853Ivy.A02);
        I1L i1l = (I1L) I1L.A00.A0N("north_star_overflow_menu_more_info_item");
        C43772Kku c43772Kku = new C43772Kku(42, this, function1A01);
        EnumC39869IwE enumC39869IwE = EnumC39869IwE.A03;
        return new C38565IQg(CallerContext.A08, EnumC41571rt.A29, i1l, enumC39869IwE, k7f, null, null, jwt, null, null, num, num, num, num, c43772Kku, null, true);
    }
}
