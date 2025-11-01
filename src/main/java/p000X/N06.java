package p000X;

import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class N06 {
    public final C0M4 A03 = C271818c.A00(98421);
    public final C0M4 A02 = AbstractC93744aC.A0G();
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A00 = C271818c.A00(67929);

    public AuthenticationResultImpl A00(AbstractC38141kx abstractC38141kx, String str, String str2, boolean z) {
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("uid"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "access_token", null);
        String strA0J2 = C0FA.A0J(abstractC38141kx.A0G("user_storage_key"), "");
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "user_storage_key_prev", "");
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "machine_id", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "auth_secure_device_id", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "secret", null);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("session_cookies");
        String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx, "session_key", null);
        TriState triStateA04 = C0FA.A04(abstractC38141kx.A0G("confirmed"));
        String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx, "analytics_claim", null);
        Integer numValueOf = Integer.valueOf(C0FA.A02(abstractC38141kx.A0G("bpl_interstitial_version"), 0));
        boolean zA0L = C0FA.A0L(abstractC38141kx.A0G("is_account_confirmed"), true);
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kx, "has_encrypted_backup", false);
        boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kx, "is_msplit_account", false);
        boolean zA1T3 = AbstractC93744aC.A1T(abstractC38141kx, AbstractC76793hO.A00(75), false);
        boolean zA1T4 = AbstractC93744aC.A1T(abstractC38141kx, "is_dema_plus_account", false);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(FbInjector.A00());
        C462221m c462221m = (C462221m) this.A00.get();
        C24750yX.A0G(fbUserSessionA0N, 0);
        C28061Ce c28061Ce = C462221m.A01;
        if (strA0J != null) {
            if (!strA0J.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                C28061Ce c28061CeA03 = C28061Ce.A01.A03(c28061Ce, strA0J);
                C0M4 c0m4 = c462221m.A00.A00;
                if (!C18N.A0R(c0m4).BRj(c28061CeA03)) {
                    int i = zA1T ? 4 : 2;
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.Ck8(c28061CeA03, i);
                    c48cA0U.commit();
                }
            }
            String strA0q8 = AbstractC93744aC.A0q(abstractC38141kx, "consent_ux_phase3_group", null);
            if (strA0q8 != null) {
                C28051Cd c28051CdA0S = C18N.A0S(C1YB.A03, strA0J);
                C48c c48cA0V = C18P.A0V(this.A01);
                c48cA0V.CkF(c28051CdA0S, strA0q8);
                c48cA0V.commit();
            }
            boolean zA1T5 = AbstractC93744aC.A1T(abstractC38141kx, "is_in_ixt_migration", false);
            if (Boolean.valueOf(zA1T5) != null) {
                C18N.A1I(C18P.A0V(this.A01), C18N.A0S(C1YB.A0A, strA0J), zA1T5);
            }
        }
        AbstractC272018e.A05(115611);
        C28051Cd c28051CdA0S2 = C18N.A0S(C1YB.A04, strA0J);
        C28051Cd c28051CdA0S3 = C18N.A0S(C1YB.A0B, strA0J);
        C0M4 c0m42 = this.A01;
        C18N.A1I(C18P.A0V(c0m42).putBoolean(c28051CdA0S2, zA0L), c28051CdA0S3, !zA0L);
        if (strA0J != null) {
            C18N.A1I(C18P.A0V(c0m42), C18N.A0S(C1YB.A08, strA0J), zA1T2);
            C18N.A1I(C18P.A0V(c0m42), C18N.A0S(C1YB.A09, strA0J), zA1T3);
            C18N.A1I(C18P.A0V(c0m42), C18N.A0S(C1YB.A06, strA0J), zA1T4);
        }
        String strA0T = null;
        if (z) {
            try {
                if (abstractC38141kxA0G != null) {
                    strA0T = ((C47P) this.A03.get()).A0T(abstractC38141kxA0G);
                } else {
                    C18N.A0I(this.A02).DBI(AbstractC10760Rg.A0Z(str2, ":cookiesArrayMissing"), "server did not return session cookie when asked.");
                }
            } catch (IOException e) {
                C18N.A0I(this.A02).softReport(AbstractC10760Rg.A0Z(str2, ":IOException"), "Unable to serialize session cookie.", e);
            }
        }
        return new AuthenticationResultImpl(new FacebookCredentials(strA0J, strA0q, null, null, strA0T, strA0q5, strA0q6, str, strA0q7, false), triStateA04, numValueOf, strA0J, strA0q3, strA0q4, strA0J2, strA0q2);
    }
}
