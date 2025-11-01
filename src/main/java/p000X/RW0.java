package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Present;

/* loaded from: classes10.dex */
public final class RW0 implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logError$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C51073Oja A02;
    public final /* synthetic */ QXJ A03;
    public final /* synthetic */ C53860QhX A04;
    public final /* synthetic */ C6JQ A05;
    public final /* synthetic */ C6JP A06;
    public final /* synthetic */ String A07;

    public RW0(C51073Oja c51073Oja, QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str, int i, int i2) {
        this.A01 = i;
        this.A02 = c51073Oja;
        this.A06 = c6jp;
        this.A05 = c6jq;
        this.A03 = qxj;
        this.A00 = i2;
        this.A04 = c53860QhX;
        this.A07 = str;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        int i = this.A01;
        if (i >= 0) {
            C51073Oja c51073Oja = this.A02;
            if (c51073Oja.A0Q) {
                c51073Oja.A08();
                C6JP c6jp = this.A06;
                C6JQ c6jq = this.A05;
                QXJ qxj = this.A03;
                long j = this.A00;
                Integer num = c51073Oja.A0p;
                String str = this.A04.A02;
                String str2 = this.A07;
                C24750yX.A0G(num, 5);
                C51073Oja.A06(c51073Oja, new RWF(c51073Oja, qxj, c6jq, c6jp, num, str2, null, str, null, i, 0L, j));
            }
        }
        C51073Oja c51073Oja2 = this.A02;
        c51073Oja2.A0Q = false;
        C53860QhX c53860QhX = this.A04;
        String str3 = c53860QhX.A02;
        C6I3 c6i3 = c51073Oja2.A0D;
        VideoPlayerParams videoPlayerParams = c51073Oja2.A0b;
        String str4 = videoPlayerParams.A0u;
        C18960nH.A0N("FbHeroPlayerLogger", "HeroPlayer error[%s] playerType[%s] videoId[%s]", str3, c6i3, str4);
        String strA0Z = AbstractC10760Rg.A0Z("HeroPlayer error:", str3);
        C115545c3 c115545c3 = c51073Oja2.A0c;
        FbUserSession fbUserSession = c51073Oja2.A0V;
        C6I3 c6i32 = c51073Oja2.A0D;
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        Uri uri = videoDataSource != null ? videoDataSource.A07 : null;
        String str5 = c51073Oja2.A0E.value;
        PlayerOrigin playerOrigin = c51073Oja2.A0F;
        EnumC51121OkR enumC51121OkR = c53860QhX.A01;
        C24750yX.A0B(enumC51121OkR);
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        C24750yX.A0B(enumC51000OiK);
        String str6 = c53860QhX.A03;
        C24750yX.A0B(str6);
        String strA01 = AbstractC132046Ji.A01(c51073Oja2.A0p);
        C6JP c6jp2 = this.A06;
        int i2 = c6jp2.A07;
        int i3 = c6jp2.A06;
        C6PD c6pd = c51073Oja2.A0I;
        C6PD c6pd2 = c51073Oja2.A0H;
        boolean z = this.A05.A0B;
        boolean z2 = c51073Oja2.A0P;
        String strA03 = C51073Oja.A03(c51073Oja2);
        String str7 = this.A07;
        String str8 = c51073Oja2.A0M;
        C6PD c6pd3 = c51073Oja2.A0I;
        String str9 = c6pd3 != null ? c6pd3.codecs : null;
        C6PD c6pd4 = c51073Oja2.A0H;
        String str10 = c6pd4 != null ? c6pd4.codecs : null;
        boolean zA1W = AbstractC93744aC.A1W(strA0Z);
        RectF rectF = VideoDataSource.A0D;
        C45V c45v = new C45V();
        c45v.A03 = uri;
        c115545c3.A0b(fbUserSession, c6i32, playerOrigin, new VideoDataSource(c45v), videoPlayerParams, c6pd, c6pd2, new Present(enumC51121OkR), new Present(enumC51000OiK), null, strA0Z, str4, str5, str6, "heroplayer2", strA01, strA03, str7, str8, null, str9, str10, i2, i3, i, 0L, -1L, z, z2, zA1W, zA1W);
        c51073Oja2.A0e.A04(enumC51000OiK, enumC51121OkR, "FbHeroPlayerLogger", str4, strA0Z);
        C53896QiC c53896QiC = c51073Oja2.A0G;
        if (c53896QiC != null) {
            c53896QiC.A02(fbUserSession, c51073Oja2.A0D, c51073Oja2.A0F, str3, i);
        }
    }
}
