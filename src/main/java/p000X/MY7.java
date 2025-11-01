package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class MY7 {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;

    public final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities, Integer num, String str, String str2, long j) {
        String str3;
        AbstractC62092re abstractC62092re;
        String str4 = str;
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(str2, 4);
        C24750yX.A0G(capabilities, 6);
        C24750yX.A0G(C0RG.A00, 6);
        if (!((C54182bI) C273418w.A0D(this.A04)).A00(threadKey)) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "message_id");
            if (str != null) {
                C06T.A00(c06tA0Q, str4, "reaction");
                str3 = "ADD_REACTION";
            } else {
                str3 = "REMOVE_REACTION";
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str3, "action");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45640Lha.class, "MessageReactionMutation", null, "input", "fbandroid", 640614266, 384, 305992796L, 305992796L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA02, 3815554831804296L);
            ListenableFuture listenableFutureA05 = c1obA02.A05(c99824lLA02, C1081055s.A02);
            C179048bI c179048bI = (C179048bI) AbstractC93754aD.A0m(this.A01, fbUserSession, 115224);
            C273418w.A0J(this.A02, new C45188LWi(context, fbUserSession, this, c179048bI.A01(str4, str2), c179048bI, str4, str2), listenableFutureA05);
            return;
        }
        if (threadKey != null) {
            long jA0x = threadKey.A0x();
            C179048bI c179048bI2 = (C179048bI) AbstractC93754aD.A0m(this.A01, fbUserSession, 115224);
            MailboxCallback nsR = new NsR(context, fbUserSession, null, this, c179048bI2.A01(str4, str2), c179048bI2, str2, str4);
            C22388Ako c22388Ako = !C2TH.A07(threadSummary) ? null : new C22388Ako(threadSummary, 113);
            InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
            long jA09 = AbstractC93734aB.A09(((UserKey) AbstractC272018e.A09(interfaceC76673fl, 66272)).f3830id);
            if (C177538Vm.A00((C177538Vm) C273418w.A0D(this.A05), threadSummary, capabilities)) {
                AbstractC47395MhQ.A00(nsR, c22388Ako, (C46268LvK) C1C7.A02(null, fbUserSession, 99767), num, str2, str4, jA09, jA0x, j, false);
                return;
            }
            if (C18N.A1X(C1CO.A08(), 36315885523052891L)) {
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A03(interfaceC76673fl, fbUserSession, 82292);
                if (str == null) {
                    str4 = "";
                }
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                AbstractC62092re abstractC62092reA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(abstractC62092reA04, interfaceExecutorC879147rARm, new C59070Thj(abstractC62092reA04, mailboxFeature, str2, str4, 0, jA0x, j, jA09), false);
                abstractC62092re = abstractC62092reA04;
            } else {
                C877146l c877146l = (C877146l) C1C7.A03(interfaceC76673fl, fbUserSession, 65701);
                if (str == null) {
                    str4 = "";
                }
                Long lValueOf = Long.valueOf(j);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm2);
                int iA00 = AbstractC1070851f.A00("reactToMessage", "mca");
                c1070751e.A00 = iA00;
                boolean zCtE = interfaceExecutorC879147rARm2.CtE(new NsW(c1070751e, AbstractC1070851f.A01(null), c877146l, lValueOf, str4, str2, iA00, jA0x));
                if (!zCtE) {
                    c1070751e.cancel(false);
                }
                AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                abstractC62092re = c1070751e;
            }
            abstractC62092re.addResultCallback(nsR);
        }
    }
}
