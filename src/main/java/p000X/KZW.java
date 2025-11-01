package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.SoundTogglePlugin;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KZW implements Runnable {
    public static final String __redex_internal_original_name = "SoundTogglePlugin$logVideoMuteUnmuteEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6I3 A02;
    public final /* synthetic */ PlayerOrigin A03;
    public final /* synthetic */ VideoPlayerParams A04;
    public final /* synthetic */ SoundTogglePlugin A05;

    public KZW(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, SoundTogglePlugin soundTogglePlugin, int i) {
        this.A05 = soundTogglePlugin;
        this.A01 = fbUserSession;
        this.A04 = videoPlayerParams;
        this.A02 = c6i3;
        this.A00 = i;
        this.A03 = playerOrigin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SoundTogglePlugin soundTogglePlugin = this.A05;
        EnumC105054wK enumC105054wK = SoundTogglePlugin.A08;
        C115545c3 c115545c3 = (C115545c3) C273418w.A0D(soundTogglePlugin.A05);
        FbUserSession fbUserSession = this.A01;
        VideoPlayerParams videoPlayerParams = this.A04;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = this.A02;
        String str = EnumC105054wK.A2g.value;
        int i = this.A00;
        String str2 = videoPlayerParams.A0u;
        PlayerOrigin playerOrigin = this.A03;
        Set set = C115545c3.A1B;
        c115545c3.A0g(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c77173i9, str, str2, null, null, i);
    }
}
