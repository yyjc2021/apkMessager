package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.messaging.cutover.plugins.secretconversations.e2eethreadviewbannerctahandler.PostCutoverThreadViewBannerCtaHandlerImplementation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OBS implements Runnable {
    public static final String __redex_internal_original_name = "PostCutoverThreadViewBannerCtaHandlerImplementation$fetchThreadSummary$1";
    public final /* synthetic */ PostCutoverThreadViewBannerCtaHandlerImplementation A00;
    public final /* synthetic */ Function1 A01;

    public OBS(PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation, Function1 function1) {
        this.A00 = postCutoverThreadViewBannerCtaHandlerImplementation;
        this.A01 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation = this.A00;
        LiveData liveDataAU8 = ((E9N) C273418w.A0D(postCutoverThreadViewBannerCtaHandlerImplementation.A02)).AU8(postCutoverThreadViewBannerCtaHandlerImplementation.A01, postCutoverThreadViewBannerCtaHandlerImplementation.A05);
        liveDataAU8.observeForever(new C34559GbW(liveDataAU8, this.A01, 3));
    }
}
