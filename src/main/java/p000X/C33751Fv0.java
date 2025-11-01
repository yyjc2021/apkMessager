package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.Fv0 */
/* loaded from: classes7.dex */
public final class C33751Fv0 {
    public FbUserSession A00;

    public static ListenableFuture A00(CallerContext callerContext, C33751Fv0 c33751Fv0, ImmutableList immutableList) {
        ThreadSummary threadSummaryA05;
        FbUserSession fbUserSession = c33751Fv0.A00;
        C36611i3 c36611i3 = (C36611i3) AbstractC29061Hl.A06(fbUserSession, 16671);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e);
            if (C36611i3.A00(c36611i3, threadKeyA0m).Bbv(threadKeyA0m, 0) && (threadSummaryA05 = c36611i3.A05(threadKeyA0m)) != null) {
                linkedHashMapA10.put(threadKeyA0m, threadSummaryA05);
            }
        }
        List listA0q = AbstractC12100Xa.A0q(immutableList, linkedHashMapA10.keySet());
        if (listA0q.isEmpty()) {
            return ECF.A18(ImmutableList.copyOf(linkedHashMapA10.values()));
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fetchThreadParams", new FetchThreadParams(EnumC28211Dd.A03, null, new ThreadCriteria(null, listA0q), null, 20, 0L, false, false, false, false, true));
        try {
            return C2AA.A02(ECW.A01(new C29706Dwz(36, linkedHashMapA10, listA0q), 13), C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, (BlueServiceOperationFactory) AbstractC272018e.A05(65947), C18M.A00(1317), -1470543616), true), C26G.A01);
        } catch (Throwable th) {
            return AbstractC165617oR.A0h(th);
        }
    }
}
