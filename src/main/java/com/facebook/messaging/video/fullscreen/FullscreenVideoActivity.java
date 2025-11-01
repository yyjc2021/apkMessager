package com.facebook.messaging.video.fullscreen;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.WindowManager;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.VideoQualityPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC39178Ihz;
import p000X.AbstractC53309QBq;
import p000X.AbstractC62122ri;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C39145IhL;
import p000X.C41574Jjq;
import p000X.C51056OjJ;
import p000X.C6I3;
import p000X.C6J8;
import p000X.C6J9;
import p000X.EnumC105054wK;
import p000X.EnumC131616Hn;

/* loaded from: classes8.dex */
public final class FullscreenVideoActivity extends FbFragmentActivity implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A06(FullscreenVideoActivity.class);
    public RichVideoPlayer A00;
    public final C273418w A01 = C273318u.A00(114991);

    private final void A1A() {
        RichVideoPlayer richVideoPlayer = this.A00;
        if (richVideoPlayer != null) {
            richVideoPlayer.Cgd(EnumC105054wK.A24);
        }
        AbstractC62122ri abstractC62122riA00 = C41574Jjq.A00((C41574Jjq) C273418w.A0D(this.A01), "media_template_pause_video");
        if (abstractC62122riA00 != null) {
            abstractC62122riA00.A03();
        }
    }

    private final void A1B() {
        RichVideoPlayer richVideoPlayer = this.A00;
        if (richVideoPlayer != null) {
            richVideoPlayer.D1c(EnumC105054wK.A24, false);
        }
        RichVideoPlayer richVideoPlayer2 = this.A00;
        if (richVideoPlayer2 != null) {
            richVideoPlayer2.ChJ(EnumC105054wK.A24);
        }
        C41574Jjq c41574Jjq = (C41574Jjq) C273418w.A0D(this.A01);
        A2g();
        AbstractC62122ri abstractC62122riA00 = C41574Jjq.A00(c41574Jjq, "media_template_play_video");
        if (abstractC62122riA00 != null) {
            abstractC62122riA00.A03();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        this.A00 = null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        float f;
        VideoPlayerParams videoPlayerParams;
        VideoDataSource videoDataSource;
        RectF rectF;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0411);
        FullScreenVideoLaunchParam fullScreenVideoLaunchParam = (FullScreenVideoLaunchParam) getIntent().getParcelableExtra("full_screen_video_launch_param");
        if (fullScreenVideoLaunchParam != null) {
            RichVideoPlayer richVideoPlayer = (RichVideoPlayer) A2e(R.id._name_removed__res_0x7f0b0d6f);
            this.A00 = richVideoPlayer;
            if (richVideoPlayer != null) {
                richVideoPlayer.A0O(new PlayerOrigin(EnumC131616Hn.A1E, "media_template"));
            }
            RichVideoPlayer richVideoPlayer2 = this.A00;
            if (richVideoPlayer2 != null) {
                richVideoPlayer2.A0K(C6I3.A09);
            }
            RichVideoPlayer richVideoPlayer3 = this.A00;
            if (richVideoPlayer3 != null) {
                richVideoPlayer3.A0R(new LoadingSpinnerPlugin(this));
            }
            RichVideoPlayer richVideoPlayer4 = this.A00;
            if (richVideoPlayer4 != null) {
                richVideoPlayer4.A0R(new VideoPlugin(this));
            }
            RichVideoPlayer richVideoPlayer5 = this.A00;
            if (richVideoPlayer5 != null) {
                richVideoPlayer5.A0R(new LoadingSpinnerPlugin(this));
            }
            RichVideoPlayer richVideoPlayer6 = this.A00;
            if (richVideoPlayer6 != null) {
                C39145IhL c39145IhL = new C39145IhL(this, false);
                AbstractC39178Ihz abstractC39178Ihz = (AbstractC39178Ihz) AbstractC07540Bh.A02(c39145IhL, R.id._name_removed__res_0x7f0b091c);
                VideoQualityPlugin videoQualityPlugin = (VideoQualityPlugin) AbstractC07540Bh.A02(c39145IhL, R.id._name_removed__res_0x7f0b1849);
                C24750yX.A0G(abstractC39178Ihz, 0);
                videoQualityPlugin.A09 = true;
                videoQualityPlugin.A06 = abstractC39178Ihz;
                AbstractC36439HSu.A19(videoQualityPlugin);
                VideoQualityPlugin.A01(videoQualityPlugin);
                videoQualityPlugin.A08 = C0RG.A01;
                richVideoPlayer6.A0R(c39145IhL);
            }
            RichVideoPlayer richVideoPlayer7 = this.A00;
            if (richVideoPlayer7 != null) {
                richVideoPlayer7.D1c(EnumC105054wK.A09, true);
            }
            C6J8 c6j8 = new C6J8(AbstractC22361AkM.A0B(this));
            c6j8.A02 = fullScreenVideoLaunchParam.A05;
            c6j8.A00 = fullScreenVideoLaunchParam.A00;
            c6j8.A02(A02);
            C6J9 c6j9A01 = c6j8.A01();
            double d = fullScreenVideoLaunchParam.A02;
            double d2 = fullScreenVideoLaunchParam.A01;
            Point point = new Point();
            ((WindowManager) AbstractC22360AkL.A0o(this)).getDefaultDisplay().getSize(point);
            int i = point.x;
            int i2 = point.y;
            double d3 = i / i2;
            if (Double.compare(Math.abs(((d / d2) - d3) / d3), 0.15d) < 0) {
                RichVideoPlayer richVideoPlayer8 = this.A00;
                if (richVideoPlayer8 != null) {
                    Matrix matrix = AbstractC53309QBq.A00;
                    float f2 = (int) d;
                    float f3 = (int) d2;
                    float f4 = i;
                    float f5 = i2;
                    float f6 = 0.0f;
                    if (f2 / f3 > f4 / f5) {
                        float f7 = (f2 * f5) / f3;
                        f6 = ((f7 - f4) / 2.0f) / f7;
                        f = 0.0f;
                    } else {
                        float f8 = (f3 * f4) / f2;
                        f = ((f8 - f5) / 2.0f) / f8;
                    }
                    RectF rectFA0b = AbstractC36435HSq.A0b(f6, f, 1.0f - f6, 1.0f - f);
                    VideoPlugin videoPlugin = richVideoPlayer8.A0G().A04;
                    if (videoPlugin != null) {
                        videoPlugin.A02 = new RectF(rectFA0b);
                        C6J9 c6j9 = richVideoPlayer8.A08;
                        if (c6j9 != null && (videoPlayerParams = c6j9.A03) != null && (videoDataSource = videoPlayerParams.A0a) != null && (rectF = videoDataSource.A04) != null) {
                            rectF.set(rectFA0b);
                            C51056OjJ c51056OjJ = richVideoPlayer8.A05;
                            if (c51056OjJ != null) {
                                c51056OjJ.A09.DJY(rectFA0b);
                            }
                        }
                    }
                }
                RichVideoPlayer richVideoPlayer9 = this.A00;
                if (richVideoPlayer9 != null) {
                    richVideoPlayer9.A0U(true);
                }
            }
            RichVideoPlayer richVideoPlayer10 = this.A00;
            if (richVideoPlayer10 != null) {
                richVideoPlayer10.D1c(EnumC105054wK.A24, true);
            }
            RichVideoPlayer richVideoPlayer11 = this.A00;
            if (richVideoPlayer11 != null) {
                richVideoPlayer11.A0P(c6j9A01);
            }
            RichVideoPlayer richVideoPlayer12 = this.A00;
            if (richVideoPlayer12 != null) {
                richVideoPlayer12.Cub(EnumC105054wK.A24, fullScreenVideoLaunchParam.A03);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC879547v
    public void DE7() {
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1274092483);
        super.onPause();
        A1A();
        C0DX.A07(-462780480, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1797604590);
        super.onResume();
        A1B();
        C0DX.A07(-1397444472, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-452265058);
        super.onStart();
        A1B();
        C0DX.A07(-816708023, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1898141571);
        super.onStop();
        A1A();
        C0DX.A07(-672314485, iA00);
    }
}
