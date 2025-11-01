package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class HFA implements Runnable {
    public static final String __redex_internal_original_name = "NotifSettingsUpdateHandler$updateSettings$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32904FeR A01;
    public final /* synthetic */ NotifSettingsUpdateHandler A02;
    public final /* synthetic */ C32888Fe2 A03;
    public final /* synthetic */ FXE A04;
    public final /* synthetic */ MailboxNullable A05;

    public HFA(FbUserSession fbUserSession, C32904FeR c32904FeR, NotifSettingsUpdateHandler notifSettingsUpdateHandler, C32888Fe2 c32888Fe2, FXE fxe, MailboxNullable mailboxNullable) {
        this.A05 = mailboxNullable;
        this.A02 = notifSettingsUpdateHandler;
        this.A00 = fbUserSession;
        this.A03 = c32888Fe2;
        this.A04 = fxe;
        this.A01 = c32904FeR;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C32266F8r c32266F8r = (C32266F8r) this.A05.value;
        if (c32266F8r != null) {
            NotifSettingsUpdateHandler notifSettingsUpdateHandler = this.A02;
            FbUserSession fbUserSession = this.A00;
            C32888Fe2 c32888Fe2 = this.A03;
            FXE fxe = this.A04;
            C32904FeR c32904FeR = this.A01;
            Gm5 gm5 = (Gm5) ((HRV) C273418w.A0D(notifSettingsUpdateHandler.A01));
            C24750yX.A0G(fbUserSession, 0);
            if (C18N.A1X(C273418w.A09(gm5.A01), 36322667271834904L)) {
                long jA0A = AbstractC22358AkJ.A0A(c32266F8r, 0);
                if (Gm5.A00(gm5) != jA0A) {
                    C28051Cd c28051Cd = C1DM.A08;
                    C28051Cd c28051Cd2 = C18P.A1O() ? C1DM.A3O : C1DM.A3I;
                    C48c c48cA0A = C273418w.A0A(gm5.A00);
                    c48cA0A.CkB(c28051Cd2, jA0A);
                    c48cA0A.commit();
                    ((GQR) C273418w.A0D(gm5.A02)).A03(fbUserSession, Gm5.A00(gm5));
                }
            }
            G2I g2i = (G2I) C273418w.A0D(notifSettingsUpdateHandler.A03);
            if (((C40351pV) C273418w.A0D(g2i.A01)).A07(fbUserSession)) {
                boolean z2 = c32266F8r.mResultSet.getBoolean(0, 4);
                C0M4 c0m4 = g2i.A00.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd3 = C1DM.A3T;
                if (fbSharedPreferencesA0R.Ac7(c28051Cd3, true) != z2) {
                    C18P.A14(c0m4, c28051Cd3, z2);
                    GQR gqr = (GQR) C273418w.A0D(g2i.A02);
                    if (GQR.A01(fbUserSession, gqr)) {
                        C62112rg c62112rgA00 = GQR.A00(gqr);
                        if (c62112rgA00.isSampled()) {
                            AbstractC22352AkD.A1D(c62112rgA00, "show_previews_client_synced");
                            c62112rgA00.A5N("toggle_enabled", Boolean.valueOf(z2));
                            c62112rgA00.Beo();
                        }
                    }
                }
            }
            C273418w.A0G(c32888Fe2.A02);
            boolean z3 = c32266F8r.mResultSet.getBoolean(0, 25);
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c32888Fe2.A00);
            C28051Cd c28051Cd4 = C1DM.A3M;
            if (z3 != fbSharedPreferencesA0B.Ac7(c28051Cd4, true)) {
                C18P.A14(c32888Fe2.A00.A00, c28051Cd4, z3);
            }
            C273418w.A0G(fxe.A02);
            ((MobileConfigUnsafeContext) AbstractC93734aB.A0o(fxe.A00, 0)).Ac4(72342990320575887L);
            if (c32904FeR.A00() && (z = c32266F8r.mResultSet.getBoolean(0, 28)) != C273418w.A0B(c32904FeR.A01).Ac7(c32904FeR.A03, true)) {
                C18N.A1I(C273418w.A0A(c32904FeR.A01), c32904FeR.A03, z);
            }
            C34372GKi c34372GKi = (C34372GKi) C273418w.A0D(notifSettingsUpdateHandler.A00);
            if (c34372GKi.A02(fbUserSession)) {
                boolean z4 = c32266F8r.mResultSet.getBoolean(0, 22);
                C0M4 c0m42 = c34372GKi.A01.A00;
                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
                C28051Cd c28051Cd5 = C1DM.A3J;
                if (fbSharedPreferencesA0R2.Ac7(c28051Cd5, true) != z4) {
                    C18P.A14(c0m42, c28051Cd5, z4);
                }
                boolean z5 = c32266F8r.mResultSet.getBoolean(0, ECJ.A1L() ? 31 : 23);
                FbSharedPreferences fbSharedPreferencesA0R3 = C18N.A0R(c0m42);
                C28051Cd c28051Cd6 = C1DM.A35;
                if (fbSharedPreferencesA0R3.Ac7(c28051Cd6, true) != z5) {
                    C18P.A14(c0m42, c28051Cd6, z5);
                }
                boolean z6 = c32266F8r.mResultSet.getBoolean(0, 27);
                FbSharedPreferences fbSharedPreferencesA0R4 = C18N.A0R(c0m42);
                C28051Cd c28051Cd7 = C1DM.A38;
                if (fbSharedPreferencesA0R4.Ac7(c28051Cd7, true) != z6) {
                    C18P.A14(c0m42, c28051Cd7, z6);
                }
                boolean z7 = c32266F8r.mResultSet.getBoolean(0, 30);
                FbSharedPreferences fbSharedPreferencesA0R5 = C18N.A0R(c0m42);
                C28051Cd c28051Cd8 = C1DM.A30;
                if (fbSharedPreferencesA0R5.Ac7(c28051Cd8, true) != z7) {
                    C18P.A14(c0m42, c28051Cd8, z7);
                }
            }
            GBG gbg = (GBG) AbstractC29061Hl.A06(fbUserSession, 101365);
            C273418w.A0G(gbg.A04);
            FbUserSession fbUserSession2 = gbg.A01;
            if (C40351pV.A00(fbUserSession2) || ((C40351pV) C273418w.A0D(gbg.A04)).A05(fbUserSession2)) {
                gbg.A07 = true;
                gbg.A00 = c32266F8r.mResultSet.getInteger(0, 17);
                GBG.A00(gbg, c32266F8r);
                GQR gqr2 = (GQR) C273418w.A0D(gbg.A06);
                int i = gbg.A00;
                C62112rg c62112rgA002 = GQR.A00(gqr2);
                String str = i == 1 ? "mib" : "messenger";
                if (c62112rgA002.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA002, "app_selector_client_synced");
                    c62112rgA002.A7f("app_selected", str);
                    c62112rgA002.Beo();
                }
            }
            C33811Fw7 c33811Fw7 = (C33811Fw7) C273418w.A0D(notifSettingsUpdateHandler.A02);
            boolean z8 = c32266F8r.mResultSet.getBoolean(0, 32);
            C0M4 c0m43 = c33811Fw7.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0R6 = C18N.A0R(c0m43);
            C28051Cd c28051Cd9 = C1DM.A3L;
            if (fbSharedPreferencesA0R6.Ac7(c28051Cd9, true) != z8) {
                C18P.A14(c0m43, c28051Cd9, z8);
            }
        }
    }
}
