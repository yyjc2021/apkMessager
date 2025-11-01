package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class RW1 implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logStartBuffering$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C51073Oja A02;
    public final /* synthetic */ C6JQ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public RW1(C51073Oja c51073Oja, C6JQ c6jq, C6JP c6jp, String str, int i, long j, boolean z, boolean z2) {
        this.A02 = c51073Oja;
        this.A00 = i;
        this.A06 = z;
        this.A03 = c6jq;
        this.A04 = c6jp;
        this.A07 = z2;
        this.A01 = j;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        int i;
        String str;
        C51073Oja c51073Oja = this.A02;
        c51073Oja.A04 = c51073Oja.A0W.now();
        String strA03 = C51073Oja.A03(c51073Oja);
        C24750yX.A0F(strA03);
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        String str2 = videoPlayerParams.A0u;
        if (str2 == null) {
            str2 = "";
        }
        C51073Oja.A07(c51073Oja, "START_BUFFERING: playerId %s for vid %s", strA03, str2);
        C52R c52r = c51073Oja.A0a;
        FbUserSession fbUserSession = c51073Oja.A0V;
        String strA032 = C51073Oja.A03(c51073Oja);
        C24750yX.A0F(strA032);
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        C6I3 c6i3 = c51073Oja.A0D;
        Integer num = c51073Oja.A0p;
        int i2 = this.A00;
        boolean z = videoPlayerParams.A1i;
        C6PD c6pd = c51073Oja.A0I;
        if (c6pd != null) {
            i = c6pd.bitrate;
            str = c6pd.codecs;
        } else {
            i = c51073Oja.A03;
            str = null;
        }
        String strA0r = AbstractC50863Ofy.A0r(c6pd);
        String strA0r2 = AbstractC50863Ofy.A0r(c51073Oja.A0H);
        float fA00 = C51073Oja.A00(c51073Oja);
        boolean z2 = this.A06;
        EnumC105054wK enumC105054wK = z2 ? EnumC105054wK.A2L : EnumC105054wK.A2f;
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        String strA0B = c51063OjQ.A0B();
        C6JQ c6jq = this.A03;
        int i3 = c6jq.A00;
        c52r.A0B(c6i3, enumC105054wK, playerOrigin, num, str2, strA032, str, strA0r, strA0r2, strA0B, fA00, i2, i, i3, 0L, -1L, z);
        if (C18N.A1X(C103434sb.A01(c51073Oja.A0X), 36323938583860135L)) {
            C115545c3 c115545c3 = c51073Oja.A0c;
            C6I3 c6i32 = c51073Oja.A0D;
            String strA01 = AbstractC132046Ji.A01(c51073Oja.A0p);
            C6PD c6pd2 = c51073Oja.A0I;
            C6PD c6pd3 = c51073Oja.A0H;
            int i4 = c51073Oja.A02;
            C6JP c6jp = this.A04;
            long j = c6jp.A0B;
            int i5 = c51073Oja.A0m;
            PlayerOrigin playerOrigin2 = c51073Oja.A0F;
            String str3 = c51073Oja.A0E.value;
            String str4 = C4DM.A05.value;
            String strA04 = C51073Oja.A04(c51073Oja);
            boolean z3 = c51073Oja.A0R;
            boolean z4 = c51073Oja.A0O;
            long j2 = c6jq.A02;
            long j3 = c6jq.A06;
            long j4 = i3;
            long j5 = c6jq.A01;
            boolean z5 = this.A07;
            long j6 = c6jp.A0R;
            long j7 = c6jp.A0D;
            float fA002 = C51073Oja.A00(c51073Oja);
            String str5 = c51073Oja.A0K;
            c51073Oja.A0B = c115545c3.A0V(c6i32, playerOrigin2, videoPlayerParams, c6pd2, c6pd3, strA01, str2, str3, str4, strA04, str5, z2 ? EnumC105054wK.A2L.value : "", this.A05, c51063OjQ.A0B(), fA002, i4, i5, j, j2, j3, j4, j5, j6, j7, -1L, this.A01, z3, z4, z5, false, true, c51073Oja.A0P);
        }
        C53896QiC c53896QiC = c51073Oja.A0G;
        if (c53896QiC != null) {
            PlayerOrigin playerOrigin3 = c51073Oja.A0F;
            C6I3 c6i33 = c51073Oja.A0D;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, i2);
            C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_start_buffering", mapA0w, null);
        }
    }
}
