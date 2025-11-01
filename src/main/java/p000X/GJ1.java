package p000X;

import android.content.Context;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GJ1 {
    public String A00;
    public final String A06 = ((C30851Pw) ECI.A0u(114698)).A03();
    public final C273418w A01 = C273318u.A00(98458);
    public final C273418w A04 = C273318u.A00(99099);
    public final Context A05 = C18N.A0D();
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03 = C273518x.A00(99096);

    public static final void A00(FbUserSession fbUserSession, GJ1 gj1, Boolean bool, Boolean bool2, String str) {
        C24750yX.A0G(fbUserSession, 0);
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        if (C24750yX.areEqual(str, "dialog_show")) {
            gj1.A00 = C18O.A0e();
        }
        G1V g1v = (G1V) C273418w.A0D(gj1.A03);
        C4MQ c4mq = (C4MQ) C273418w.A0D(g1v.A01);
        C1DO c1do = C1DO.A0A;
        long jAxU = c4mq.AxU(c1do, 18585594801820873L);
        long jA0A = C18N.A0A(c1do, AbstractC93744aC.A0L(g1v.A00), 36605791515647731L);
        if (jAxU == 0) {
            jAxU = jA0A;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = ((InterfaceC76423fI) C273418w.A0D(gj1.A01)).Csh().iterator();
        while (it.hasNext()) {
            DBLFacebookCredentials dBLFacebookCredentials = (DBLFacebookCredentials) it.next();
            if (!C24750yX.areEqual(dBLFacebookCredentials.mUserId, str2)) {
                String str3 = dBLFacebookCredentials.mUserId;
                C24750yX.A0C(str3);
                arrayListA0t.add(str3);
            }
        }
        C1NF c1nf = (C1NF) AbstractC187008qz.A00();
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "notification_permission_change");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7u("logged_out_uid", arrayListA0t);
            AbstractC22352AkD.A1D(c62112rgA00, str);
            c62112rgA00.A7f("device_id", gj1.A06);
            c62112rgA00.A7f("logged_in_uid", str2);
            c62112rgA00.A7f("intended_recip_id", null);
            c62112rgA00.A7f("impression_id", gj1.A00);
            c62112rgA00.A6X("permission_denial_count", C18N.A0l(C273418w.A0B(gj1.A02).Atr(AbstractC83223tV.A0k, 0)));
            c62112rgA00.Beo();
        }
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, AbstractC187008qz.A00(), "notification_permission_change_v2");
        if (c62112rgA0K.isSampled()) {
            int iA00 = bool2 != null ? ECH.A00(bool2.booleanValue() ? 1 : 0) : 0;
            c62112rgA0K.A7u("logged_out_uid", arrayListA0t);
            AbstractC22352AkD.A1D(c62112rgA0K, str);
            c62112rgA0K.A7f("device_id_from_client", gj1.A06);
            c62112rgA0K.A7f("logged_in_uid", str2);
            c62112rgA0K.A7f("intended_recip_id", null);
            AbstractC93734aB.A1M(c62112rgA0K, bool.equals(true) ? "mobile_settings_page" : "push_permission_dialog");
            C62112rg.A07(c62112rgA0K, "badge_setting", !C273418w.A0B(((C33984FzN) C273418w.A0D(gj1.A04)).A00).Ac7(AbstractC83223tV.A06, true) ? 1 : 2);
            c62112rgA0K.A5N(AbstractC93724aA.A00(1439), Boolean.valueOf(new C55322dd(gj1.A05).A00.areNotificationsEnabled()));
            c62112rgA0K.A7f("impression_id", gj1.A00);
            c62112rgA0K.A6X("permission_denial_count", C18N.A0l(C273418w.A0B(gj1.A02).Atr(AbstractC83223tV.A0k, 0)));
            c62112rgA0K.A6X("after_first_deny_interval", Long.valueOf(jAxU));
            C62112rg.A07(c62112rgA0K, "prev_state", iA00);
            c62112rgA0K.Beo();
        }
    }
}
