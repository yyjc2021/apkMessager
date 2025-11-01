package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered;
import java.util.List;

/* renamed from: X.8tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188058tb implements InterfaceC22152Agc {
    public final ThreadKey A00;
    public final AnonymousClass709 A01;
    public final boolean A02;
    public final C34781ei A03;
    public final C204089mT A04;
    public final InterfaceC875945w A05;
    public final InterfaceC22290AjA A06;
    public final C168017tX A07;

    public C188058tb(ThreadKey threadKey, InterfaceC875945w interfaceC875945w, InterfaceC22290AjA interfaceC22290AjA, boolean z) {
        C18Q.A0W(interfaceC22290AjA, interfaceC875945w, threadKey);
        this.A06 = interfaceC22290AjA;
        this.A05 = interfaceC875945w;
        this.A00 = threadKey;
        this.A02 = z;
        this.A01 = AnonymousClass709.A0R;
        this.A07 = new C168017tX();
        this.A03 = (C34781ei) C272118f.A01(67762);
        this.A04 = (C204089mT) C272118f.A01(68516);
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean z;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, c6ba, interfaceC21908AcS, list);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C6EX c6ex = (C6EX) interfaceC164647mX;
        if (!c6ex.A02) {
            return null;
        }
        InterfaceC22290AjA interfaceC22290AjA = this.A06;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iAzL = interfaceC22290AjA.AzL(contextA00, c6ex);
        if (iAzL == 0) {
            iAzL = contextA00.getColor(C01872._name_removed__res_0x7f180336);
        }
        int iBIY = interfaceC22290AjA.BIY(contextA00, c6ex);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
        C34781ei c34781ei = this.A03;
        ThreadKey threadKey = this.A00;
        boolean zA1T = c34781ei.A1T(C18O.A0g(threadKey));
        C24750yX.A0G(fbUserSessionA08, 0);
        if (zA1T) {
            z = C18N.A1X(C1CO.A08(), 36324187689735549L);
        }
        this.A05.Cjl(new OnTypingIndicatorRendered(interfaceC164647mX, z ? Integer.valueOf(c6ex.A00) : null));
        C79553mp c79553mp = (C79553mp) AbstractC29061Hl.A06(fbUserSessionA08, 68591);
        C187068r8 c187068r8A06 = HUJ.A06(c44101wk);
        c187068r8A06.A1O(C01882._name_removed__res_0x7f19001f);
        c187068r8A06.A01.A00 = interfaceC22290AjA.AzQ(contextA00, c6ex);
        c187068r8A06.A02.set(0);
        c187068r8A06.A01.A01 = !C18N.A1X(c79553mp.A00, 72343239428744972L);
        c187068r8A06.A2L(AbstractC165617oR.A0u(c44101wk, c6ex.A05.A07, 2132030947));
        C130976Eb c130976Eb = (C130976Eb) c131016Ek.A01.A01.A00(C130976Eb.A01);
        boolean z2 = (c130976Eb == null || c130976Eb.A00) ? false : true;
        if (z) {
            return new C25115Bqi(fbUserSessionA08, c187068r8A06, Integer.valueOf(c6ex.A00), null, null, iAzL, iBIY, true, false);
        }
        if (this.A02 && i == 0 && z2 && !threadKey.A14()) {
            return new C24873Bmo();
        }
        c187068r8A06.A15(iAzL);
        c187068r8A06.A1r(AnonymousClass277.HORIZONTAL);
        return c187068r8A06.A2N();
    }
}
