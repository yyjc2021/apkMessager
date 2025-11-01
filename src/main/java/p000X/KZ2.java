package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes8.dex */
public final class KZ2 implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayerPluginSelector$initNeededPluginsAfterDI$delayedRunnable$1";
    public final /* synthetic */ PlayerOrigin A00;
    public final /* synthetic */ AbstractC39108Igg A01;
    public final /* synthetic */ C6J9 A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public KZ2(PlayerOrigin playerOrigin, AbstractC39108Igg abstractC39108Igg, C6J9 c6j9, boolean z, boolean z2) {
        this.A01 = abstractC39108Igg;
        this.A00 = playerOrigin;
        this.A02 = c6j9;
        this.A04 = z;
        this.A03 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC39108Igg.A01(this.A00, this.A01, this.A02, this.A04, this.A03);
    }
}
