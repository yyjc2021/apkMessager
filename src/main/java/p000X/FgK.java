package p000X;

import android.content.Context;
import android.content.pm.ShortcutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes7.dex */
public final class FgK {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final GLA A00(Context context, FbUserSession fbUserSession) {
        String str;
        C24750yX.A0G(context, 0);
        G3I g3i = (G3I) C273418w.A0D(this.A02);
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        String str3 = g3i.A02;
        if (str3 == null || !str3.equals(str2) || (str = g3i.A01) == null || !str.equals("ME_SETTINGS")) {
            g3i.A02 = str2;
            g3i.A01 = "ME_SETTINGS";
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(g3i.A03), C18M.A00(1637));
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1M(c62112rgA0A, "ME_SETTINGS");
                AbstractC165617oR.A12(c62112rgA0A, str2);
            }
        }
        GRY gryA00 = GRY.A00();
        GRY.A01(context, gryA00, 2132023579);
        gryA00.A00 = EnumC34131dQ.A5n;
        return GLA.A00(gryA00, new Gv3(12, context, fbUserSession, this));
    }

    public final boolean A01(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        C34339GIv c34339GIv = (C34339GIv) C273418w.A0D(this.A01);
        C0M4 c0m4 = c34339GIv.A04;
        c0m4.get();
        C1BN.A09();
        if (C18N.A1V(C1DO.A07, C1CO.A08(), 36310787394569602L) && AbstractC272018e.A09(c34339GIv.A05, 98345) != null) {
            C2AO c2ao = (C2AO) c0m4.get();
            C1BN.A09();
            if (!C18N.A1X(C1CO.A08(), 36310787395683723L) || !c2ao.A0A()) {
                if (!C121695oB.A01((ShortcutManager) context.getSystemService(ShortcutManager.class), AbstractC10760Rg.A0Z("BusinessInboxShortcut", ((FbUserSessionImpl) fbUserSession).A00)) && C34339GIv.A01(c34339GIv)) {
                    return true;
                }
            }
        }
        return false;
    }
}
