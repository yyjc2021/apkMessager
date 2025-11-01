package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.CuN */
/* loaded from: classes6.dex */
public final class C27400CuN {
    public void A00(FbUserSession fbUserSession, String str, long j, long j2) {
        if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325690928356069L)) {
            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 69476);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (interfaceExecutorC879147rA0P.CtE(new DTE(mailboxFeatureA0Z, mailboxFutureImplA04, str, 1, j, j2))) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
            return;
        }
        C26890ClE c26890ClE = (C26890ClE) AbstractC272018e.A05(82496);
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(j2);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(95);
        c58472jeA0H.A0A("start_timestamp_sec", strValueOf);
        c58472jeA0H.A0A("end_timestamp_sec", strValueOf2);
        c58472jeA0H.A0A("time_zone_id", str);
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(96);
        c58472jeA0H2.A0A("device_timezone", str);
        c58472jeA0H2.A0A(AbstractC93724aA.A00(1102), strValueOf2);
        c58472jeA0H2.A0B(AbstractC56223RyW.A00(36), C24750yX.A07(c58472jeA0H));
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        c06tA02.A0I(c58472jeA0H2.A03(), "ms_payload");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0U, "data");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BCD.class, "MessengerScreenTimeSyncMutation", null, "data", "fbandroid", -301068415, 384, 3727167090L, 3727167090L, false, true));
        FbInjector.A00();
        SettableFuture settableFutureA0k = AbstractC22360AkL.A0k(fbUserSession, c99824lLA02);
        C273418w.A0J(c26890ClE.A00, new C28516Dc6(5), settableFutureA0k);
    }
}
