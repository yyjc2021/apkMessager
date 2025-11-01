package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.GJe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34347GJe {
    public static final C34347GJe A00 = new C34347GJe();

    public final void A00(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(str, 1);
        if (fbUserSession == null || !C18N.A1X(C1CO.A03(), 72342423385285390L)) {
            AbstractC872243y.A00().C7i(str, str2);
            ((C1ZH) C272118f.A01(16645)).A00("notification_instance").Bet("notif_processing", AbstractC10760Rg.A0Z("Generic notification cancelled, wa_push_id:", str));
            C44L.A00(AppContext.A00()).A05(AbstractC10760Rg.A0Z(C18M.A00(746), str));
        }
    }
}
