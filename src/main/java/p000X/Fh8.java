package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class Fh8 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final void A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary) {
        String strA0g;
        String strValueOf;
        C24750yX.A0G(fbUserSession, 0);
        EnumC28011By enumC28011By = null;
        if (threadSummary != null) {
            ThreadKey threadKey2 = threadSummary.A0g;
            strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
            long j = threadSummary.A06;
            strValueOf = j > 0 ? String.valueOf(j) : null;
            enumC28011By = threadSummary.A0c;
        } else {
            strA0g = null;
            strValueOf = null;
        }
        ((C4HN) C273418w.A0D(this.A05)).DGi(fbUserSession, enumC28011By, threadKey, FL9.A08, strA0g, strValueOf);
        A02(fbUserSession, threadKey, false);
        A01(fbUserSession, threadKey, false);
        ((C32930FfL) C273418w.A0D(this.A03)).A00(threadKey, -1L);
    }

    public final void A01(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        GCE gce = (GCE) C273418w.A0D(this.A04);
        C28051Cd c28051Cd = C1DM.A08;
        C18P.A14(gce.A00.A00, C5S3.A03(threadKey), z);
        C273418w.A0G(this.A06);
        C30648EZi c30648EZi = new C30648EZi();
        String str = z ? "MENTIONS_MUTED" : "MENTIONS_NOT_MUTED";
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "mute_settings");
        C06T.A00(c06tA0Q, C18O.A0g(threadKey), "thread_fbid");
        C06T.A00(c06tA0Q, str2, "actor_id");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30648EZi).A00, "input");
        C99824lL c99824lL = new C99824lL(c30648EZi);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lL, 301578351120862L);
        c1obA02.A04(c99824lL);
    }

    public final void A02(FbUserSession fbUserSession, ThreadKey threadKey, boolean z) {
        ((GCE) C273418w.A0D(this.A04)).A00(threadKey, z);
        if (ThreadKey.A0Y(threadKey)) {
            return;
        }
        C273418w.A0G(this.A06);
        EZj eZj = new EZj();
        String str = z ? "REACTIONS_MUTED" : "REACTIONS_NOT_MUTED";
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "mute_settings");
        C06T.A00(c06tA0Q, C18O.A0g(threadKey), "thread_fbid");
        C06T.A00(c06tA0Q, str2, "actor_id");
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) eZj).A00, "input");
        C99824lL c99824lL = new C99824lL(eZj);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lL, 301578351120862L);
        c1obA02.A04(c99824lL);
    }
}
