package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.OlH */
/* loaded from: classes10.dex */
public final class RunnableC51165OlH implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logCancelledEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C51073Oja A03;
    public final /* synthetic */ C6JQ A04;
    public final /* synthetic */ C6JP A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public RunnableC51165OlH(FbUserSession fbUserSession, C51073Oja c51073Oja, C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, int i, long j) {
        this.A03 = c51073Oja;
        this.A02 = fbUserSession;
        this.A05 = c6jp;
        this.A09 = str;
        this.A00 = i;
        this.A07 = str2;
        this.A08 = str3;
        this.A06 = str4;
        this.A04 = c6jq;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        C51073Oja c51073Oja = this.A03;
        c51073Oja.A0Q = false;
        C50966Ohm c50966Ohm = c51073Oja.A0Y;
        C50966Ohm.A00(c50966Ohm);
        String strA03 = C51073Oja.A03(c51073Oja);
        if (strA03 == null) {
            strA03 = "";
        }
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        String str = videoPlayerParams.A0u;
        if (str == null) {
            str = "";
        }
        C51073Oja.A07(c51073Oja, "CANCELLED: playerId %s may end stall for vid %s , current %.2fs stall time, total %d stalls", strA03, str, Float.valueOf(c50966Ohm.A01().A02), Integer.valueOf(c50966Ohm.A01().A04));
        C115545c3 c115545c3 = c51073Oja.A0c;
        FbUserSession fbUserSession = this.A02;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = c51073Oja.A0D;
        String strA01 = AbstractC132046Ji.A01(c51073Oja.A0p);
        String str2 = c51073Oja.A0o.value;
        C6JP c6jp = this.A05;
        int iA00 = (int) c6jp.A00();
        String str3 = C4DM.A05.value;
        String str4 = this.A09;
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        String str5 = c51073Oja.A0E.value;
        C51101Ok7 c51101Ok7A01 = c50966Ohm.A01();
        int i = this.A00;
        String strA04 = C51073Oja.A04(c51073Oja);
        int i2 = videoPlayerParams.A0O;
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        C53896QiC c53896QiC = c51073Oja.A0G;
        C6JJ c6jj = c53896QiC != null ? c53896QiC.A01 : null;
        String str6 = this.A07;
        String str7 = this.A08;
        C6JJ c6jj2 = c6jj;
        c115545c3.A0a(fbUserSession, c51101Ok7A01, c6i3, playerOrigin, c6jj2, videoPlayerParams, c77173i9, strA01, str2, str3, str, str4, str5, "heroplayer2", strA04, str6, str7, this.A06, C51073Oja.A02(c51073Oja), c51073Oja.A0M, AbstractC165627oS.A16(c51063OjQ), null, null, iA00, i, i2, c51063OjQ.BG5(), 0L, -1L, false, c51073Oja.A0P, false, false);
        C52R c52r = c51073Oja.A0a;
        String strA032 = C51073Oja.A03(c51073Oja);
        if (strA032 == null) {
            strA032 = "";
        }
        c52r.A09(c50966Ohm, c51073Oja.A0D, c51073Oja.A0o, c51073Oja.A0F, c51073Oja.A0p, str, strA032, str6, str7, str4, 0L, -1L, videoPlayerParams.A1i);
        c51073Oja.A09(c50966Ohm, this.A04, c6jp, null, this.A01, true);
        if (c53896QiC != null) {
            int iA002 = (int) c6jp.A00();
            PlayerOrigin playerOrigin2 = c51073Oja.A0F;
            C6I3 c6i32 = c51073Oja.A0D;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, iA002);
            C53896QiC.A01(fbUserSession, c6i32, playerOrigin2, c53896QiC, "live_video_cancelled", mapA0w, null);
        }
        c50966Ohm.A03();
    }
}
