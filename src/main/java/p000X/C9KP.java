package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.9KP */
/* loaded from: classes5.dex */
public final class C9KP extends C1H4 {
    public FbUserSession A00;
    public C23923BRa A01;
    public CSj A02;

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45V c45v = new C45V();
        C23923BRa c23923BRa = this.A01;
        C9HK c9hk = c23923BRa.A02;
        String str = c9hk.A05;
        Uri uri = C0CP.A00;
        c45v.A03 = str != null ? Uri.parse(str) : null;
        String str2 = c9hk.A06;
        c45v.A02 = str2 != null ? Uri.parse(str2) : null;
        c45v.A04 = C4DM.A05;
        c45v.A07 = c9hk.A03;
        C4MP c4mp = (C4MP) AbstractC272018e.A05(115496);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0G(context, 1);
            AH7 ah7 = new AH7();
            ah7.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            C6J1 c6j1 = new C6J1();
            c6j1.A03(c23923BRa.A03);
            c6j1.A0N = (int) c9hk.A01;
            c6j1.A2C = true;
            c6j1.A27 = true;
            c6j1.A0Z = new VideoDataSource(c45v);
            VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
            FbUserSession fbUserSession = this.A00;
            C6J8 c6j8 = new C6J8(fbUserSession);
            c6j8.A02 = videoPlayerParams;
            c6j8.A04(C2CD.A01(c9hk.A04), "CoverImageParamsKey");
            C9V5 c9v5 = new C9V5() { // from class: X.9V1
            };
            c9v5.A04(EnumC105054wK.A09, false);
            c9v5.A06 = true;
            C2JI.A00(c479229a, new C90W(11, videoPlayerParams, this), new Object[]{C0Es.A00});
            C88Z c88zA05 = C88Y.A05(c41681s6);
            c88zA05.A2Q(fbUserSession);
            c88zA05.A2T(c9v5);
            c88zA05.A2V(true);
            c88zA05.A2W(false);
            C88Y c88y = c88zA05.A01;
            c88y.A0T = true;
            c88y.A0Q = true;
            c88y.A0M = C24750yX.A07(ah7);
            c88zA05.A2R(C6I3.A09);
            c88zA05.A2S(c9hk.A02);
            c88y.A0V = true;
            c88zA05.A2U(c6j8.A01());
            c88zA05.A2P(c9hk.A00);
            return c88zA05.A2N();
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
