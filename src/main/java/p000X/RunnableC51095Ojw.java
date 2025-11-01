package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.HashMap;

/* renamed from: X.Ojw */
/* loaded from: classes10.dex */
public final class RunnableC51095Ojw implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logRequestedPlaying$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C51073Oja A01;

    public RunnableC51095Ojw(C51073Oja c51073Oja, int i) {
        this.A01 = c51073Oja;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0084  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws NumberFormatException {
        boolean z;
        String str;
        C51073Oja c51073Oja = this.A01;
        c51073Oja.A0Q = false;
        C50966Ohm c50966Ohm = c51073Oja.A0Y;
        c50966Ohm.A03();
        if (c51073Oja.A0X.A0V) {
            c50966Ohm.A04(this.A00);
        } else {
            c50966Ohm.A02();
        }
        String strA03 = C51073Oja.A03(c51073Oja);
        if (strA03 != null) {
            String str2 = c51073Oja.A0b.A0u;
            if (str2 == null) {
                str2 = "";
            }
            C51073Oja.A07(c51073Oja, "REQUESTED_PLAYING: playerId %s may start stall for vid %s", strA03, str2);
        }
        if (c51073Oja.A0p == C0RG.A00) {
            C51073Oja.A05(c51073Oja);
        }
        int i = this.A00;
        c51073Oja.A0m = i;
        C115545c3 c115545c3 = c51073Oja.A0c;
        c51073Oja.A0P = c115545c3.A0k.compareAndSet(false, true);
        FbUserSession fbUserSession = c51073Oja.A0V;
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = c51073Oja.A0D;
        String str3 = c51073Oja.A0o.value;
        String str4 = C4DM.A05.value;
        String strA01 = AbstractC132046Ji.A01(c51073Oja.A0p);
        String str5 = videoPlayerParams.A0u;
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        String str6 = c51073Oja.A0E.value;
        C6I4 c6i4 = c51073Oja.A0C;
        String str7 = videoPlayerParams.A0t;
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        if (videoDataSource == null || (str = videoDataSource.A0B) == null) {
            z = true;
        } else {
            int length = str.length();
            z = false;
            if (length == 0) {
            }
        }
        boolean z2 = !z;
        int i2 = videoPlayerParams.A0O;
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        C53896QiC c53896QiC = c51073Oja.A0G;
        c115545c3.A0X(fbUserSession, c6i4, c6i3, playerOrigin, c53896QiC != null ? c53896QiC.A01 : null, videoPlayerParams, c77173i9, null, str3, str4, strA01, str5, str6, "heroplayer2", str7, null, null, C51073Oja.A02(c51073Oja), c51063OjQ.A0B(), null, null, null, AbstractC165627oS.A16(c51063OjQ), "", null, null, null, null, 0.0d, c51063OjQ.A0A(), i, i2, c51063OjQ.BG5(), z2, false, c51073Oja.A0P, c51063OjQ.AuT());
        C52R c52r = c51073Oja.A0a;
        String strA032 = C51073Oja.A03(c51073Oja);
        if (strA032 == null) {
            strA032 = "";
        }
        c52r.A0A(c51073Oja.A0D, c51073Oja.A0E, c51073Oja.A0o, c51073Oja.A0F, videoPlayerParams, c51073Oja.A0p, str5, strA032, "heroplayer2", null, null, c51063OjQ.A0B(), i, 0L, -1L, videoPlayerParams.A1U, videoPlayerParams.A1i);
        if (c53896QiC != null) {
            PlayerOrigin playerOrigin2 = c51073Oja.A0F;
            C6I3 c6i32 = c51073Oja.A0D;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, i);
            C53896QiC.A01(fbUserSession, c6i32, playerOrigin2, c53896QiC, "live_video_requested_playing", mapA0w, null);
        }
    }
}
