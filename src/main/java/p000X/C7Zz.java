package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Zz */
/* loaded from: classes4.dex */
public final class C7Zz {
    public static C6UA A00(FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        C6UA c6ua = new C6UA();
        c6ua.A01 = fbUserSession;
        c6ua.A0D = interfaceC163717ku;
        c6ua.A0E = interfaceC1519378y;
        c6ua.A0C = interfaceC165037nE;
        c6ua.A0B = interfaceC164467mE;
        c6ua.A0A = interfaceC141096ir;
        c6ua.A00 = AbstractC93754aD.A0J();
        c6ua.A05 = C273518x.A00(16658);
        c6ua.A04 = C273518x.A00(65727);
        c6ua.A08 = (C83343tv) C272118f.A01(32879);
        c6ua.A03 = C273518x.A00(67989);
        c6ua.A06 = C273318u.A00(98641);
        c6ua.A07 = C273318u.A00(67372);
        c6ua.A02 = C273318u.A00(32913);
        c6ua.A0F = QuickPerformanceLoggerProvider.getQPLInstance();
        interfaceC163697ks.Cm5(c6ua);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6ua;
    }
}
