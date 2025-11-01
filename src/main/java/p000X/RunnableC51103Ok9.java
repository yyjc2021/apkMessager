package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.Ok9 */
/* loaded from: classes10.dex */
public final class RunnableC51103Ok9 implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logStartedOrUnpausedPlaying$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C51073Oja A03;
    public final /* synthetic */ C6JQ A04;
    public final /* synthetic */ C6JP A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;

    public RunnableC51103Ok9(C51073Oja c51073Oja, C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, int i, long j, long j2, boolean z, boolean z2) {
        this.A03 = c51073Oja;
        this.A05 = c6jp;
        this.A0C = z;
        this.A0B = z2;
        this.A09 = str;
        this.A00 = i;
        this.A06 = str2;
        this.A04 = c6jq;
        this.A07 = str3;
        this.A08 = str4;
        this.A0A = str5;
        this.A01 = j;
        this.A02 = j2;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        String str;
        C6JP c6jp;
        int i;
        String str2;
        C51073Oja c51073Oja = this.A03;
        c51073Oja.A0Q = true;
        C50966Ohm c50966Ohm = c51073Oja.A0Y;
        C50966Ohm.A00(c50966Ohm);
        String strA03 = C51073Oja.A03(c51073Oja);
        if (strA03 == null) {
            strA03 = "";
        }
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        String str3 = videoPlayerParams.A0u;
        if (str3 == null) {
            str3 = "";
        }
        Float fValueOf = Float.valueOf(c50966Ohm.A01().A02);
        Integer numValueOf = Integer.valueOf(c50966Ohm.A01().A04);
        C6PD c6pd = c51073Oja.A0I;
        if (c6pd == null || (str = c6pd.fbQualityLabel) == null) {
            str = "";
        }
        C51073Oja.A07(c51073Oja, "STARTED_OR_UNPAUSED_PLAYING: playerId %s may end stall for vid %s , current %.2fs stall time, total %d stalls with quality: %s, bitrate: %d", strA03, str3, fValueOf, numValueOf, str, Integer.valueOf(c6pd != null ? c6pd.bitrate : c51073Oja.A03));
        try {
            c6jp = this.A05;
            c51073Oja.A0p = AbstractC132046Ji.A00(c6jp.A0e);
        } catch (IllegalArgumentException unused) {
            c6jp = this.A05;
            String strA0Z = AbstractC10760Rg.A0Z("Invalid Streaming Format in STARTED_OR_UNPAUSED_PLAYING of ", c6jp.A0e);
            C51073Oja.A07(c51073Oja, strA0Z, new Object[0]);
            c51073Oja.A0e.A05("InvalidStreamingFormatOnLogPlay", strA0Z, str3);
        }
        boolean z = this.A0C;
        c51073Oja.A0R = z;
        boolean z2 = this.A0B;
        c51073Oja.A0O = z2;
        c51073Oja.A0m = (int) c6jp.A00();
        C115545c3 c115545c3 = c51073Oja.A0c;
        FbUserSession fbUserSession = c51073Oja.A0V;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = c51073Oja.A0D;
        String strA01 = AbstractC132046Ji.A01(c51073Oja.A0p);
        int i2 = c6jp.A07;
        int i3 = c6jp.A06;
        C6PD c6pd2 = c51073Oja.A0I;
        C6PD c6pd3 = c51073Oja.A0H;
        String str4 = c51073Oja.A0o.value;
        int i4 = c51073Oja.A0m;
        String str5 = C4DM.A05.value;
        String str6 = this.A09;
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        String str7 = c51073Oja.A0E.value;
        C6I4 c6i4 = c51073Oja.A0C;
        C51101Ok7 c51101Ok7A01 = c50966Ohm.A01();
        int i5 = this.A00;
        int i6 = videoPlayerParams.A0O;
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        C53896QiC c53896QiC = c51073Oja.A0G;
        C6JJ c6jj = c53896QiC != null ? c53896QiC.A01 : null;
        String str8 = this.A06;
        C6JQ c6jq = this.A04;
        boolean z3 = c6jq.A0B;
        boolean z4 = c51073Oja.A0P;
        C118835ih c118835ih = c51063OjQ.A08;
        if (c118835ih != null) {
            boolean zA0Z = c118835ih.A0Z();
            String strA02 = C51073Oja.A02(c51073Oja);
            String str9 = c51073Oja.A0M;
            String str10 = this.A07;
            String str11 = this.A08;
            float fA0A = c51063OjQ.A0A();
            int iBG5 = c51063OjQ.BG5();
            String str12 = this.A0A;
            c115545c3.A0W(fbUserSession, c6i4, c51101Ok7A01, c6i3, playerOrigin, c6jj, videoPlayerParams, c6pd2, c6pd3, c77173i9, strA01, str4, str5, str3, str6, null, str7, "heroplayer2", str8, strA02, str9, str10, str11, null, str12, c6jq.A0A, c6jp.A0q, null, AbstractC165627oS.A16(c51063OjQ), "", null, null, fA0A, i2, i3, i4, i5, i6, iBG5, -1, -1, z, z2, false, z3, z4, zA0Z, false, c6jp.A0l, false, c6jp.A0j, false);
            C52R c52r = c51073Oja.A0a;
            String strA032 = C51073Oja.A03(c51073Oja);
            if (strA032 == null) {
                strA032 = "";
            }
            PlayerOrigin playerOrigin2 = c51073Oja.A0F;
            C6I3 c6i32 = c51073Oja.A0D;
            C4DM c4dm = c51073Oja.A0Z;
            Integer num = c51073Oja.A0p;
            C6PD c6pd4 = c51073Oja.A0I;
            if (c6pd4 != null) {
                i = c6pd4.bitrate;
                str2 = c6pd4.fbQualityLabel;
            } else {
                i = c51073Oja.A03;
                str2 = null;
            }
            int i7 = c51073Oja.A0m;
            long j = this.A01;
            EnumC105054wK enumC105054wK = c51073Oja.A0o;
            boolean z5 = videoPlayerParams.A1i;
            C6PD c6pd5 = c51073Oja.A0I;
            String str13 = c6pd5 != null ? c6pd5.codecs : null;
            String strA0r = AbstractC50863Ofy.A0r(c6pd5);
            String strA0r2 = AbstractC50863Ofy.A0r(c51073Oja.A0H);
            float fA00 = C51073Oja.A00(c51073Oja);
            C118835ih c118835ih2 = c51063OjQ.A08;
            if (c118835ih2 != null) {
                c52r.A08(c50966Ohm, c6i32, c4dm, enumC105054wK, playerOrigin2, num, str3, strA032, str2, str13, strA0r, strA0r2, str12, str10, str11, str6, fA00, i, i7, j, 0L, -1L, z5, c118835ih2.A0Z());
                c51073Oja.A09(c50966Ohm, c6jq, c6jp, str12, this.A02, false);
                c50966Ohm.A03();
                c51073Oja.A02 = i2;
                c51073Oja.A01 = i3;
                if (c53896QiC != null) {
                    int i8 = c51073Oja.A0m;
                    PlayerOrigin playerOrigin3 = c51073Oja.A0F;
                    C6I3 c6i33 = c51073Oja.A0D;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    AnonymousClass001.A1E("pos", mapA0w, i8);
                    C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_started_playing", mapA0w, null);
                    return;
                }
                return;
            }
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }
}
