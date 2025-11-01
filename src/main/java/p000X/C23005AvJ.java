package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;

/* renamed from: X.AvJ */
/* loaded from: classes6.dex */
public final class C23005AvJ implements InterfaceC90424Jx {
    public final ThreadSummary A00;
    public final LC1 A01;
    public final /* synthetic */ ProactiveWarningThreadViewBanner A02;

    public C23005AvJ(ThreadSummary threadSummary, LC1 lc1, ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner) {
        this.A02 = proactiveWarningThreadViewBanner;
        this.A00 = threadSummary;
        this.A01 = lc1;
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(39);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() == 39) {
            DIC dic = (DIC) c4gi;
            C24750yX.A0G(dic, 0);
            ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = this.A02;
            proactiveWarningThreadViewBanner.A0H.execute(new RunnableC28826DhP(dic, this, proactiveWarningThreadViewBanner));
        }
    }
}
