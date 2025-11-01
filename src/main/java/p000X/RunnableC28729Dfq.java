package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dfq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28729Dfq implements Runnable {
    public static final String __redex_internal_original_name = "ActiveNowFragment$maybeOpenThread$1$onSuccess$1";
    public final /* synthetic */ EVe A00;
    public final /* synthetic */ ThreadKey A01;

    public RunnableC28729Dfq(EVe eVe, ThreadKey threadKey) {
        this.A00 = eVe;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EVe.A01(this.A00, this.A01);
    }
}
