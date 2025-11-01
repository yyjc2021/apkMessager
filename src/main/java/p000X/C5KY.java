package p000X;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* renamed from: X.5KY */
/* loaded from: classes4.dex */
public final class C5KY implements InterfaceC50426OSe {
    public final InterfaceC161327gw A00;
    public final InterfaceC102504qV A01;
    public final InterfaceC161337gx A02;

    static {
        C101804pE.A00("WMFgUpdater");
    }

    public C5KY(WorkDatabase workDatabase, InterfaceC161327gw foregroundProcessor, InterfaceC161337gx taskExecutor) {
        this.A00 = foregroundProcessor;
        this.A02 = taskExecutor;
        this.A01 = workDatabase.A0M();
    }

    @Override // p000X.InterfaceC50426OSe
    public ListenableFuture CzG(final Context context, final C48402N2u id, final UUID foregroundInfo) {
        ExecutorC102054pd executorC102054pd = ((C102044pc) this.A02).A01;
        C50235OHv c50235OHv = new C50235OHv(0, context, id, this, foregroundInfo);
        C24750yX.A0G(executorC102054pd, 0);
        return AbstractC102974rb.A00(new C123865sL("setForegroundAsync", executorC102054pd, c50235OHv));
    }
}
