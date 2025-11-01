package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.RVe */
/* loaded from: classes10.dex */
public final class RunnableC54972RVe implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logEndBuffering$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C51073Oja A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public RunnableC54972RVe(FbUserSession fbUserSession, C51073Oja c51073Oja, int i, long j, boolean z, boolean z2) {
        this.A03 = c51073Oja;
        this.A00 = i;
        this.A01 = j;
        this.A04 = z;
        this.A05 = z2;
        this.A02 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        int i;
        String str;
        C51073Oja c51073Oja = this.A03;
        long jNow = c51073Oja.A0W.now();
        String strA03 = C51073Oja.A03(c51073Oja);
        C24750yX.A0F(strA03);
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        String str2 = videoPlayerParams.A0u;
        if (str2 == null) {
            str2 = "";
        }
        C51073Oja.A07(c51073Oja, "STOP_BUFFERING: playerId %s for vid %s", strA03, str2);
        if (c51073Oja.A06 == -1) {
            c51073Oja.A06 = this.A00;
            c51073Oja.A07 = c51073Oja.A04;
            c51073Oja.A05 = jNow;
        }
        int i2 = this.A00;
        c51073Oja.A09 = i2;
        c51073Oja.A0A = c51073Oja.A04;
        c51073Oja.A08 = jNow;
        c51073Oja.A04 = -1L;
        C52R c52r = c51073Oja.A0a;
        String strA032 = C51073Oja.A03(c51073Oja);
        C24750yX.A0F(strA032);
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        C6I3 c6i3 = c51073Oja.A0D;
        Integer num = c51073Oja.A0p;
        boolean z = videoPlayerParams.A1i;
        C6PD c6pd = c51073Oja.A0I;
        if (c6pd != null) {
            i = c6pd.bitrate;
            str = c6pd.codecs;
        } else {
            i = c51073Oja.A03;
            str = null;
        }
        c52r.A0D(c6i3, playerOrigin, num, str2, strA032, str, AbstractC50863Ofy.A0r(c6pd), AbstractC50863Ofy.A0r(c51073Oja.A0H), c51073Oja.A0d.A0B(), C51073Oja.A00(c51073Oja), i2, i, 0L, -1L, z);
        C56332fO c56332fO = c51073Oja.A0B;
        if (c56332fO != null) {
            C7V7.A00(c56332fO, this.A01, this.A04, this.A05);
            c51073Oja.A0B = null;
        }
        C53896QiC c53896QiC = c51073Oja.A0G;
        if (c53896QiC != null) {
            C53896QiC.A01(this.A02, c51073Oja.A0D, c51073Oja.A0F, c53896QiC, "live_video_end_buffering", C53896QiC.A00(i2, 1, (int) this.A01), null);
        }
    }
}
