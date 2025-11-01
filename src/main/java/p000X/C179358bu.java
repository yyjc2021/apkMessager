package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.8bu */
/* loaded from: classes5.dex */
public final class C179358bu implements InterfaceC22171Agz {
    public final C273418w A00 = C273518x.A00(65663);

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C18Q.A0W(fbUserSession, c181488gO, interfaceC187048r6);
        boolean z = c181488gO.A0a;
        C9LP c9lp = new C9LP();
        c9lp.A00 = fbUserSession;
        c9lp.A03 = c181488gO;
        c9lp.A01 = interfaceC187048r6;
        c9lp.A02 = interfaceC141096ir;
        c9lp.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lp;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null) {
            C169447vx c169447vx = C169447vx.A03;
            C24750yX.A0C(threadSummary.A0i);
            if (C169447vx.A01(c169447vx, threadSummary, c181488gO, false)) {
                if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36320429594853715L)) {
                    String strA0q = AbstractC93754aD.A0q(C273418w.A0B(this.A00), C1DM.A5n);
                    if (!C18N.A1X(C273418w.A09(C169447vx.A02), 36317474656170564L) && strA0q.length() > 0 && C24750yX.areEqual(c181488gO.A0M, strA0q)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
