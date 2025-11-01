package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.9Vq */
/* loaded from: classes5.dex */
public final class C197949Vq extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A0A = CallerContext.A06(C197949Vq.class);
    public static final String __redex_internal_original_name = "VideoStickerAttachmentView";
    public Context A00;
    public FbUserSession A01;
    public FbDraweeView A02;
    public C273418w A03;
    public C273418w A04;
    public ImageAttachmentData A05;
    public Message A06;
    public InterfaceC22217Ahu A07;
    public RichVideoPlayer A08;
    public C6J9 A09;

    public static final void A00(Uri uri, FbUserSession fbUserSession, C197949Vq c197949Vq, MediaResource mediaResource, String str) {
        Uri uri2;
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
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        if (mediaResource != null && (uri2 = mediaResource.A0E) != null) {
            C2F8 c2f8A01 = C2F8.A01(uri2);
            if (mediaResource.A04 < mediaResource.A00) {
                c2f8A01.A0C = new C194789Gs(90);
            }
            c6j8.A04(c2f8A01.A04(), "OverlayImageParamsKey");
        }
        c197949Vq.A09 = c6j8.A01();
    }

    public static final void A01(C197949Vq c197949Vq, C6J9 c6j9) {
        String str;
        InterfaceC22217Ahu interfaceC22217Ahu;
        if (c6j9 != null) {
            c197949Vq.A08.A0P(c6j9);
            Message message = c197949Vq.A06;
            if (message == null || (str = message.A1q) == null || (interfaceC22217Ahu = c197949Vq.A07) == null) {
                return;
            }
            interfaceC22217Ahu.Ce4(str);
        }
    }

    public final void A0U(EnumC105054wK enumC105054wK) {
        String str;
        InterfaceC22217Ahu interfaceC22217Ahu;
        RichVideoPlayer richVideoPlayer = this.A08;
        if (richVideoPlayer.isPlaying()) {
            richVideoPlayer.Cgd(enumC105054wK);
        }
        this.A02.setVisibility(0);
        this.A08.setVisibility(8);
        Message message = this.A06;
        if (message == null || (str = message.A1q) == null || (interfaceC22217Ahu = this.A07) == null) {
            return;
        }
        interfaceC22217Ahu.Ce3(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0054  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onVisibilityChanged(View view, int i) {
        C2CD c2cdA00;
        ImageAttachmentUris imageAttachmentUris;
        MediaResource mediaResource;
        Uri uri;
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            if (i == 4 || i == 8) {
                A0U(EnumC105054wK.A08);
                return;
            }
            return;
        }
        this.A02.setVisibility(0);
        this.A08.setVisibility(8);
        ImageAttachmentData imageAttachmentData = this.A05;
        if (imageAttachmentData != null && (mediaResource = imageAttachmentData.A09) != null && (uri = mediaResource.A0F) != null) {
            this.A02.A08(uri, A0A);
        }
        ImageAttachmentData imageAttachmentData2 = this.A05;
        if (imageAttachmentData2 != null) {
            FbUserSession fbUserSession = this.A01;
            C6J9 c6j9 = this.A09;
            if (c6j9 == null) {
                MediaResource mediaResource2 = imageAttachmentData2.A09;
                if (mediaResource2 != null) {
                    Uri uri2 = mediaResource2.A0G;
                    if (!AbstractC177428Va.A00(uri2) || uri2 == null) {
                        if (imageAttachmentData2.A07 != C8VT.MP4 || (imageAttachmentUris = imageAttachmentData2.A05) == null || (uri2 = imageAttachmentUris.A02) == null || C0CU.A02(uri2)) {
                            String str = imageAttachmentData2.A0C;
                            if (str != null) {
                                C273418w.A0J(this.A04, new C190848yh(3, fbUserSession, imageAttachmentData2, this), ((C177928Xo) C273418w.A0D(this.A03)).A00(fbUserSession, A0A, str, "video/mp4", Math.max(imageAttachmentData2.A03, imageAttachmentData2.A02)));
                            }
                            Uri uri3 = imageAttachmentData2.A06.A02;
                            C24750yX.A0B(uri3);
                            ImageAttachmentData imageAttachmentData3 = this.A05;
                            if ((imageAttachmentData3 != null ? imageAttachmentData3.A08 : null) != C8VT.GIF || (c2cdA00 = C2CD.A00(uri3)) == null) {
                                return;
                            }
                            this.A02.A0A(A0A, c2cdA00);
                            this.A02.setVisibility(0);
                            this.A08.setVisibility(8);
                            return;
                        }
                    }
                    A00(uri2, fbUserSession, this, mediaResource2, imageAttachmentData2.A0C);
                    c6j9 = this.A09;
                }
            }
            A01(this, c6j9);
        }
    }
}
