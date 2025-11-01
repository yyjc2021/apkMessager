package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DgC */
/* loaded from: classes6.dex */
public final class RunnableC28751DgC implements Runnable {
    public static final String __redex_internal_original_name = "PinnedMessagesViewData$getPinnedMessagesLiveData$1$onChanged$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ DGK A01;

    public RunnableC28751DgC(ThreadKey threadKey, DGK dgk) {
        this.A01 = dgk;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DGK.A01(this.A00, this.A01);
    }
}
