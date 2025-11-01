package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DgN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28762DgN implements Runnable {
    public static final String __redex_internal_original_name = "ProactiveWarningThreadViewBanner$getDismissCallback$1$1";
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A01;

    @NeverInline
    public RunnableC28762DgN(ThreadSummary threadSummary, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner) {
        this.A01 = proactiveWarningThreadViewBanner;
        this.A00 = threadSummary;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A01;
        ((C201199ge) C273418w.A0D(proactiveWarningThreadViewBanner.A0C)).A00(proactiveWarningThreadViewBanner.A06, this.A00);
    }
}
