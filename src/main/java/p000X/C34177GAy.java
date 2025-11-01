package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.GAy */
/* loaded from: classes7.dex */
public final class C34177GAy {
    public int A00;
    public int A01;
    public final FbUserSession A02 = C18P.A0K();
    public final C273418w A03 = C273318u.A00(99478);
    public final C273418w A04 = C273318u.A00(99879);
    public final QuickPerformanceLogger A05 = AbstractC22359AkK.A0m();

    public final void A00(Context context, String str, int i) {
        boolean zA1Y = AbstractC22357AkI.A1Y(str);
        this.A05.markerStart(802757638, zA1Y);
        C43778Kl0 c43778Kl0 = new C43778Kl0(this, context, str, i, 1);
        FbUserSession fbUserSession = this.A02;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 99116);
        C0M4 c0m4 = this.A04.A00;
        int i2 = (int) ECG.A0Q(c0m4).A06;
        int i3 = (int) (i2 * ECG.A0Q(c0m4).A00);
        if (!ECG.A0Q(c0m4).A0H) {
            EDK edkA01 = EDK.A01(c43778Kl0, this, 13);
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c273418wA02);
            long j = ECG.A0Q(c0m4).A0C;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, zA1Y ? 1 : 0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            int iA00 = AbstractC62092re.A00(edkA01, c1070751eA07, "loadSearchEntities");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new NsL(c1070751eA07, mailboxFeatureA0Z, i2, iA00, i3, 1, j), zA1Y), iA00);
            return;
        }
        Executor executorA1F = AbstractC93734aB.A1F(16437);
        C273418w c273418wA0L = C18N.A0L();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Integer.valueOf(i3), "num_contacts");
        C06T.A00(c06tA0Q, Integer.valueOf(i2 - i3), "num_groups");
        C06T.A00(c06tA0Q, ECG.A0Q(c0m4).A0C == 7776000000L ? "last_90_days" : "last_30_days", "time_window");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "request");
        SettableFuture settableFutureA06 = c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30889Ede.class, null, "MessagingContactSearchRetrieval", null, "fbandroid", null, -809030175, zA1Y ? 1 : 0, 1690334115L, 1690334115L, zA1Y, true)));
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99770);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature, zA1Y ? 1 : 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, EDK.A01(mailboxFeature, mailboxFutureImplA04, 66), zA1Y);
        C1E6.A0E(new C35946H8k(1, AnonymousClass001.A0t(), mailboxFeature, AnonymousClass001.A0t(), AnonymousClass001.A0t(), c43778Kl0, this, c273418wA0L), settableFutureA06, executorA1F);
    }
}
