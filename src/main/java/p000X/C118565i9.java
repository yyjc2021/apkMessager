package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.text.DateFormat;
import java.util.Locale;

/* renamed from: X.5i9 */
/* loaded from: classes4.dex */
public final class C118565i9 {
    public final C273418w A00;
    public final C273418w A01 = C18N.A0L();
    public final C273418w A02 = C273318u.A00(99478);
    public final C273418w A03;
    public final boolean A04;

    public C118565i9() {
        C273418w c273418wA00 = C273318u.A00(99879);
        this.A03 = c273418wA00;
        this.A00 = AbstractC93734aB.A0d();
        this.A04 = ((C104234uA) C273418w.A0D(c273418wA00)).A0J;
    }

    public final boolean A00(FbUserSession fbUserSession) {
        StringBuilder sbA0k;
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A03.A00;
        if (((MobileConfigUnsafeContext) C104234uA.A00((C104234uA) c0m4.get())).Ac4(72341444132084637L)) {
            C0M4 c0m42 = this.A01.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            long jAxM = fbSharedPreferencesA0R.AxM(AbstractC122935qb.A00(str), 0L);
            Locale locale = Locale.US;
            String str2 = DateFormat.getDateInstance(3, locale).format(Long.valueOf(jAxM));
            long j = ((C104234uA) c0m4.get()).A07 * ((C104234uA) c0m4.get()).A05 * 86400000;
            C0M4 c0m43 = this.A00.A00;
            if (C18P.A0F(c0m43) - jAxM > j) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Feature fetch task was not run since: ");
            } else {
                int iAkL = (int) C18N.A0R(c0m42).AkL(AbstractC122935qb.A04(str), 0.0d);
                int i = ((C104234uA) c0m4.get()).A04;
                if (iAkL < i) {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Not enough median features fetched: ");
                    sbA0k.append(iAkL);
                    sbA0k.append('/');
                    sbA0k.append(i);
                    String string = sbA0k.toString();
                    C18960nH.A0E("OdmlRankingHelper", string);
                    C5XT c5xt = (C5XT) C273418w.A0D(this.A02);
                    C24750yX.A0G(string, 1);
                    C5XT.A01(C5XU.FALLBACK_RANKING_SCORE_QUERIED, c5xt, string);
                } else {
                    long jAxM2 = C18N.A0R(c0m42).AxM(AbstractC122935qb.A03(str), 0L);
                    if (C18P.A0F(c0m43) - jAxM2 <= ((C104234uA) c0m4.get()).A0B * ((C104234uA) c0m4.get()).A05 * 86400000) {
                        C5XT.A00(C5XU.ODML_RANKING_SCORE_QUERIED, (C5XT) C273418w.A0D(this.A02), null, null, null, null);
                        return true;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("ODML ranking task was was not run since: ");
                    str2 = DateFormat.getDateInstance(3, locale).format(Long.valueOf(jAxM2));
                }
            }
            sbA0k.append(str2);
            String string2 = sbA0k.toString();
            C18960nH.A0E("OdmlRankingHelper", string2);
            C5XT c5xt2 = (C5XT) C273418w.A0D(this.A02);
            C24750yX.A0G(string2, 1);
            C5XT.A01(C5XU.FALLBACK_RANKING_SCORE_QUERIED, c5xt2, string2);
        }
        return false;
    }
}
