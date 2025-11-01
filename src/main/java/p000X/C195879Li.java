package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195879Li extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C44101wk A02;
    public C6BA A03;
    public InterfaceC21908AcS A04;
    public InterfaceC22152Agc A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21725AYm.A00);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C29675DwU(c2jgA00, 2));
        InterfaceC21908AcS interfaceC21908AcS = this.A04;
        C131006Ej c131006Ej = ((C131016Ek) interfaceC21908AcS).A01;
        int i = 0;
        Object objA00 = C2J4.A00(c479229a, new C29675DwU(c131006Ej, 1), new Object[]{c131006Ej});
        C7MC c7mc = (C7MC) ((C131016Ek) interfaceC21908AcS).A00;
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        List list = (List) C2J4.A00(c479229a, new C22431AlV(19, c7mc, objA00, zBooleanValue), new Object[]{c7mc.A00, objA00, bool});
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        for (Object obj : list) {
            i++;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C1GB c1gbCq3 = this.A05.Cq3(this.A02, this.A03, (C131016Ek) obj, C17700kr.A00, i2);
            if (c1gbCq3 != null) {
                arrayListA0t.add(c1gbCq3);
            }
            i2 = i;
        }
        boolean zA1S = AnonymousClass001.A1S(c7mc.B09(AM7.A00));
        int i3 = this.A00;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C24750yX.A0G(function0A00, 4);
        C9LS c9ls = new C9LS();
        c9ls.A04 = zA1S;
        c9ls.A00 = i3;
        c9ls.A03 = zA1Y;
        c9ls.A02 = function0A00;
        c9ls.A01 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ls;
    }
}
