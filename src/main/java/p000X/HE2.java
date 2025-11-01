package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HE2 implements Runnable {
    public static final String __redex_internal_original_name = "OptimisticSyncMonitor$mailboxObserver$1$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ HNH A02;

    public HE2(ThreadKey threadKey, ThreadKey threadKey2, HNH hnh) {
        this.A02 = hnh;
        this.A00 = threadKey;
        this.A01 = threadKey2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HNH hnh = this.A02;
        if (hnh != null) {
            hnh.BQu(this.A00, this.A01);
        }
    }
}
