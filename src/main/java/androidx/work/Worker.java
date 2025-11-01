package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.AbstractC102974rb;
import p000X.AbstractC44838L7w;
import p000X.AnonymousClass001;
import p000X.C111345Kb;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C48402N2u;
import p000X.C56252Rz4;
import p000X.MWH;

/* loaded from: classes9.dex */
public abstract class Worker extends AbstractC44838L7w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
    }

    public abstract MWH doWork();

    public C48402N2u getForegroundInfo() {
        throw AnonymousClass001.A0P("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }

    @Override // p000X.AbstractC44838L7w
    public ListenableFuture getForegroundInfoAsync() {
        Executor executor = this.mWorkerParams.A0A;
        C24750yX.A0C(executor);
        return AbstractC102974rb.A00(new C111345Kb(executor, new C56252Rz4(this, 28)));
    }

    @Override // p000X.AbstractC44838L7w
    public final ListenableFuture startWork() {
        Executor executor = this.mWorkerParams.A0A;
        C24750yX.A0C(executor);
        return AbstractC102974rb.A00(new C111345Kb(executor, new C56252Rz4(this, 29)));
    }
}
