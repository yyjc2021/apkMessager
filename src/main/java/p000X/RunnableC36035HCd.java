package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.HCd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36035HCd implements Runnable {
    public static final String __redex_internal_original_name = "OmniPickerFragment$19";
    public final /* synthetic */ C30607EVz A00;
    public final /* synthetic */ ListenableFuture A01;

    public RunnableC36035HCd(C30607EVz c30607EVz, ListenableFuture listenableFuture) {
        this.A00 = c30607EVz;
        this.A01 = listenableFuture;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            final ThreadKey threadKey = (ThreadKey) this.A01.get();
            AnonymousClass001.A09().post(new Runnable() { // from class: X.HCc
                public static final String __redex_internal_original_name = "OmniPickerFragment$19$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C30607EVz.A08(threadKey, this.A00);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
