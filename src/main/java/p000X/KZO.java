package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes8.dex */
public final class KZO implements Runnable {
    public static final String __redex_internal_original_name = "InboxAdsPostClickVideoSoundTogglePlugin$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C39155IhW A02;
    public final /* synthetic */ C6I3 A03;
    public final /* synthetic */ PlayerOrigin A04;
    public final /* synthetic */ VideoPlayerParams A05;

    public KZO(FbUserSession fbUserSession, C39155IhW c39155IhW, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, int i) {
        this.A02 = c39155IhW;
        this.A01 = fbUserSession;
        this.A05 = videoPlayerParams;
        this.A03 = c6i3;
        this.A00 = i;
        this.A04 = playerOrigin;
    }

    @Override // java.lang.Runnable
    public void run() {
        C115545c3 c115545c3 = this.A02.A03;
        FbUserSession fbUserSession = this.A01;
        VideoPlayerParams videoPlayerParams = this.A05;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = this.A03;
        String str = EnumC105054wK.A2g.value;
        int i = this.A00;
        c115545c3.A0g(fbUserSession, c6i3, this.A04, videoPlayerParams, c77173i9, str, videoPlayerParams.A0u, null, null, i);
    }
}
