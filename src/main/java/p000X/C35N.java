package p000X;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.concurrent.TimeUnit;

/* renamed from: X.35N */
/* loaded from: classes2.dex */
public final class C35N extends AbstractC1519779e implements InterfaceC162757jJ, InterfaceC119305js {
    public final C273418w A00 = C273518x.A00(67643);

    /* JADX WARN: Removed duplicated region for block: B:26:0x002e  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        boolean z;
        C24750yX.A0G(contextualFilter, 1);
        String strBGH = ((FbSharedPreferences) ((C58302jL) C273418w.A0D(this.A00)).A01.A00.get()).BGH(AbstractC58312jM.A00);
        if (strBGH == null) {
            strBGH = "";
        }
        if (!strBGH.equals("")) {
            z = strBGH.length() != 0;
        }
        return !Boolean.parseBoolean(contextualFilter._value) ? !z : z;
    }

    @Override // p000X.InterfaceC162757jJ
    public void BTv(C27048Cnz c27048Cnz) {
        try {
            FbUserSession fbUserSessionA02 = C1BN.A02();
            C58302jL c58302jL = (C58302jL) C273418w.A0D(this.A00);
            C24750yX.A0G(fbUserSessionA02, 0);
            if (!Looper.getMainLooper().isCurrentThread()) {
                C0M4 c0m4 = c58302jL.A01.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = AbstractC58312jM.A01;
                long jA06 = C18O.A06(fbSharedPreferencesA0R, c28051Cd);
                C0M4 c0m42 = c58302jL.A00.A00;
                if (C18P.A0F(c0m42) - jA06 > TimeUnit.DAYS.toMillis(1L)) {
                    String strA02 = ((N2y) AbstractC272018e.A05(132464)).A02();
                    long jA0F = C18P.A0F(c0m42);
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.CkF(AbstractC58312jM.A00, strA02);
                    c48cA0U.CkB(c28051Cd, jA0F);
                    c48cA0U.commit();
                }
            }
        } catch (Exception unused) {
        }
        ((AbstractC879847y) c27048Cnz.A00).A0U(C0Es.A00);
    }
}
