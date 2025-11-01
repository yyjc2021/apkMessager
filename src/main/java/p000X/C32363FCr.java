package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.FCr */
/* loaded from: classes7.dex */
public final class C32363FCr extends AbstractC1519779e {
    public final C273418w A01 = AbstractC93754aD.A0Q(65552);
    public final C273418w A00 = C273518x.A00(99057);

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        C57223Sj9 c57223Sj9;
        Long l;
        C24750yX.A0G(contextualFilter, 1);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
        TLE tle = (TLE) C273418w.A0D(this.A00);
        synchronized (tle) {
            C24750yX.A0G(fbUserSessionA04, 0);
            z = false;
            if (TLE.A00(fbUserSessionA04, tle) && (c57223Sj9 = tle.A00) != null) {
                synchronized (c57223Sj9) {
                    l = c57223Sj9.A0I;
                }
                if (l != null) {
                    z = true;
                }
            }
        }
        return z == ECJ.A1b(contextualFilter);
    }
}
