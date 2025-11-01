package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Date;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class GDW {
    public final C273418w A04 = C273318u.A00(101067);
    public final C273418w A02 = C273318u.A00(101068);
    public final C273418w A01 = C273318u.A00(101064);
    public final C273418w A03 = C273318u.A00(101065);
    public final C273418w A00 = AbstractC93734aB.A0d();

    public final MutableLiveData A00(Context context, FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C18N.A1X(ECF.A0w(82554), 72343484241029093L)) {
            C273418w.A0G(this.A02);
            return GEa.A00(context, fbUserSession, j).A00(j);
        }
        G08 g08 = (G08) C273418w.A0D(this.A04);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("community_id", String.valueOf(j));
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30867EdI.class, null, "CommunityUserSettingsQuery", null, "fbandroid", null, 188930305, 0, 3479976010L, 3479976010L, false, true)));
        C273418w.A0J(g08.A01, ED8.A00(g08, mutableLiveDataA0A, 12), settableFutureA0T);
        return mutableLiveDataA0A;
    }

    public final void A01(Context context, FbUserSession fbUserSession, long j) {
        C18O.A1K(fbUserSession, 0, context);
        A02(context, fbUserSession, new C31747Erm(null, false), null, j);
    }

    public final void A02(Context context, FbUserSession fbUserSession, C31747Erm c31747Erm, Function0 function0, long j) {
        long jA07;
        int iA07;
        if (C18N.A1X(ECF.A0w(82554), 72343484241029093L)) {
            if (c31747Erm.A01) {
                Date date = c31747Erm.A00;
                iA07 = date != null ? (int) AbstractC93734aB.A07(date.getTime()) : -1;
            } else {
                iA07 = 0;
            }
            C33728Fud c33728Fud = (C33728Fud) C273418w.A0D(this.A01);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("community_id", String.valueOf(j));
            graphQlQueryParamSetA0U.A05("notification_muted_until", Integer.valueOf(iA07));
            C273418w.A0J(c33728Fud.A00, EDM.A00(function0, 13), AbstractC22359AkK.A0t(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30864EdF.class, "CommunityNotificationMuteSettingQuery", null, null, "fbandroid", -1488874723, 0, 649147661L, 649147661L, false, true))));
            return;
        }
        C273418w.A0G(this.A02);
        C32926FfB c32926FfBA00 = GEa.A00(context, fbUserSession, j);
        if (c31747Erm.A01) {
            Date date2 = c31747Erm.A00;
            jA07 = date2 != null ? AbstractC93734aB.A07(date2.getTime()) : -1L;
        } else {
            jA07 = 0;
        }
        C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(c32926FfBA00.A03);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35682Gyf(c52742Wq, mailboxFutureImplA04, 2, j, jA07), false);
        if (function0 != null) {
            function0.invoke();
        }
    }
}
