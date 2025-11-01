package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.KaF */
/* loaded from: classes8.dex */
public final class RunnableC43171KaF implements Runnable {
    public static final String __redex_internal_original_name = "SeekBarBasePlugin$SeekBarListener$onStopTrackingTouch$logSeekRunanble$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C6I3 A01;
    public final /* synthetic */ PlayerOrigin A02;
    public final /* synthetic */ VideoPlayerParams A03;
    public final /* synthetic */ C42271K1c A04;
    public final /* synthetic */ AbstractC39178Ihz A05;
    public final /* synthetic */ C77173i9 A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public RunnableC43171KaF(C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C42271K1c c42271K1c, AbstractC39178Ihz abstractC39178Ihz, C77173i9 c77173i9, String str, int i, boolean z) {
        this.A05 = abstractC39178Ihz;
        this.A04 = c42271K1c;
        this.A03 = videoPlayerParams;
        this.A06 = c77173i9;
        this.A01 = c6i3;
        this.A00 = i;
        this.A07 = str;
        this.A02 = playerOrigin;
        this.A08 = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        C115545c3 c115545c3 = this.A05.A0L;
        C42271K1c c42271K1c = this.A04;
        VideoPlayerParams videoPlayerParams = this.A03;
        C77173i9 c77173i9 = this.A06;
        C6I3 c6i3 = this.A01;
        String str = EnumC105054wK.A2g.value;
        int i = c42271K1c.A00;
        int i2 = this.A00;
        c115545c3.A0m(c6i3, this.A02, videoPlayerParams, c77173i9, str, this.A07, i, i2, videoPlayerParams.A1i, videoPlayerParams.A1a, this.A08);
    }
}
