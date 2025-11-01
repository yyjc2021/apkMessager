package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KVK implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayer$onPressVolumeRocker$processVolumeRocker$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ RichVideoPlayer A01;

    public KVK(RichVideoPlayer richVideoPlayer, int i) {
        this.A01 = richVideoPlayer;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        RichVideoPlayer richVideoPlayer = this.A01;
        int iA0E = richVideoPlayer.A0E();
        Boolean bool = richVideoPlayer.A0m;
        Boolean boolA0K = AnonymousClass001.A0K();
        if (bool == null) {
            C6G1.A00().A02(new C09D(C09D.A01("RichVideoPlayer", "isMinStreamVolume is null")), richVideoPlayer.BNI());
            bool = boolA0K;
        }
        int i = this.A00;
        if (i == 24) {
            C6IC c6ic = richVideoPlayer.A0B;
            if (c6ic != null) {
                C39127Igz c39127Igz = new C39127Igz();
                c39127Igz.A00 = iA0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic.A0A(c39127Igz);
            }
            if (iA0E <= 0 || !bool.booleanValue()) {
                return;
            }
            richVideoPlayer.A0m = C18N.A0g();
            C6J9 c6j9 = richVideoPlayer.A08;
            if (c6j9 != null && c6j9.A03 != null) {
                C115545c3 c115545c3 = (C115545c3) C273418w.A0D(richVideoPlayer.A0d);
                FbUserSession fbUserSession = c6j9.A01;
                C24750yX.A0B(fbUserSession);
                VideoPlayerParams videoPlayerParams = c6j9.A03;
                C77173i9 c77173i9 = videoPlayerParams.A0d;
                C6I3 c6i3 = richVideoPlayer.A03;
                String str = EnumC105054wK.A2g.value;
                int iAhp = richVideoPlayer.Ahp();
                c115545c3.A0f(fbUserSession, c6i3, richVideoPlayer.A0l, videoPlayerParams, c77173i9, str, videoPlayerParams.A0u, iAhp, iA0E);
                return;
            }
        } else {
            if (i != 25 && i != 164) {
                return;
            }
            C6IC c6ic2 = richVideoPlayer.A0B;
            if (c6ic2 != null) {
                C39127Igz c39127Igz2 = new C39127Igz();
                c39127Igz2.A00 = iA0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic2.A0A(c39127Igz2);
            }
            if (iA0E != 0 || bool.booleanValue()) {
                return;
            }
            richVideoPlayer.A0m = boolA0K;
            C6J9 c6j92 = richVideoPlayer.A08;
            if (c6j92 != null && c6j92.A03 != null) {
                C115545c3 c115545c32 = (C115545c3) C273418w.A0D(richVideoPlayer.A0d);
                FbUserSession fbUserSession2 = c6j92.A01;
                C24750yX.A0B(fbUserSession2);
                VideoPlayerParams videoPlayerParams2 = c6j92.A03;
                C77173i9 c77173i92 = videoPlayerParams2.A0d;
                C6I3 c6i32 = richVideoPlayer.A03;
                String str2 = EnumC105054wK.A2g.value;
                int iAhp2 = richVideoPlayer.Ahp();
                c115545c32.A0e(fbUserSession2, c6i32, richVideoPlayer.A0l, videoPlayerParams2, c77173i92, str2, videoPlayerParams2.A0u, iAhp2, 0);
                return;
            }
        }
        C6G1.A00().A02(new C09D(C09D.A01("RichVideoPlayer", "videoPlayerParams is null")), richVideoPlayer.BNI());
    }
}
