package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.ppml.enigma.EnigmaSQLite;
import redex.C$StoreFenceHelper;

/* renamed from: X.LpA */
/* loaded from: classes9.dex */
public abstract class AbstractC46061LpA extends AbstractC878046y {
    public static final MPK A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        MPK mpk = new MPK();
        String strA0Z = AbstractC10760Rg.A0Z(AbstractC44812L6r.A0q().A03(fbUserSession, null, 2005493976).getCanonicalPath(), "/odo.db");
        C103054rl c103054rl = EnigmaSQLite.Companion;
        C24750yX.A0G(strA0Z, 1);
        mpk.A00 = new EnigmaSQLite(EnigmaSQLite.initHybrid0(strA0Z, 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mpk;
    }
}
