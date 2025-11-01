package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered;
import java.util.List;

/* renamed from: X.AMe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21424AMe implements InterfaceC22152Agc {
    public AnonymousClass709 A00;
    public InterfaceC875945w A01;
    public InterfaceC22290AjA A02;
    public AJv A03;
    public boolean A04;

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        if (!this.A03.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        InterfaceC875945w interfaceC875945w = this.A01;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        interfaceC875945w.Cjl(new OnTypingIndicatorRendered(interfaceC164647mX, null));
        C198059Wy c198059Wy = (C198059Wy) interfaceC164647mX;
        InterfaceC22290AjA interfaceC22290AjA = this.A02;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iAzL = interfaceC22290AjA.AzL(contextA00, c198059Wy);
        if (iAzL == 0) {
            iAzL = contextA00.getColor(C01872._name_removed__res_0x7f180336);
        }
        int iBIY = interfaceC22290AjA.BIY(contextA00, c198059Wy);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
        C187068r8 c187068r8A06 = HUJ.A06(c44101wk);
        c187068r8A06.A1O(C01882._name_removed__res_0x7f19001f);
        c187068r8A06.A01.A00 = interfaceC22290AjA.AzQ(contextA00, c198059Wy);
        c187068r8A06.A02.set(0);
        c187068r8A06.A2L(AbstractC165617oR.A0u(c44101wk, c198059Wy.A05.A07, 2132030947));
        String str = c198059Wy.A02;
        boolean z = this.A04;
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        C24750yX.A0G(fbUserSessionA08, 0);
        return new C25115Bqi(fbUserSessionA08, c187068r8A06, null, Integer.valueOf(c50202Iy.A02(C0RG.A0X)), str, iAzL, iBIY, z, true);
    }
}
