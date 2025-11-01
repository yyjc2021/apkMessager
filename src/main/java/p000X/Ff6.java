package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.google.common.base.Platform;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ff6 {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public ListenableFuture A00(FbUserSession fbUserSession, FetchThreadParams fetchThreadParams, String str, String str2, long j) {
        String str3 = str;
        if (Platform.stringIsNullOrEmpty(str3) && j <= 0) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("fetchThreadParams", fetchThreadParams);
            C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(EGW.class), (BlueServiceOperationFactory) this.A01.get(), str2, 343971507);
            this.A03.get();
            return !c1erA00.A01.A02 ? C1ER.A00(c1erA00, true) : C1E6.A09(OperationResult.A02(EnumC37701k2.CANCELLED));
        }
        if (str == null) {
            str3 = "";
        }
        FYD fyd = new FYD();
        if ((str3 == null || str3.length() == 0) && j <= 0) {
            throw AbstractC93744aC.A0V();
        }
        fyd.A01 = fetchThreadParams;
        fyd.A02 = str3;
        fyd.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C34673GdR c34673GdR = (C34673GdR) this.A02.get();
        String str4 = fyd.A02;
        if ((str4 == null || str4.length() == 0) && fyd.A00 <= 0) {
            throw AbstractC93744aC.A0V();
        }
        Parcelable parcelable = fyd.A01;
        ThreadCriteria threadCriteria = ((FetchThreadParams) parcelable).A05;
        if (threadCriteria.A00.size() != 1) {
            throw AnonymousClass001.A0L("only one threadKey should be provided in ThreadCriteraia");
        }
        ThreadKey threadKeyA00 = threadCriteria.A00();
        if (threadKeyA00 == null) {
            throw AnonymousClass001.A0O();
        }
        int andIncrement = C34673GdR.A06.getAndIncrement();
        FbUserSession fbUserSessionA0A = ECJ.A0A(c34673GdR.A00);
        MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(c34673GdR.A03);
        int iA03 = C18O.A03(threadKeyA00);
        C24750yX.A0G(fbUserSessionA0A, 0);
        MessagingPerformanceLogger.A04(messagingPerformanceLoggerA0G).A04(fbUserSessionA0A, "deep_linking_fetch", iA03);
        C273418w.A0C(c34673GdR.A05).markerStart(5505173, andIncrement, "operation_v2", "fetch_thread");
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putParcelable("fetchThreadParams", parcelable);
        C1ER c1erA002 = C1EO.A00(bundleA0G2, fbUserSessionA0A, CallerContext.A06(C34673GdR.class), ECH.A0A(c34673GdR.A02), "fetch_thread", -261912893);
        C24750yX.A0C(c1erA002);
        C273418w.A0G(c34673GdR.A04);
        ListenableFuture listenableFutureA00 = !c1erA002.A01.A02 ? C1ER.A00(c1erA002, true) : C1E6.A09(OperationResult.A02(EnumC37701k2.CANCELLED));
        C24750yX.A0C(listenableFutureA00);
        C2AC c2acA00 = C2AA.A00(new KJF(4, fyd, threadKeyA00, fbUserSessionA0A, c34673GdR), listenableFutureA00, C273418w.A0E(c34673GdR.A01));
        C24750yX.A0F(c2acA00);
        C273418w.A0J(c34673GdR.A01, new C30634EYt(c34673GdR, andIncrement), c2acA00);
        return c2acA00;
    }
}
