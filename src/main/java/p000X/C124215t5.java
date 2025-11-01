package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.5t5 */
/* loaded from: classes4.dex */
public final class C124215t5 extends C4C0 {
    public C114155Xi A00;
    public final Context A03 = C18N.A0D();
    public final C273418w A02 = C273518x.A00(147528);
    public final C273418w A01 = AbstractC93734aB.A0W();

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        final C114155Xi c114155Xi = (C114155Xi) AbstractC93744aC.A0c(this.A03, 1, 131383);
        c114155Xi.A0B = new Ny5(c114155Xi, 1);
        c114155Xi.A0A = C124255t9.A00(c114155Xi.A00, fbUserSession, new InterfaceC162487io() { // from class: X.5t8
            @Override // p000X.InterfaceC162487io
            public void CcA() {
                final C114155Xi c114155Xi2 = c114155Xi;
                C273418w.A07(c114155Xi2.A01).A06(new Runnable() { // from class: X.66E
                    public static final String __redex_internal_original_name = "MeTabBadgeCountProvider$initialize$2$onUnseenCountUpdated$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C124345tK c124345tK = c114155Xi2.A09;
                        if (c124345tK != null) {
                            c124345tK.A00();
                        }
                    }
                });
            }
        });
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c114155Xi.A02);
        C28051Cd c28051Cd = C30721Ph.A0G;
        C4GU c4gu = c114155Xi.A0B;
        String str = "settingsTabBadgeListener";
        if (c4gu != null) {
            fbSharedPreferencesA0B.CmX(c4gu, c28051Cd);
            FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c114155Xi.A02);
            C28051Cd c28051Cd2 = C30721Ph.A0H;
            C4GU c4gu2 = c114155Xi.A0B;
            if (c4gu2 != null) {
                fbSharedPreferencesA0B2.CmX(c4gu2, c28051Cd2);
                FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(c114155Xi.A02);
                C28051Cd c28051Cd3 = C23A.A0Q;
                C24750yX.A0D(c28051Cd3);
                C4GU c4gu3 = c114155Xi.A0B;
                if (c4gu3 != null) {
                    fbSharedPreferencesA0B3.CmX(c4gu3, c28051Cd3);
                    ((C4C0) C1C7.A05(fbUserSession, 99138)).A04(fbUserSession, c114155Xi.A08);
                    C124255t9 c124255t9 = c114155Xi.A0A;
                    if (c124255t9 != null) {
                        c124255t9.A03("settings");
                        c114155Xi.A09 = new C124345tK(fbUserSession, this);
                        this.A00 = c114155Xi;
                        ((InterfaceC88614Az) C273418w.A0D(this.A02)).DDo(C0RG.A0N, C0RG.A01, new RunnableC124355tL(fbUserSession, this), "settings_badging");
                        return;
                    }
                    str = "meSettingsUnseenCountProvider";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C114155Xi c114155Xi = this.A00;
        if (c114155Xi != null) {
            c114155Xi.A09 = null;
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c114155Xi.A02);
            C28051Cd c28051Cd = C30721Ph.A0G;
            C4GU c4gu = c114155Xi.A0B;
            String str = "settingsTabBadgeListener";
            if (c4gu != null) {
                fbSharedPreferencesA0B.DH1(c4gu, c28051Cd);
                FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c114155Xi.A02);
                C28051Cd c28051Cd2 = C30721Ph.A0H;
                C4GU c4gu2 = c114155Xi.A0B;
                if (c4gu2 != null) {
                    fbSharedPreferencesA0B2.DH1(c4gu2, c28051Cd2);
                    FbSharedPreferences fbSharedPreferencesA0B3 = C273418w.A0B(c114155Xi.A02);
                    C28051Cd c28051Cd3 = C23A.A0Q;
                    C24750yX.A0D(c28051Cd3);
                    C4GU c4gu3 = c114155Xi.A0B;
                    if (c4gu3 != null) {
                        fbSharedPreferencesA0B3.DH1(c4gu3, c28051Cd3);
                        ((C4C0) C1C7.A02(null, fbUserSession, 99138)).A03(fbUserSession, c114155Xi.A08);
                        C124255t9 c124255t9 = c114155Xi.A0A;
                        if (c124255t9 == null) {
                            str = "meSettingsUnseenCountProvider";
                        } else {
                            c124255t9.A04("settings");
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        this.A00 = null;
    }
}
