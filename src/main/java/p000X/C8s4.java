package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.8s4 */
/* loaded from: classes5.dex */
public final class C8s4 implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f509$t;
    public final Object A00;

    public C8s4(Object obj, int i) {
        this.f509$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        EnumC52332Tp enumC52332Tp;
        String string;
        Object next;
        ParticipantInfo participantInfo;
        UserKey userKey;
        String str;
        switch (this.f509$t) {
            case 0:
                if (threadSummary != null) {
                    String str2 = threadSummary.A1r;
                    C24750yX.A0C(str2);
                    C4GG it = threadSummary.A1B.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        C24750yX.A0C(next2);
                        String str3 = ((ThreadParticipant) next2).A05.A0G.f3830id;
                        if (str3 != null && !str2.equals(str3)) {
                            ((C51442Pk) ((C74P) this.A00).A01.A00.get()).BeC(str3);
                        }
                    }
                    break;
                }
                break;
            case 1:
                C166387pw c166387pw = (C166387pw) this.A00;
                FbUserSession fbUserSession = c166387pw.A01;
                if (!AbstractC171517zU.A02(fbUserSession, threadSummary)) {
                    C166387pw.A01(c166387pw, threadSummary);
                    C166387pw.A00(c166387pw, threadSummary);
                    break;
                } else {
                    Long lA12 = null;
                    if (threadSummary != null) {
                        Long l = threadSummary.A1Y;
                        if (l != null) {
                            lA12 = l;
                        } else {
                            ThreadKey threadKey = threadSummary.A0i;
                            if (threadKey != null) {
                                lA12 = AbstractC165607oQ.A12(threadKey);
                            }
                        }
                    }
                    AbstractC171517zU.A01(c166387pw.A00, fbUserSession, String.valueOf(lA12), new C22532AnB(25, threadSummary, c166387pw));
                    break;
                }
            case 2:
                C113035Rq c113035Rq = (C113035Rq) this.A00;
                ThreadSummaryDataModel threadSummaryDataModel = AbstractC112995Rj.A00;
                if (threadSummary != null) {
                    threadSummaryDataModel = new ThreadSummaryDataModel(threadSummary, "", "SUCCESS");
                }
                c113035Rq.A08 = false;
                ((C22G) c113035Rq.A05.A00.get()).A00(c113035Rq, threadSummaryDataModel);
                break;
            case 3:
                C141746k7 c141746k7 = (C141746k7) this.A00;
                c141746k7.A01 = threadSummary != null ? threadSummary.A13 : null;
                c141746k7.A02 = threadSummary != null ? threadSummary.A1B : null;
                Set set = c141746k7.A0A;
                C141746k7.A02(c141746k7, AbstractC12100Xa.A0m(set), 0L);
                set.clear();
                break;
            case 4:
                ((C40995JaQ) this.A00).A09.A0C = threadSummary;
                break;
            case 5:
                if (threadSummary != null && (enumC52332Tp = threadSummary.A0U) != null && (string = enumC52332Tp.toString()) != null) {
                    C174008Al c174008Al = (C174008Al) this.A00;
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c174008Al.A01)).ACl("unsupported_thread_type", 408168895);
                    interfaceC09250JqACl.A8c(AbstractC76793hO.A00(94), c174008Al.A02.A06.name());
                    interfaceC09250JqACl.A8c("thread_sub_type", string);
                    EnumC28021Bz enumC28021Bz = c174008Al.A03;
                    if (enumC28021Bz != null) {
                        interfaceC09250JqACl.A8c(Property.SYMBOL_Z_ORDER_SOURCE, enumC28021Bz.name());
                    }
                    interfaceC09250JqACl.report();
                    break;
                }
                break;
            default:
                if (threadSummary != null && threadSummary.A0i.A1F()) {
                    ImmutableList immutableList = threadSummary.A1B;
                    if (immutableList.size() == 2) {
                        Iterator<E> it2 = immutableList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                ThreadParticipant threadParticipant = (ThreadParticipant) next;
                                C24750yX.A0F(threadParticipant);
                                if (!C24750yX.areEqual(C2NN.A00(threadParticipant).f3830id, threadSummary.A1r)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        ThreadParticipant threadParticipant2 = (ThreadParticipant) next;
                        if (threadParticipant2 != null && (participantInfo = threadParticipant2.A05) != null && (userKey = participantInfo.A0G) != null && (str = userKey.f3830id) != null) {
                            FbUserSession fbUserSession2 = ((C168567uR) this.A00).A00;
                            Executor executorA1F = AbstractC93734aB.A1F(16437);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06("callee_id", str);
                            graphQlQueryParamSetA0U.A03("log_exposure");
                            C1E6.A0E(new H8E(str, 1), ((C1OB) C1C7.A02(null, fbUserSession2, 16586)).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C8A4.class, null, "MsgrCallingRequireConfirmationForCalleeQuery", null, "fbandroid", null, -943418403, 0, 1175548228L, 1175548228L, false, true))), executorA1F);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
