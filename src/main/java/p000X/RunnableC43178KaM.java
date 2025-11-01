package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Set;

/* renamed from: X.KaM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43178KaM implements Runnable {
    public static final String __redex_internal_original_name = "VideoLoggingUtils$logVideoUnmutedEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6I3 A02;
    public final /* synthetic */ PlayerOrigin A03;
    public final /* synthetic */ VideoPlayerParams A04;
    public final /* synthetic */ C115545c3 A05;
    public final /* synthetic */ AbstractC38141kx A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public RunnableC43178KaM(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C115545c3 c115545c3, AbstractC38141kx abstractC38141kx, String str, String str2, String str3, String str4, int i) {
        this.A05 = c115545c3;
        this.A06 = abstractC38141kx;
        this.A02 = c6i3;
        this.A08 = str;
        this.A00 = i;
        this.A09 = str2;
        this.A03 = playerOrigin;
        this.A04 = videoPlayerParams;
        this.A0A = str3;
        this.A07 = str4;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        EnumC138356du enumC138356du;
        C115545c3 c115545c3 = this.A05;
        AbstractC38141kx abstractC38141kx = this.A06;
        C6I3 c6i3 = this.A02;
        String str = this.A08;
        int i = this.A00;
        String str2 = this.A09;
        PlayerOrigin playerOrigin = this.A03;
        VideoPlayerParams videoPlayerParams = this.A04;
        String str3 = this.A0A;
        String str4 = this.A07;
        FbUserSession fbUserSession = this.A01;
        Set set = C115545c3.A1B;
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A02);
        c2r7A00.A0E("debug_reason", str);
        c2r7A00.A0B("video_time_position", i / 1000.0f);
        c2r7A00.A0C(AbstractC93724aA.A00(328), C115545c3.A00(c115545c3));
        if (str2 != null && (enumC138356du = (EnumC138356du) c115545c3.A08.A03(str2)) != null) {
            c2r7A00.A0E("caption_state", enumC138356du.value);
        }
        if (str3 != null) {
            c2r7A00.A0E("representation_id", str3);
        }
        if (str4 != null) {
            c2r7A00.A0E(AbstractC93724aA.A00(301), str4);
        }
        AbstractC50963Ohj.A02(c2r7A00, videoPlayerParams, str2);
        C115545c3.A09(c2r7A00, fbUserSession, c6i3, playerOrigin, c115545c3, abstractC38141kx, str2, null, AnonymousClass001.A1P(videoPlayerParams.A1i ? 1 : 0, 1), false);
    }
}
