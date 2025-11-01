package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.push.constants.PushProperty;
import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F3i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32168F3i extends AbstractC89044Df {
    public static H97 A04(C1NL c1nl, C32167F3h c32167F3h) {
        return C32167F3h.A00(c1nl.A02, c32167F3h);
    }

    public static C101144ns A05(C32167F3h c32167F3h) {
        return (C101144ns) c32167F3h.A02.get();
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A09(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0U(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!(this instanceof C32167F3h)) {
            throw C0RU.createAndThrow();
        }
        C32167F3h c32167F3h = (C32167F3h) this;
        ((C1XE) c32167F3h.A03.get()).A04(C28Q.A05, "fetchMoreThreads (CSH).");
        H97 h97A04 = A04(c1nl, c32167F3h);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchMoreThreadsResult fetchMoreThreadsResult = (FetchMoreThreadsResult) operationResultBQf.A0A();
            C101144ns c101144nsA05 = A05(c32167F3h);
            ((C48332Ba) C1C7.A04(c101144nsA05.A00, 65744)).A03(fetchMoreThreadsResult.A06);
            C101074nl c101074nl = c101144nsA05.A03;
            EnumC28011By enumC28011By = fetchMoreThreadsResult.A02;
            ThreadsCollection threadsCollection = fetchMoreThreadsResult.A03;
            Preconditions.checkArgument(enumC28011By != null);
            C101104no c101104noA05 = C101074nl.A05(c101074nl);
            try {
                C56B c56bA00 = C101074nl.A00(c101074nl, enumC28011By);
                C4GG it = threadsCollection.A01.iterator();
                while (it.hasNext()) {
                    ThreadSummary threadSummaryA0M = C18N.A0M(it);
                    C101074nl.A0N(c101074nl, threadSummaryA0M.A0i);
                    c56bA00.A02(threadSummaryA0M);
                    C101074nl.A0K(c101074nl, enumC28011By, null, threadSummaryA0M);
                }
                boolean z = threadsCollection.A02;
                c56bA00.A06.A01();
                c56bA00.A02 = z;
                c101074nl.A0F.A08(enumC28011By, c56bA00, "addMoreThreadsToThreadList");
                if (c101104noA05 != null) {
                    c101104noA05.close();
                }
                h97A04.close();
                return operationResultBQf;
            } finally {
            }
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } finally {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0j(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0k(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0o(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!(this instanceof C32167F3h)) {
            throw C0RU.createAndThrow();
        }
        C32167F3h c32167F3h = (C32167F3h) this;
        C0M4 c0m4 = c32167F3h.A08;
        C33706FuD c33706FuD = (C33706FuD) c0m4.get();
        FbUserSession fbUserSession = c32167F3h.A01;
        ((C35261ff) C273418w.A0D(c33706FuD.A00)).A01("a_m_pm_start");
        Bundle bundle = c1nl.A00;
        PushProperty pushProperty = (PushProperty) bundle.getParcelable("pushProperty");
        OneTraceInfo oneTraceInfo = (OneTraceInfo) bundle.getParcelable(C18M.A00(522));
        CallerContext callerContext = c1nl.A02;
        String strA00 = AbstractC33242FmI.A00(oneTraceInfo);
        H97 h97A00 = C32167F3h.A00(callerContext, c32167F3h);
        try {
            ThreadKey threadKey = ((Message) bundle.getParcelable("message")).A0V;
            ThreadSummary threadSummaryBJ9 = c32167F3h.A0F.BJ9(threadKey);
            if (threadSummaryBJ9 == null) {
                FetchThreadParams fetchThreadParams = new FetchThreadParams(EnumC28211Dd.A03, null, ThreadCriteria.A02.A00(threadKey), null, 20, 0L, false, false, false, false, false);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("fetchThreadParams", fetchThreadParams);
                String str = c1nl.A05;
                threadSummaryBJ9 = ((FetchThreadResult) c32167F3h.A0Z(c4g0, new C1NL(bundleA0G, c1nl.A01, callerContext, c1nl.A03, c1nl.A04, str, "fetch_thread")).A0A()).A05;
            }
            boolean zA1X = C18N.A1X(C1CO.A08(), 36316345081408559L);
            if (zA1X) {
                Message message = (Message) bundle.getParcelable("message");
                if (strA00 != null && !strA00.isEmpty()) {
                    ((C105114wV) c32167F3h.A0D.get()).A02(strA00, null, 0, 555, 0);
                }
                if (message != null && pushProperty != null) {
                    ((ExecutorService) c32167F3h.A04.get()).execute(new RunnableC36102HEs(c32167F3h, message, threadSummaryBJ9, oneTraceInfo, pushProperty));
                }
            }
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            NewMessageResult newMessageResult = (NewMessageResult) operationResultBQf.A0A();
            if (newMessageResult != null) {
                Message messageA00 = ((C208649vm) c32167F3h.A09.get()).A00(fbUserSession, newMessageResult.A01);
                A05(c32167F3h).A0B(newMessageResult, -1L);
                ThreadKey threadKey2 = messageA00.A0V;
                if (threadKey2 != null) {
                    ECF.A0e(c32167F3h.A07).A09(fbUserSession, threadKey2, "CacheServiceHandler.handlePushedMessage");
                }
                if (!zA1X) {
                    ((GSF) c32167F3h.A0A.get()).A04(fbUserSession, messageA00, threadSummaryBJ9, oneTraceInfo, pushProperty);
                }
                ((C35261ff) C273418w.A0D(((C33706FuD) c0m4.get()).A00)).A01("a_m_pm_finish");
            } else {
                ((C35261ff) C273418w.A0D(((C33706FuD) c0m4.get()).A00)).A01("a_m_pm_skip");
            }
            h97A00.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A00.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0p(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0q(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0x(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }
}
