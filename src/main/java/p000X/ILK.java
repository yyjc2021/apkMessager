package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ILK extends C1H4 {
    public Handler A00;
    public C09Z A01;
    public InterfaceC44638Kzx A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43769Kkr(this, 2));
        EnumC41571rt enumC41571rt = EnumC41571rt.A0I;
        Integer num = C0RG.A00;
        InterfaceC44638Kzx interfaceC44638Kzx = this.A02;
        Context contextA00 = C41681s6.A00(c479229a.A06);
        return new C38565IQg(CallerContext.A08, enumC41571rt, (I1L) I1L.A00.A0N(interfaceC44638Kzx.AkF(contextA00)), EnumC39869IwE.A03, new K7F(interfaceC44638Kzx instanceof C49085NgG ? SY2.AHR : interfaceC44638Kzx instanceof C49083NgE ? SY2.AEU : interfaceC44638Kzx instanceof C49089NgL ? SY2.A3r : interfaceC44638Kzx instanceof C49081NgC ? SY2.A3t : interfaceC44638Kzx instanceof C49073Ng3 ? SY2.ABF : interfaceC44638Kzx instanceof C49090NgM ? SY2.AIK : interfaceC44638Kzx instanceof C49079NgA ? SY2.AAA : SY2.A7k, ((interfaceC44638Kzx instanceof C49089NgL) && C24750yX.areEqual(((C49089NgL) interfaceC44638Kzx).AkF(contextA00), contextA00.getString(R.string._name_removed__res_0x7f140035))) ? EnumC40081Izv.FILLED : EnumC40081Izv.OUTLINE, EnumC39853Ivy.A02), null, null, new JWT(interfaceC44638Kzx.AkF(contextA00), null, num), null, null, num, num, num, num, new C43772Kku(41, this, function1A01), null, true);
    }
}
