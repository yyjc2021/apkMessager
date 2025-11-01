package p000X;

import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DR6 implements E8G {
    public final /* synthetic */ ProactiveWarningInfo A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A02;
    public final /* synthetic */ Function0 A03;

    public DR6(ProactiveWarningInfo proactiveWarningInfo, ThreadSummary threadSummary, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner, Function0 function0) {
        this.A02 = proactiveWarningThreadViewBanner;
        this.A01 = threadSummary;
        this.A00 = proactiveWarningInfo;
        this.A03 = function0;
    }

    @Override // p000X.E8G
    public final void onDismiss() {
        ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A02;
        ((CZC) C273418w.A0D(proactiveWarningThreadViewBanner.A0B)).A01(proactiveWarningThreadViewBanner.A06, this.A00, this.A01, proactiveWarningThreadViewBanner.A03, this.A03);
    }
}
