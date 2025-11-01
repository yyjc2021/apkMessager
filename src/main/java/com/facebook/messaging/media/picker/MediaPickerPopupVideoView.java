package com.facebook.messaging.media.picker;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36482HUz;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C45V;
import p000X.C475727j;
import p000X.C4DM;
import p000X.C5VN;
import p000X.C6J1;
import p000X.C6J8;
import p000X.C6J9;
import p000X.EnumC105054wK;
import p000X.HWV;
import p000X.JMB;

/* loaded from: classes8.dex */
public class MediaPickerPopupVideoView extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A0A = CallerContext.A0A(MediaPickerPopupVideoView.class, "messenger_montage_media_picker", "messenger_montage_media_picker");
    public C475727j A00;
    public C0M4 A01;
    public JMB A02;
    public MediaResource A03;
    public RichVideoPlayer A04;
    public ExecutorService A05;
    public boolean A06;
    public boolean A07;
    public final C0M4 A08;
    public final C5VN A09;

    public MediaPickerPopupVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A08 = AbstractC93744aC.A0G();
        this.A09 = (C5VN) C272118f.A01(49287);
    }

    public static void A00(FbUserSession fbUserSession, MediaPickerPopupVideoView mediaPickerPopupVideoView, EnumC105054wK enumC105054wK) {
        RichVideoPlayer richVideoPlayer = mediaPickerPopupVideoView.A04;
        if (richVideoPlayer == null || !richVideoPlayer.Bbl()) {
            return;
        }
        mediaPickerPopupVideoView.A04.Cgd(enumC105054wK);
        mediaPickerPopupVideoView.A04.invalidate();
        mediaPickerPopupVideoView.A04.A0J();
        RichVideoPlayer richVideoPlayer2 = mediaPickerPopupVideoView.A04;
        C24750yX.A0G(fbUserSession, 0);
        HWV hwvA0G = richVideoPlayer2.A0G();
        List<AbstractC36482HUz> list = hwvA0G.A07;
        for (AbstractC36482HUz abstractC36482HUz : list) {
            C24750yX.A0G(abstractC36482HUz, 0);
            abstractC36482HUz.A0Q();
            abstractC36482HUz.A0M();
            abstractC36482HUz.A0H();
        }
        list.clear();
        hwvA0G.A06.clear();
        hwvA0G.A04 = null;
        mediaPickerPopupVideoView.A04.removeAllViews();
        mediaPickerPopupVideoView.A04 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0U(FbUserSession fbUserSession, EnumC105054wK enumC105054wK) {
        RichVideoPlayer richVideoPlayer;
        float fA04;
        MediaResource mediaResource;
        if (this.A03 == null || (richVideoPlayer = this.A04) == null) {
            this.A07 = true;
            return;
        }
        C6J9 c6j9 = richVideoPlayer.A08;
        if (c6j9 != null) {
            VideoDataSource videoDataSource = c6j9.A03.A0a;
            Preconditions.checkNotNull(videoDataSource);
            Uri uri = videoDataSource.A07;
            if (uri == null || (mediaResource = this.A03) == null || !uri.equals(mediaResource.A0G)) {
                Preconditions.checkNotNull(this.A03);
                this.A04.A0J();
                MediaResource mediaResource2 = this.A03;
                int i = mediaResource2.A02;
                long j = i == -1 ? 0L : i;
                int i2 = mediaResource2.A01;
                long j2 = i2 == -2 ? mediaResource2.A08 : i2;
                if (this.A06) {
                    fA04 = AbstractC36436HSr.A04(this, AbstractC36435HSq.A04(this));
                    this.A04.setLayoutParams(new FrameLayout.LayoutParams(getWidth(), getHeight()));
                } else {
                    this.A04.setLayoutParams(new FrameLayout.LayoutParams(getWidth(), getWidth()));
                    fA04 = 1.0f;
                }
                RectF rectF = VideoDataSource.A0D;
                C45V c45v = new C45V();
                MediaResource mediaResource3 = this.A03;
                c45v.A03 = mediaResource3.A0G;
                c45v.A04 = C4DM.A03;
                VideoDataSource videoDataSource2 = new VideoDataSource(c45v);
                C6J1 c6j1 = new C6J1();
                c6j1.A0Z = videoDataSource2;
                c6j1.A0N = (int) (j2 - j);
                c6j1.A0L = (int) j;
                c6j1.A04 = (int) j2;
                c6j1.A27 = true;
                String strA02 = mediaResource3.A02();
                if (strA02 != null) {
                    c6j1.A0s = strA02;
                }
                C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, new VideoPlayerParams(c6j1));
                c6j8A0k.A00 = fA04;
                c6j8A0k.A02(A0A);
                C6J9 c6j9A01 = c6j8A0k.A01();
                this.A04.D1c(EnumC105054wK.A09, true);
                this.A04.A0P(c6j9A01);
            }
        }
        this.A04.ChJ(enumC105054wK);
        this.A04.setVisibility(0);
    }

    public MediaPickerPopupVideoView(Context context) {
        super(context);
        this.A08 = AbstractC93744aC.A0G();
        this.A09 = (C5VN) C272118f.A01(49287);
    }

    public MediaPickerPopupVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A08 = AbstractC93744aC.A0G();
        this.A09 = (C5VN) C272118f.A01(49287);
    }
}
