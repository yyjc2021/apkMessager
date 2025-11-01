package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class HCK implements Runnable {
    public static final String __redex_internal_original_name = "MontageListFragment$e2eeAwareThreadOpener$1$onSuccess$1$onSuccess$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ EWJ A01;

    @NeverInline
    public HCK(ThreadKey threadKey, EWJ ewj) {
        this.A01 = ewj;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EWJ ewj = this.A01;
        ThreadKey threadKey = this.A00;
        HPC hpc = ewj.A04;
        if (hpc != null) {
            hpc.CIT(threadKey);
        }
    }
}
