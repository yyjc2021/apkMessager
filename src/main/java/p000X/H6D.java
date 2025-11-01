package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6D implements HOV {
    public final C273418w A00;
    public final C32819Fcg A01;
    public final String A02;

    public H6D(C32819Fcg c32819Fcg, String str) {
        this.A01 = c32819Fcg;
        this.A02 = str;
        this.A00 = AbstractC29061Hl.A02(c32819Fcg.A03, 81932);
    }

    public List A00(C31753Es0 c31753Es0) {
        C24750yX.A0G(c31753Es0, 0);
        GE9 ge9 = (GE9) C273418w.A0D(this.A00);
        C32819Fcg c32819Fcg = this.A01;
        ThreadKey threadKey = c32819Fcg.A08.A01;
        C24750yX.A0G(threadKey, 0);
        if (GE9.A00(threadKey, ge9) && C18N.A1X(ge9.A00, 72343359687370628L)) {
            return C17700kr.A00;
        }
        TAB tab = (TAB) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_menuitem_MenuItemInterfaceSpec", this.A02, new Object[]{c32819Fcg.A00, threadKey, c31753Es0.A01, c31753Es0.A00, c31753Es0.A04, c31753Es0.A02, c32819Fcg.A04, c32819Fcg.A02, c32819Fcg.A05, c32819Fcg.A07, c32819Fcg.A06, c32819Fcg.A03});
        FTK ftk = new FTK();
        ftk.A00 = tab;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int[] iArrB1e = tab.A00.B1e();
        C24750yX.A0C(iArrB1e);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iArrB1e.length);
        for (int i : iArrB1e) {
            GCL gclAyy = ftk.A00.A00.Ayy(i);
            arrayListA0u.add(gclAyy == null ? null : new C22805Ary(null, new C35527Gtq(ftk, i), i, gclAyy.A00, 0, 0, false));
        }
        return AbstractC12100Xa.A0j(arrayListA0u);
    }

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        return A00((C31753Es0) obj);
    }
}
