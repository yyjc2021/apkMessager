package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatModelManagerCompletionCallback;
import com.facebook.cameracore.ardelivery.xplat.models.XplatModelPaths;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class LVy extends XplatModelManagerCompletionCallback {
    public final /* synthetic */ OTR A00;
    public final /* synthetic */ NjK A01;
    public final /* synthetic */ ListenableFuture A02;

    public LVy(OTR otr, NjK njK, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A00 = otr;
        this.A01 = njK;
    }

    @Override // com.facebook.cameracore.ardelivery.xplat.models.XplatModelManagerCompletionCallback
    public void onFail(String str) {
        OTR otr = this.A00;
        C48338MzY c48338MzY = new C48338MzY();
        c48338MzY.A00 = EnumC46609MHr.MODEL_FETCH_FAILURE;
        c48338MzY.A01 = str;
        otr.BwO(null, c48338MzY.A00());
    }

    @Override // com.facebook.cameracore.ardelivery.xplat.models.XplatModelManagerCompletionCallback
    public void onSuccess(XplatModelPaths xplatModelPaths) {
        C24750yX.A0G(xplatModelPaths, 0);
        try {
            ListenableFuture listenableFuture = this.A02;
            if (listenableFuture.isDone() && AnonymousClass001.A1U(listenableFuture.get())) {
                this.A00.BwO(xplatModelPaths.aRModelPaths, null);
                return;
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        ListenableFuture listenableFuture2 = this.A02;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ScheduledExecutorService scheduledExecutorService = this.A01.A0H;
        C1E6.A0E(L9u.A00(xplatModelPaths, this.A00, 8), C1E6.A08(listenableFuture2, scheduledExecutorService, timeUnit, 20L), scheduledExecutorService);
    }
}
