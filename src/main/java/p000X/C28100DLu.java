package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation;

/* renamed from: X.DLu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28100DLu implements U9V {
    public final /* synthetic */ ProactiveWarningOpenThreadBannerCtaHandlerImplementation A00;

    public C28100DLu(ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation) {
        this.A00 = proactiveWarningOpenThreadBannerCtaHandlerImplementation;
    }

    @Override // p000X.U9V
    public void C4z() {
    }

    @Override // p000X.U9V
    public void CXr(ThreadSummary threadSummary) {
        ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation = this.A00;
        C82h c82hA05 = ((C82g) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A05)).A05(threadSummary);
        if (c82hA05 != null) {
            ED7 ed7 = new ED7(44, threadSummary, proactiveWarningOpenThreadBannerCtaHandlerImplementation);
            C190288xi c190288xi = (C190288xi) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A03);
            c190288xi.A00 = ed7;
            ((C476427v) C273418w.A0D(c190288xi.A01)).A01(c190288xi);
            C82g.A03((C82g) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A05), c82hA05, true);
        }
    }
}
