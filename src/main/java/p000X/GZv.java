package p000X;

import android.app.NotificationChannel;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class GZv implements Preference.OnPreferenceChangeListener {

    /* renamed from: $t */
    public final int f1775$t;
    public final Object A00;

    public GZv(C40311pR c40311pR, int i) {
        this.f1775$t = i;
        this.A00 = c40311pR;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) throws JSONException, NumberFormatException {
        C5JT c5jt;
        boolean zA1U;
        String str;
        switch (this.f1775$t) {
            case 0:
                if (!preference.isPersistent()) {
                    preference.setPersistent(true);
                }
                C40311pR c40311pR = (C40311pR) this.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Click on checkbox: ");
                sbA0k.append((Object) preference.getTitle());
                C40311pR.A0G(c40311pR, AnonymousClass001.A0Z(obj, "new value: ", sbA0k));
                GC7 gc7 = (GC7) AbstractC29061Hl.A06(c40311pR.A09, 101048);
                C24750yX.A0K(obj, C18M.A00(1));
                gc7.A00(preference, AnonymousClass001.A1U(obj));
                break;
            case 1:
                C40311pR c40311pR2 = (C40311pR) this.A00;
                if (ECJ.A1Q(c40311pR2.A0U)) {
                    C40341pU c40341pU = (C40341pU) C273418w.A0D(c40311pR2.A0S);
                    FbUserSession fbUserSession = c40311pR2.A09;
                    C24750yX.A0K(obj, C18M.A00(1));
                    boolean zA1U2 = AnonymousClass001.A1U(obj);
                    C4GG c4ggA0e = C18N.A0e(C78753lI.A0F);
                    while (c4ggA0e.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(c4ggA0e);
                        NotificationChannel notificationChannelA04 = C40341pU.A04(c40341pU).A04(strA0h);
                        if (notificationChannelA04 != null) {
                            C24750yX.A0F(strA0h);
                            NotificationChannel notificationChannelA0E = c40341pU.A0E(strA0h);
                            if (notificationChannelA0E != null && zA1U2 != notificationChannelA0E.shouldShowLights()) {
                                C3E4.A00(notificationChannelA04, notificationChannelA0E);
                                notificationChannelA04.enableLights(zA1U2);
                                C40341pU.A08(notificationChannelA04, fbUserSession, c40341pU, "Updating channel light");
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                c5jt = (C5JT) C273418w.A0D(((C40311pR) this.A00).A0O);
                C24750yX.A0K(obj, C18M.A00(1));
                zA1U = AnonymousClass001.A1U(obj);
                str = null;
                c5jt.A08(zA1U, str);
                break;
            case 3:
                C24750yX.A0G(obj, 1);
                ((C40311pR) this.A00).A0v(AnonymousClass001.A1U(obj));
                break;
            case 4:
                C40311pR c40311pR3 = (C40311pR) this.A00;
                int i = Integer.parseInt(obj.toString());
                GBG gbg = (GBG) AbstractC29061Hl.A06(c40311pR3.A09, 101365);
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(gbg.A03);
                C35632Gwh c35632Gwh = new C35632Gwh(i, 0, gbg);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c35632Gwh);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new EEI(i, 7, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                C62112rg c62112rgA00 = GQR.A00((GQR) C273418w.A0D(gbg.A06));
                String str2 = i == 1 ? "mib" : "messenger";
                if (c62112rgA00.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA00, "app_selector_updated");
                    c62112rgA00.A7f("app_selected", str2);
                    c62112rgA00.Beo();
                    break;
                }
                break;
            default:
                c5jt = (C5JT) C273418w.A0D(((C40311pR) this.A00).A0O);
                C24750yX.A0K(obj, C18M.A00(1));
                zA1U = AnonymousClass001.A1U(obj);
                str = "unopened";
                c5jt.A08(zA1U, str);
                break;
        }
        return true;
    }
}
