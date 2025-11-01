package p000X;

import java.util.Locale;

/* loaded from: classes5.dex */
public final class ATI implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceMessagingLogger$logQuickReplyCTAImpression$1";
    public final /* synthetic */ Long A00;
    public final /* synthetic */ String A01;

    public ATI(Long l, String str) {
        this.A00 = l;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC210459zw.A00(AbstractC165637oT.A0g(), "messenger_thread_view", AbstractC93754aD.A0u(Locale.ROOT, this.A01), AbstractC93754aD.A0A(this.A00));
    }
}
