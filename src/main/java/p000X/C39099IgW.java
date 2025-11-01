package p000X;

import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.FbVideoView;

/* renamed from: X.IgW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39099IgW extends FbVideoView implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A08(C39099IgW.class, "video_cover");
    public static final String __redex_internal_original_name = "VideoStickerMessageView";
    public C273418w A00;
    public C273418w A01;
    public JMK A02;

    public static final void A00(Uri uri, Uri uri2, Uri uri3, FbUserSession fbUserSession, C39099IgW c39099IgW, String str, int i, int i2) {
        ImageView imageViewA0F;
        C45V c45v = new C45V();
        c45v.A03 = uri;
        c45v.A04 = C0CP.A03(uri) ? C4DM.A03 : C4DM.A05;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        if (str == null) {
            str = String.valueOf(uri.hashCode() & Integer.MAX_VALUE);
        }
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        c6j1.A27 = true;
        c6j1.A0v = true;
        c6j1.A1D = true;
        c6j1.A03(str);
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        if (uri2 != null && (imageViewA0F = c39099IgW.A0F()) != null) {
            AbstractC1286864n.A01(uri2, imageViewA0F, AbstractC22352AkD.A0G(AbstractC165627oS.A0Q()), A03);
        }
        C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, videoPlayerParams);
        if (uri3 != null) {
            C2F8 c2f8A01 = C2F8.A01(uri3);
            if (i < i2) {
                c2f8A01.A0C = new C194789Gs(90);
            }
            c6j8A0k.A04(c2f8A01.A04(), AbstractC165597oP.A00(67));
        }
        c39099IgW.A0P(c6j8A0k.A01());
    }
}
