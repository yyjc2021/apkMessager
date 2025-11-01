package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.RVt */
/* loaded from: classes10.dex */
public final class RunnableC54986RVt implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logCompleteEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C51073Oja A02;
    public final /* synthetic */ QXJ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ Integer A05;
    public final /* synthetic */ String A06;

    public RunnableC54986RVt(FbUserSession fbUserSession, C51073Oja c51073Oja, QXJ qxj, C6JP c6jp, Integer num, String str, int i) {
        this.A02 = c51073Oja;
        this.A01 = fbUserSession;
        this.A05 = num;
        this.A00 = i;
        this.A06 = str;
        this.A03 = qxj;
        this.A04 = c6jp;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, NumberFormatException {
        int iA03;
        int iA02;
        int iA032;
        int iA022;
        int i;
        int i2;
        C51073Oja c51073Oja = this.A02;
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
        C51073Oja.A07(c51073Oja, "COMPLETED: playerid %s for vid %s", objA03, str);
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        C118835ih c118835ih = c51063OjQ.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        List listA0I = c118835ih.A0I();
        C115545c3 c115545c3 = c51073Oja.A0c;
        FbUserSession fbUserSession = this.A01;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        C6I3 c6i3 = c51073Oja.A0D;
        Integer num = this.A05;
        String strA01 = AbstractC132046Ji.A01(num);
        C6PD c6pd = c51073Oja.A0I;
        C6PD c6pd2 = c51073Oja.A0H;
        int i3 = c51073Oja.A02;
        int i4 = c51073Oja.A01;
        int i5 = this.A00;
        int i6 = c51073Oja.A0m;
        String str2 = this.A06;
        PlayerOrigin playerOrigin = c51073Oja.A0F;
        String str3 = c51073Oja.A0E.value;
        QXJ qxj = this.A03;
        int i7 = qxj.A03;
        int i8 = qxj.A04;
        int i9 = (int) qxj.A08;
        long j = qxj.A05;
        int i10 = qxj.A02;
        long j2 = qxj.A07;
        C7Z5 c7z5 = new C7Z5(i7, i8, j, i9, i10, j2);
        C7Z5 c7z52 = new C7Z5(qxj.A00, qxj.A01, j, (int) qxj.A06, i10, j2);
        String str4 = C4DM.A05.value;
        String strA04 = C51073Oja.A04(c51073Oja);
        if (abstractC51089OjqA01 != null) {
            iA03 = abstractC51089OjqA01.A03();
            iA02 = abstractC51089OjqA01.A02();
        } else {
            iA03 = 0;
            iA02 = 0;
        }
        boolean z = videoPlayerParams.A26;
        boolean z2 = c51073Oja.A0R;
        boolean z3 = c51073Oja.A0O;
        C6JP c6jp = this.A04;
        int i11 = c6jp.A04;
        int i12 = c6jp.A05;
        int i13 = c6jp.A0A;
        int i14 = c6jp.A08;
        int i15 = c6jp.A02;
        int i16 = c6jp.A03;
        boolean z4 = c51073Oja.A0P;
        String strA02 = C51073Oja.A02(c51073Oja);
        int iBG5 = c51063OjQ.BG5();
        boolean zA01 = c6jp.A01();
        boolean z5 = c6jp.A0j;
        boolean z6 = c6jp.A0n;
        String str5 = c6jp.A0b;
        C24750yX.A0B(str5);
        c115545c3.A0Z(fbUserSession, c7z5, c7z52, null, c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, c77173i9, strA01, str, str2, null, str3, "heroplayer2", str4, strA04, null, strA02, str5, listA0I, i3, i4, i5, i6, iA03, iA02, i11, i12, i13, i14, i15, i16, iBG5, z, z2, z3, false, z4, zA01, z5, z6);
        C52R c52r = c51073Oja.A0a;
        String strA03 = C51073Oja.A03(c51073Oja);
        if (strA03 == null) {
            strA03 = "";
        }
        PlayerOrigin playerOrigin2 = c51073Oja.A0F;
        C6I3 c6i32 = c51073Oja.A0D;
        C6PD c6pd3 = c51073Oja.A0I;
        int i17 = c6pd3 != null ? c6pd3.bitrate : c51073Oja.A03;
        String str6 = c6pd3 != null ? c6pd3.fbQualityLabel : null;
        int i18 = videoPlayerParams.A0O;
        boolean z7 = videoPlayerParams.A1U;
        long j3 = c51073Oja.A06;
        long j4 = c51073Oja.A07;
        long j5 = c51073Oja.A05;
        long j6 = c51073Oja.A09;
        long j7 = c51073Oja.A0A;
        long j8 = c51073Oja.A08;
        boolean z8 = videoPlayerParams.A1i;
        String str7 = c6pd3 != null ? c6pd3.codecs : null;
        String strA0r = AbstractC50863Ofy.A0r(c6pd3);
        String strA0r2 = AbstractC50863Ofy.A0r(c51073Oja.A0H);
        float fA00 = C51073Oja.A00(c51073Oja);
        if (abstractC51089OjqA01 != null) {
            iA032 = abstractC51089OjqA01.A03();
            iA022 = abstractC51089OjqA01.A02();
        } else {
            iA032 = 0;
            iA022 = 0;
        }
        C6PD c6pd4 = c51073Oja.A0I;
        if (c6pd4 != null) {
            i = c6pd4.width;
            i2 = c6pd4.height;
        } else {
            i = 0;
            i2 = 0;
        }
        c52r.A0E(c6i32, playerOrigin2, num, str, strA03, "heroplayer2", str6, str7, strA0r, strA0r2, str2, fA00, i17, i18, i7, i9, iA032, iA022, i, i2, j3, j4, j5, j6, j7, j8, z7, z8);
        C53896QiC c53896QiC = c51073Oja.A0G;
        if (c53896QiC != null) {
            C53896QiC.A01(fbUserSession, c51073Oja.A0D, c51073Oja.A0F, c53896QiC, "live_video_finished_playing", C53896QiC.A00(i5, i7, i9), null);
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
