package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.HCo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36046HCo implements Runnable {
    public static final String __redex_internal_original_name = "MessagingTabbedSearchFragment$listenToThreadKeyFuture$1$1";
    public final /* synthetic */ InterfaceC36295HMw A00;
    public final /* synthetic */ ListenableFuture A01;

    public RunnableC36046HCo(InterfaceC36295HMw interfaceC36295HMw, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = interfaceC36295HMw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A00.CZh((ThreadKey) this.A01.get());
        } catch (InterruptedException unused) {
            throw AnonymousClass001.A0T("Resolve thread key failed");
        } catch (ExecutionException unused2) {
            throw AnonymousClass001.A0T("Resolve thread key failed");
        }
    }
}
