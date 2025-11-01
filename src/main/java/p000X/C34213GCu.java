package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.DeleteThreadsParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.GCu */
/* loaded from: classes7.dex */
public final class C34213GCu {
    public final C273418w A00 = C273318u.A00(65947);
    public final C273418w A05 = AbstractC165607oQ.A0J();
    public final C273418w A01 = C273318u.A00(98353);
    public final C273418w A04 = C273318u.A00(99425);
    public final C273418w A03 = C273518x.A00(99909);
    public final C273418w A02 = ECF.A0Y();

    public final C1ER A00(FbUserSession fbUserSession, AbstractC45222La6 abstractC45222La6, ImmutableList immutableList, boolean z) {
        Integer numA00 = ((GBu) C273418w.A0D(this.A03)).A00(fbUserSession, C0RG.A00);
        Bundle bundleA0G = C18N.A0G();
        DeleteThreadsParams deleteThreadsParams = new DeleteThreadsParams();
        deleteThreadsParams.A00 = ImmutableList.copyOf((Collection) immutableList);
        deleteThreadsParams.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("deleteThreadsParams", deleteThreadsParams);
        C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, CallerContext.A0B("DeleteThreadsHelper"), ECH.A0A(this.A00), C18M.A00(1215), -680286431);
        C24750yX.A0C(c1erA00);
        C1EZ c1ezA09 = ECG.A09(c1erA00, true);
        C273418w.A0J(this.A05, new EZ4(fbUserSession, AbstractC29061Hl.A02(fbUserSession, 100187), this, immutableList, numA00), c1ezA09);
        C0M4 c0m4 = this.A02.A00;
        ((Executor) c0m4.get()).execute(new HE5(fbUserSession, this, immutableList));
        ((Executor) c0m4.get()).execute(new HE4(fbUserSession, this, immutableList));
        if (abstractC45222La6 != null) {
            C1E6.A0D(abstractC45222La6, c1ezA09);
        }
        return c1erA00;
    }

    public final void A01(FbUserSession fbUserSession, AbstractC45222La6 abstractC45222La6, ThreadKey threadKey) {
        C18O.A1K(fbUserSession, 0, threadKey);
        A00(fbUserSession, abstractC45222La6, AbstractC93734aB.A0y(threadKey), false);
    }
}
