package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Fef */
/* loaded from: classes7.dex */
public final class C32912Fef {
    public C0M4 A00;
    public C0M4 A01;
    public FetchThreadListParams A02;
    public ListenableFuture A03;

    /* JADX WARN: Removed duplicated region for block: B:60:0x004b A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x0018, B:49:0x001c, B:51:0x0029, B:53:0x002f, B:55:0x003e, B:57:0x0044, B:59:0x0048, B:60:0x004b), top: B:69:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FetchThreadListResult A00(CallerContext callerContext, FetchThreadListParams fetchThreadListParams) {
        EnumC28011By enumC28011By;
        Integer num;
        ListenableFuture listenableFutureSubmit;
        if (fetchThreadListParams.A07 == EnumC57382hd.A0G || (enumC28011By = fetchThreadListParams.A04) != EnumC28011By.A0M || fetchThreadListParams.A06 != null || (num = fetchThreadListParams.A08) == C0RG.A01) {
            return ((C34443GSd) this.A01.get()).A08(callerContext, fetchThreadListParams);
        }
        synchronized (this) {
            if (this.A03 != null) {
                Preconditions.checkNotNull(this.A02, "mCurrentFetchThreadListParams is null");
                FetchThreadListParams fetchThreadListParams2 = this.A02;
                if (enumC28011By == fetchThreadListParams2.A04 && fetchThreadListParams.A05 == fetchThreadListParams2.A05 && Math.max(1, fetchThreadListParams.A00) == Math.max(1, fetchThreadListParams2.A00) && fetchThreadListParams.A01 == fetchThreadListParams2.A01 && num == fetchThreadListParams2.A08) {
                    listenableFutureSubmit = this.A03;
                } else {
                    this.A02 = fetchThreadListParams;
                    listenableFutureSubmit = ((AnonymousClass469) this.A00.get()).submit(new HGI(15, this, callerContext, fetchThreadListParams));
                    this.A03 = listenableFutureSubmit;
                    listenableFutureSubmit.addListener(new HBF(this), C1E5.A01);
                }
            }
        }
        return (FetchThreadListResult) listenableFutureSubmit.get();
    }
}
