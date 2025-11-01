package p000X;

import com.facebook.messaging.threadview.initparams.metadataprovider.rtc.model.RtcMetadata;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ARo */
/* loaded from: classes5.dex */
public final class RunnableC21564ARo implements Runnable {
    public static final String __redex_internal_original_name = "RtcRedirectPluginSpec$handleThreadOpened$1";
    public final /* synthetic */ RtcMetadata A00;
    public final /* synthetic */ C137236bs A01;

    @NeverInline
    public RunnableC21564ARo(RtcMetadata rtcMetadata, C137236bs c137236bs) {
        this.A00 = rtcMetadata;
        this.A01 = c137236bs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.A00.A00;
        if (str != null) {
            C137236bs c137236bs = this.A01;
            C113905Vz c113905Vz = new C113905Vz();
            c113905Vz.A02 = str;
            AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A00), null));
        }
    }
}
