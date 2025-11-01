package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.EYm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30627EYm extends N1H {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ CreateGroupAggregatedLatencyLogger A03;
    public final /* synthetic */ HOM A04;
    public final /* synthetic */ SettableFuture A05;

    public C30627EYm(Context context, FbUserSession fbUserSession, CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger, HOM hom, SettableFuture settableFuture, long j) {
        this.A05 = settableFuture;
        this.A04 = hom;
        this.A03 = createGroupAggregatedLatencyLogger;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A01 = context;
    }

    @Override // p000X.N1H
    public void A01(OperationResult operationResult) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A0A();
        if (fetchThreadResult == null || (threadSummary = fetchThreadResult.A05) == null || (threadKey = threadSummary.A0i) == null) {
            this.A05.set(null);
            return;
        }
        this.A04.C89(threadKey);
        CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = this.A03;
        FbUserSession fbUserSession = this.A02;
        long j = this.A00;
        createGroupAggregatedLatencyLogger.A00(fbUserSession, j);
        C24750yX.A0G(fbUserSession, 0);
        AbstractC34250GEt.A01(createGroupAggregatedLatencyLogger.A03, FL8.A09, j);
        this.A05.set(threadSummary);
    }

    @Override // p000X.N1H
    public void A02(ServiceException serviceException) throws Resources.NotFoundException {
        Context context = this.A01;
        C125865w9 c125865w9 = (C125865w9) AbstractC165627oS.A12(context, 49309);
        C125865w9 c125865w92 = new C125865w9(context, c125865w9.A01, c125865w9.A02, c125865w9.A03, c125865w9.A04);
        Resources resources = context.getResources();
        String strA0q = AbstractC22360AkL.A0q(context);
        c125865w92.A02(new GRP(null, GUP.A00, serviceException, resources.getString(2132023279), strA0q, -1));
        this.A05.setException(serviceException);
    }
}
