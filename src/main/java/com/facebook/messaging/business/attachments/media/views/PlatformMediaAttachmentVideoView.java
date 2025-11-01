package com.facebook.messaging.business.attachments.media.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentVideoData;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C138606eO;
import p000X.C24750yX;
import p000X.C2KC;
import p000X.C39157IhZ;
import p000X.C40435JEe;
import p000X.C6I3;
import p000X.EnumC105054wK;
import p000X.EnumC131616Hn;
import p000X.JVA;

/* loaded from: classes8.dex */
public class PlatformMediaAttachmentVideoView extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A07 = CallerContext.A06(PlatformMediaAttachmentVideoView.class);
    public double A00;
    public double A01;
    public PlatformMediaAttachmentVideoData A02;
    public JVA A03;
    public C40435JEe A04;
    public VideoPlayerParams A05;
    public RichVideoPlayer A06;

    public PlatformMediaAttachmentVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A02 = null;
        this.A05 = null;
        this.A04 = (C40435JEe) AbstractC272018e.A05(114992);
        this.A03 = (JVA) AbstractC272018e.A05(114990);
        A0T(C01932._name_removed__res_0x7f1e0658);
        RichVideoPlayer richVideoPlayer = (RichVideoPlayer) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d6f);
        this.A06 = richVideoPlayer;
        richVideoPlayer.A0O(new PlayerOrigin(EnumC131616Hn.A1E, "media_template"));
        this.A06.A0K(C6I3.A0F);
        RichVideoPlayer richVideoPlayer2 = this.A06;
        Context context2 = getContext();
        richVideoPlayer2.A0R(new VideoPlugin(context2));
        this.A06.A0R(new CoverImagePlugin(context2, A07));
        this.A06.A0R(new LoadingSpinnerPlugin(context2));
        RichVideoPlayer richVideoPlayer3 = this.A06;
        C24750yX.A0G(context2, 1);
        Integer num = C0RG.A01;
        C39157IhZ c39157IhZ = new C39157IhZ(context2, C01932._name_removed__res_0x7f1e0735);
        View view = c39157IhZ.A00;
        if (view != null) {
            C2KC.A01(view, num);
        }
        richVideoPlayer3.A0R(c39157IhZ);
        this.A06.A0R(new C138606eO(context2));
        this.A06.D1c(EnumC105054wK.A09, true);
        this.A01 = 0.0d;
        this.A00 = 0.0d;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1412448189);
        super.onDetachedFromWindow();
        this.A06.Cgd(EnumC105054wK.A08);
        JVA jva = this.A03;
        if (jva != null) {
            AbstractC93744aC.A17(getContext());
            jva.A00();
        }
        C0DX.A0C(1697467146, iA06);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x002b, code lost:
    
        if (r5 != 1073741824) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003a  */
    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        if (this.A02 != null) {
            double d = this.A01;
            if (d == 0.0d || d < this.A00) {
                if (i2 == 0) {
                    int iMin = (int) (size2 / this.A01);
                    int i3 = Integer.MIN_VALUE;
                    if (mode == Integer.MIN_VALUE) {
                        iMin = Math.min(size, iMin);
                        i2 = View.MeasureSpec.makeMeasureSpec(iMin, i3);
                    } else if (mode != 0) {
                        i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                    } else {
                        i2 = View.MeasureSpec.makeMeasureSpec(iMin, i3);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.A06.Cgd(EnumC105054wK.A08);
        JVA jva = this.A03;
        if (jva != null) {
            AbstractC93744aC.A17(getContext());
            jva.A00();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 8 || i == 4) {
            this.A06.Cgd(EnumC105054wK.A08);
            JVA jva = this.A03;
            if (jva != null) {
                AbstractC93744aC.A17(getContext());
                jva.A00();
            }
        }
    }

    public PlatformMediaAttachmentVideoView(Context context) {
        this(context, null);
    }

    public PlatformMediaAttachmentVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
