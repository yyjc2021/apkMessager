package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.subtitle.SubtitlePlugin;

/* renamed from: X.KaN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43179KaN implements Runnable {
    public static final String __redex_internal_original_name = "SubtitlePlugin$logCaptionChangedEvent$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C6I3 A01;
    public final /* synthetic */ EnumC138356du A02;
    public final /* synthetic */ PlayerOrigin A03;
    public final /* synthetic */ VideoPlayerParams A04;
    public final /* synthetic */ SubtitlePlugin A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public RunnableC43179KaN(FbUserSession fbUserSession, C6I3 c6i3, EnumC138356du enumC138356du, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, SubtitlePlugin subtitlePlugin, Integer num, String str, String str2, String str3, String str4) {
        this.A05 = subtitlePlugin;
        this.A00 = fbUserSession;
        this.A0A = str;
        this.A04 = videoPlayerParams;
        this.A03 = playerOrigin;
        this.A01 = c6i3;
        this.A06 = num;
        this.A02 = enumC138356du;
        this.A07 = str2;
        this.A08 = str3;
        this.A09 = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb A[PHI: r2
      0x00bb: PHI (r2v7 java.lang.String) = (r2v6 java.lang.String), (r2v8 java.lang.String) binds: [B:34:0x00b1, B:36:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws NumberFormatException {
        boolean z;
        boolean z2;
        C167327sI c167327sIA06;
        SubtitlePlugin subtitlePlugin = this.A05;
        C115545c3 c115545c3 = (C115545c3) C273418w.A0D(subtitlePlugin.A0K);
        FbUserSession fbUserSession = this.A00;
        String str = this.A0A;
        VideoPlayerParams videoPlayerParams = this.A04;
        C77173i9 c77173i9 = videoPlayerParams != null ? videoPlayerParams.A0d : null;
        if (videoPlayerParams != null) {
            z = videoPlayerParams.A1i;
        }
        PlayerOrigin playerOrigin = this.A03;
        C6I3 c6i3 = this.A01;
        Integer num = this.A06;
        int iIntValue = num != null ? num.intValue() : -1;
        EnumC138356du enumC138356du = this.A02;
        if (videoPlayerParams != null) {
            z2 = videoPlayerParams.A1a;
        }
        String str2 = this.A07;
        String str3 = this.A08;
        String str4 = this.A09;
        C18O.A1P(c6i3, 5, enumC138356du);
        C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0W);
        c2r7A00.A0B("video_time_position", iIntValue / 1000.0f);
        c2r7A00.A0E("caption_state", enumC138356du.value);
        c2r7A00.A0G(AbstractC93724aA.A00(1485), z2);
        if (enumC138356du == EnumC138356du.A03) {
            if (str3 != null) {
                c2r7A00.A0E("playback_caption_format", str3);
            }
            if (str2 != null) {
                c2r7A00.A0E("playback_caption_locale", str2);
            }
        }
        if (str4 != null) {
            c2r7A00.A0E(AbstractC93724aA.A00(489), str4);
        }
        if (z2 && str != null) {
            c115545c3.A08.A05(str, enumC138356du);
        }
        C115545c3.A09(c2r7A00, fbUserSession, c6i3, playerOrigin, c115545c3, c77173i9, str, null, z, false);
        if (playerOrigin == null || (c167327sIA06 = ((C131276Fw) C273418w.A0D(subtitlePlugin.A0L)).A06(playerOrigin, str)) == null) {
            return;
        }
        C88n c88n = c167327sIA06.A1I;
        String str5 = enumC138356du.value;
        C24750yX.A0G(str5, 0);
        C6Jh c6Jh = new C6Jh();
        String str6 = "on";
        if (!str5.equals("on")) {
            str6 = "off";
            if (str5.equals("off")) {
                c6Jh.A07("caption_state", str6);
            }
        }
        if (str2 != null) {
            c6Jh.A07("caption_locale", str2);
        }
        if (str3 != null) {
            c6Jh.A07("caption_format", str3);
        }
        c88n.A01(c6Jh);
    }
}
