package p000X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IOx */
/* loaded from: classes8.dex */
public final class C38530IOx extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("NorthStarOverflowMenuHScrollItem");
    public Handler A00;
    public C09Z A01;
    public InterfaceC44638Kzx A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43769Kkr(this, 5));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A00, 0, Double.doubleToRawLongBits(70.0d));
        InterfaceC44638Kzx interfaceC44638Kzx = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(c29xA00, C0RG.A08, interfaceC44638Kzx.AkF(C41681s6.A00(c41681s6)), 2), new C43772Kku(44, this, function1A01), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C37924I0u c37924I0u = new C37924I0u(c41681s62);
        EnumC40082Izw enumC40082Izw = EnumC40082Izw.A02;
        c37924I0u.A02 = enumC40082Izw;
        c37924I0u.A01 = EnumC40081Izv.FILLED;
        c37924I0u.A08 = true;
        c37924I0u.A0q(interfaceC44638Kzx instanceof C49072Ng2 ? SY2.AGe : interfaceC44638Kzx instanceof Ng6 ? SY2.A5N : interfaceC44638Kzx instanceof C49077Ng8 ? SY2.A5P : interfaceC44638Kzx instanceof C49084NgF ? SY2.AC4 : interfaceC44638Kzx instanceof C49082NgD ? SY2.AGl : interfaceC44638Kzx instanceof C49078Ng9 ? SY2.AHO : SY2.A7k);
        c37924I0u.A03 = EnumC39928IxB.A03;
        c37924I0u.A02 = enumC40082Izw;
        c37924I0u.A05 = AbstractC165607oQ.A0b(new C43772Kku(45, this, function1A01));
        Context contextA00 = C41681s6.A00(c41681s62);
        c37924I0u.A06 = interfaceC44638Kzx.AkF(contextA00);
        c37924I0u.A08 = interfaceC44638Kzx.isEnabled();
        c37924I0u.A01 = EnumC40081Izv.OUTLINE;
        c37924I0u.A0e(AnonymousClass277.BOTTOM, 8.0f);
        AbstractC42040JuP.A0C(A03, c37924I0u, c2h4A0V);
        return AbstractC165607oQ.A0Z(new FDSText(interfaceC44638Kzx.isEnabled() ? EnumC41571rt.A1X : EnumC41571rt.A0e, null, EnumC39850Ivv.A08, null, new IF1(TextUtils.TruncateAt.END, null, null, null, null, 0, 1, 524215, false, false), interfaceC44638Kzx.AkF(contextA00)), c41681s6, c2h4A0V, c29xA0W);
    }
}
