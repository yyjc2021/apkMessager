package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANN implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC22290AjA A01;
    public final AK0 A02;

    @NeverInline
    public ANN(InterfaceC22290AjA interfaceC22290AjA) {
        C24750yX.A0G(interfaceC22290AjA, 1);
        this.A01 = interfaceC22290AjA;
        this.A00 = EnumC149266xR.A06;
        this.A02 = new AK0();
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        BotResponseMetadata botResponseMetadataA0e;
        C24750yX.A0G(c44101wk, 0);
        AbstractC93764aE.A0j(1, c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        if (!this.A02.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        InterfaceC22290AjA interfaceC22290AjA = this.A01;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iAzL = interfaceC22290AjA.AzL(contextA00, interfaceC164647mX);
        if (iAzL == 0) {
            iAzL = contextA00.getColor(C01872._name_removed__res_0x7f180336);
        }
        int iBIY = interfaceC22290AjA.BIY(contextA00, interfaceC164647mX);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
        C187068r8 c187068r8A06 = HUJ.A06(c44101wk);
        c187068r8A06.A1O(C01882._name_removed__res_0x7f19001f);
        c187068r8A06.A01.A00 = interfaceC22290AjA.AzQ(contextA00, interfaceC164647mX);
        c187068r8A06.A02.set(0);
        c187068r8A06.A2L(AbstractC165617oR.A0u(c44101wk, ((AbstractC187088rA) interfaceC164647mX).A05.A07, 2132030947));
        C25115Bqi c25115Bqi = new C25115Bqi(fbUserSessionA08, c187068r8A06, null, null, (interfaceC164647mX == null || (botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX)) == null) ? null : botResponseMetadataA0e.A0I, iAzL, iBIY, true, false);
        C9KA c9ka = new C9KA();
        c9ka.A01 = c1gb;
        c9ka.A00 = c25115Bqi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ka;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
