package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Flz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33223Flz {
    public static final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        GQW gqw = (GQW) C272118f.A01(99605);
        C271818c c271818cA00 = C271818c.A00(66945);
        C28051Cd c28051Cd = GQW.A08;
        if (!C273418w.A0B(gqw.A02).Ac7(C1DM.A3K, true)) {
            int iAtr = C273418w.A0B(gqw.A02).Atr(GQW.A08, 0);
            c271818cA00.get();
            if (iAtr < C18N.A08(C1CO.A03(), 72622824619246758L)) {
                int i = gqw.A00;
                c271818cA00.get();
                if (i < C18N.A08(C1CO.A03(), 72622824619312295L)) {
                    return true;
                }
            }
        }
        return false;
    }
}
