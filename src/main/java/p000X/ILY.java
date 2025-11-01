package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILY extends C1H4 {
    public FbUserSession A00;
    public IFC A01;
    public MediaItem A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA07 = AbstractC480029j.A07(c479229a, C01903.full_screen_video_rounded_corners);
        FbUserSession fbUserSession = this.A00;
        MediaItem mediaItem = this.A02;
        IFC ifc = this.A01;
        C45V c45v = new C45V();
        String str = mediaItem.A0E;
        C24750yX.A0C(str);
        c45v.A03 = Uri.parse(str);
        c45v.A04 = C4DM.A03;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        int i = ifc.A00;
        c6j1.A0O = i;
        int i2 = ifc.A01;
        c6j1.A0P = i2;
        c6j1.A03(mediaItem.A0D);
        Long l = mediaItem.A0C;
        c6j1.A0N = l != null ? (int) l.longValue() : 0;
        c6j1.A02(EnumC132026Jf.A02, TraceFieldType.TransportType);
        C6J9 c6j9A01 = AbstractC36436HSr.A0k(fbUserSession, new VideoPlayerParams(c6j1)).A01();
        C41681s6 c41681s6 = c479229a.A06;
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(fbUserSession);
        c88zA05.A1Q(drawableA07);
        c88zA05.A2G(true);
        c88zA05.A2T(C39098IgV.A01);
        c88zA05.A2S(PlayerOrigin.A0J);
        c88zA05.A19(i);
        c88zA05.A1J(i2);
        c88zA05.A2W(false);
        c88zA05.A2V(true);
        c88zA05.A0G();
        Context contextA00 = C41681s6.A00(c41681s6);
        C24750yX.A0G(fbUserSession, 2);
        KHE khe = new KHE();
        khe.A00 = contextA00;
        khe.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c88zA05.A01.A0M = C24750yX.A07(khe);
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2U(c6j9A01);
        c88zA05.A2P(i2 / i);
        return c88zA05.A2N();
    }
}
