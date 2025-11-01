package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class RWF implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logPausedEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C51073Oja A03;
    public final /* synthetic */ QXJ A04;
    public final /* synthetic */ C6JQ A05;
    public final /* synthetic */ C6JP A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public RWF(C51073Oja c51073Oja, QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, int i, long j, long j2) {
        this.A03 = c51073Oja;
        this.A07 = num;
        this.A00 = i;
        this.A0A = str;
        this.A04 = qxj;
        this.A0B = str2;
        this.A02 = j;
        this.A08 = str3;
        this.A09 = str4;
        this.A06 = c6jp;
        this.A05 = c6jq;
        this.A01 = j2;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        int i;
        int i2;
        int i3;
        long j;
        int i4;
        long j2;
        int i5;
        int i6;
        int i7;
        long j3;
        int i8;
        long j4;
        int iA03;
        int iA02;
        int iA032;
        int iA022;
        int i9;
        int i10;
        int i11;
        int i12;
        C51073Oja c51073Oja = this.A03;
        c51073Oja.A0Q = false;
        AbstractC51089Ojq abstractC51089OjqA01 = C51073Oja.A01(c51073Oja);
        Object objA03 = C51073Oja.A03(c51073Oja);
        if (objA03 == null) {
            objA03 = 0;
        }
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        String str = videoPlayerParams.A0u;
        if (str == null) {
            str = "";
        }
        C51073Oja.A07(c51073Oja, "PAUSED: playerid %s for vid %s", objA03, str);
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        C118835ih c118835ih = c51063OjQ.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        List listA0I = c118835ih.A0I();
        C115545c3 c115545c3 = c51073Oja.A0c;
        FbUserSession fbUserSession = c51073Oja.A0V;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = c51073Oja.A0D;
        Integer num = this.A07;
        String strA01 = AbstractC132046Ji.A01(num);
        C6PD c6pd = c51073Oja.A0I;
        C6PD c6pd2 = c51073Oja.A0H;
        int i13 = c51073Oja.A02;
        int i14 = c51073Oja.A01;
        String str2 = c51073Oja.A0n.value;
        int i15 = this.A00;
        int i16 = c51073Oja.A0m;
        String str3 = this.A0A;
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        String str4 = c51073Oja.A0E.value;
        QXJ qxj = this.A04;
        if (qxj != null) {
            i = qxj.A03;
            i2 = qxj.A04;
            i3 = (int) qxj.A08;
            j = qxj.A05;
            i4 = qxj.A02;
            j2 = qxj.A07;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            j = 0;
            i4 = 0;
            j2 = 0;
        }
        C7Z5 c7z5 = new C7Z5(i, i2, j, i3, i4, j2);
        if (qxj != null) {
            i5 = qxj.A00;
            i6 = qxj.A01;
            i7 = (int) qxj.A06;
            j3 = qxj.A05;
            i8 = qxj.A02;
            j4 = qxj.A07;
        } else {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            j3 = 0;
            i8 = 0;
            j4 = 0;
        }
        C7Z5 c7z52 = new C7Z5(i5, i6, j3, i7, i8, j4);
        String str5 = C4DM.A05.value;
        String strA04 = C51073Oja.A04(c51073Oja);
        String str6 = this.A0B;
        if (abstractC51089OjqA01 == null) {
            iA03 = 0;
            iA02 = 0;
        } else {
            iA03 = abstractC51089OjqA01.A03();
            iA02 = abstractC51089OjqA01.A02();
        }
        boolean z = c51073Oja.A0R;
        boolean z2 = c51073Oja.A0O;
        long j5 = this.A02;
        String str7 = this.A08;
        String str8 = this.A09;
        C6JP c6jp = this.A06;
        int i17 = c6jp.A04;
        int i18 = c6jp.A05;
        int i19 = c6jp.A0A;
        int i20 = c6jp.A08;
        int i21 = c6jp.A02;
        int i22 = c6jp.A03;
        boolean z3 = c51073Oja.A0P;
        String strA02 = C51073Oja.A02(c51073Oja);
        int iBG5 = c51063OjQ.BG5();
        long j6 = c6jp.A0F;
        long j7 = this.A05.A02;
        boolean zA01 = c6jp.A01();
        boolean z4 = c6jp.A0j;
        boolean z5 = c6jp.A0n;
        boolean z6 = c6jp.A0l;
        boolean z7 = c6jp.A0f;
        String str9 = c6jp.A0b;
        if (str9 == null) {
            str9 = "";
        }
        c115545c3.A0Y(fbUserSession, c7z5, c7z52, null, c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, c77173i9, strA01, str2, str, str3, null, str4, "heroplayer2", str5, strA04, str7, str8, null, strA02, null, str9, listA0I, i13, i14, i15, i16, iA03, iA02, i17, i18, i19, i20, i21, i22, -1, 0, iBG5, j5, j6, j7, z, z2, false, z3, zA01, false, z4, z5, z6, false, z7);
        C52R c52r = c51073Oja.A0a;
        String strA03 = C51073Oja.A03(c51073Oja);
        if (strA03 == null) {
            strA03 = "";
        }
        PlayerOrigin playerOrigin2 = c51073Oja.A0F;
        C6I3 c6i32 = c51073Oja.A0D;
        C6PD c6pd3 = c51073Oja.A0I;
        int i23 = c6pd3 != null ? c6pd3.bitrate : c51073Oja.A03;
        String str10 = c6pd3 != null ? c6pd3.fbQualityLabel : null;
        int i24 = videoPlayerParams.A0O;
        long j8 = this.A01;
        int i25 = c51073Oja.A0m;
        EnumC105054wK enumC105054wK = c51073Oja.A0n;
        boolean z8 = videoPlayerParams.A1U;
        int i26 = qxj != null ? qxj.A03 : 0;
        int i27 = qxj != null ? (int) qxj.A08 : 0;
        long j9 = c51073Oja.A06;
        long j10 = c51073Oja.A07;
        long j11 = c51073Oja.A05;
        long j12 = c51073Oja.A09;
        long j13 = c51073Oja.A0A;
        long j14 = c51073Oja.A08;
        boolean z9 = videoPlayerParams.A1i;
        C6PD c6pd4 = c51073Oja.A0I;
        String str11 = c6pd4 != null ? c6pd4.codecs : null;
        String strA0r = AbstractC50863Ofy.A0r(c6pd4);
        String strA0r2 = AbstractC50863Ofy.A0r(c51073Oja.A0H);
        float fA00 = C51073Oja.A00(c51073Oja);
        if (abstractC51089OjqA01 != null) {
            iA032 = abstractC51089OjqA01.A03();
            iA022 = abstractC51089OjqA01.A02();
        } else {
            iA032 = 0;
            iA022 = 0;
        }
        C6PD c6pd5 = c51073Oja.A0I;
        if (c6pd5 != null) {
            i9 = c6pd5.width;
            i10 = c6pd5.height;
        } else {
            i9 = 0;
            i10 = 0;
        }
        c52r.A0C(c6i32, enumC105054wK, playerOrigin2, num, str, strA03, "heroplayer2", str10, XplatRemoteAsset.UNKNOWN, str6, str11, strA0r, strA0r2, str7, str8, str3, fA00, i23, i24, i15, i25, i26, i27, iA032, iA022, i9, i10, j8, j9, j10, j11, j12, j13, j14, j5, j6, j7, z8, z9);
        C53896QiC c53896QiC = c51073Oja.A0G;
        if (c53896QiC != null) {
            PlayerOrigin playerOrigin3 = c51073Oja.A0F;
            C6I3 c6i33 = c51073Oja.A0D;
            if (qxj != null) {
                i11 = qxj.A03;
                i12 = (int) qxj.A08;
            } else {
                i11 = 0;
                i12 = 0;
            }
            C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_paused", C53896QiC.A00(i15, i11, i12), null);
        }
        c51073Oja.A06 = -1L;
        c51073Oja.A07 = -1L;
        c51073Oja.A05 = -1L;
        c51073Oja.A09 = -1L;
        c51073Oja.A0A = -1L;
        c51073Oja.A08 = -1L;
        c51073Oja.A04 = -1L;
    }
}
