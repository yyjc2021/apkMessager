package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.IKb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38404IKb extends C1H4 {
    public FbUserSession A00;
    public ReshareHubPreviewModel A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45V c45v = new C45V();
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A01.A0A);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c45v.A03 = uriA04;
        c45v.A04 = C4DM.A05;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        c6j1.A0v = true;
        c6j1.A27 = true;
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        double d = r3.A02 / r3.A00;
        FbUserSession fbUserSession = this.A00;
        C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, videoPlayerParams);
        c6j8A0k.A00 = d;
        C6J9 c6j9A01 = c6j8A0k.A01();
        C9V6 c9v6 = new C9V6(0);
        C88Z c88zA05 = C88Y.A05(c479229a.A06);
        c88zA05.A2Q(fbUserSession);
        c88zA05.A2T(c9v6);
        c88zA05.A2S(new PlayerOrigin(EnumC131616Hn.A1E, "messenger_reshare_hub_preview"));
        c88zA05.A2W(false);
        c88zA05.A2V(true);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        KHD khd = new KHD();
        khd.A00 = C27791Ba.A00(contextA00, 115017);
        khd.A01 = C27791Ba.A00(contextA00, 115011);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c88zA05.A01.A0M = C24750yX.A07(khd);
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2U(c6j9A01);
        c88zA05.A2P((float) d);
        return c88zA05.A2N();
    }
}
