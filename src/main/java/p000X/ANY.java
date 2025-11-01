package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANY implements InterfaceC165467o1 {
    public final C273418w A00;
    public final InterfaceC21901AcL A01;
    public final MigColorScheme A02;
    public final InterfaceC22072Af8 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final boolean A06;

    @NeverInline
    public ANY(MigColorScheme migColorScheme, InterfaceC22072Af8 interfaceC22072Af8, C0K4 c0k4, C0K4 c0k42, boolean z) {
        C18Q.A0J(1, migColorScheme, c0k4, c0k42, interfaceC22072Af8);
        this.A02 = migColorScheme;
        this.A05 = c0k4;
        this.A04 = c0k42;
        this.A03 = interfaceC22072Af8;
        this.A06 = z;
        this.A00 = C273318u.A00(68581);
        this.A01 = EnumC149266xR.A0g;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5  */
    @Override // p000X.InterfaceC165467o1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean z;
        ThreadKey threadKey;
        boolean zA00;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C131006Ej c131006Ej = c131016Ek.A01;
        if (!AbstractC170067wz.A00(c131006Ej)) {
            return c1gb;
        }
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C6Eh c6Eh = (C6Eh) c131006Ej.A01.A00(C6Eh.A01);
        boolean zA1W = C18O.A1W(c6Eh != null ? c6Eh.A00 : null, C0RG.A00);
        MigColorScheme migColorScheme = this.A02;
        InterfaceC22050Aem interfaceC22050Aem = (InterfaceC22050Aem) this.A05.getValue();
        Resources resourcesA0F = C18N.A0F(context);
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        int iCsF = interfaceC22050Aem.CsF(resourcesA0F, fbUserSessionA0G, interfaceC164647mX, interfaceC21908AcS, list, i);
        int iCsF2 = ((InterfaceC22050Aem) this.A04.getValue()).CsF(resourcesA0F, fbUserSessionA0G, interfaceC164647mX, interfaceC21908AcS, list, i);
        InterfaceC22072Af8 interfaceC22072Af8 = this.A03;
        if (AbstractC169577wC.A00(interfaceC164647mX)) {
            C186338pp c186338pp = (C186338pp) interfaceC164647mX.B09(C68O.A00);
            if (c186338pp != null && (threadKey = (ThreadKey) c186338pp.A01) != null) {
                if (threadKey.A1R()) {
                    C273418w.A0G(this.A00);
                    C1BN.A0A();
                    zA00 = C18N.A1X(C1CO.A03(), 72341384002018169L);
                } else if (threadKey.A15()) {
                    C273418w.A0G(this.A00);
                    zA00 = C1731686p.A00();
                }
                if (!zA00) {
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.A06;
        C24750yX.A0G(fbUserSessionA0G, 1);
        C9MO c9mo = new C9MO();
        c9mo.A02 = fbUserSessionA0G;
        c9mo.A03 = c1gb;
        c9mo.A05 = interfaceC21908AcS;
        c9mo.A07 = zA1W;
        c9mo.A04 = migColorScheme;
        c9mo.A01 = iCsF;
        c9mo.A00 = iCsF2;
        c9mo.A06 = interfaceC22072Af8;
        c9mo.A08 = z;
        c9mo.A09 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mo;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A01;
    }
}
