package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hmq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37301Hmq extends FrameLayout {
    public ImmersiveVideoPlayerView A00;
    public Function1 A01;
    public Function1 A02;
    public CallerContext A03;
    public final FrameLayout A04;
    public final NetworkImageView A05;

    public C37301Hmq(Context context, CallerContext callerContext) {
        super(context, null, 0);
        this.A03 = callerContext;
        C24750yX.A0D(AbstractC43441vY.A0f);
        this.A03 = callerContext == null ? CallerContext.A0B("EmbodimentMediaView") : callerContext;
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e037a, (ViewGroup) this, true);
        NetworkImageView networkImageView = (NetworkImageView) AbstractC36436HSr.A0M(this, R.id._name_removed__res_0x7f0b021e);
        networkImageView.A00 = networkImageView.A00;
        networkImageView.setVisibility(8);
        networkImageView.A04 = true;
        this.A05 = networkImageView;
        FrameLayout frameLayout = (FrameLayout) AbstractC36436HSr.A0M(this, R.id._name_removed__res_0x7f0b021f);
        frameLayout.setVisibility(8);
        this.A04 = frameLayout;
    }

    public final void A00(C27629Cyv c27629Cyv) throws IllegalStateException {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A06();
        }
        this.A00 = null;
        ViewGroup viewGroup = this.A04;
        viewGroup.removeAllViews();
        viewGroup.setVisibility(8);
        if (c27629Cyv.A00.intValue() == 0) {
            NetworkImageView networkImageView = this.A05;
            networkImageView.A02 = C36646Hav.A00(this, c27629Cyv, 25);
            networkImageView.A03 = new HT6(this, 38);
            networkImageView.A02(c27629Cyv.A01);
            networkImageView.setVisibility(0);
            return;
        }
        ImmersiveVideoPlayerView immersiveVideoPlayerView2 = this.A00;
        if (immersiveVideoPlayerView2 == null) {
            View viewInflate = ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e029d, viewGroup, false);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView");
            immersiveVideoPlayerView2 = (ImmersiveVideoPlayerView) viewInflate;
            AbstractC36437HSs.A0V(immersiveVideoPlayerView2).setLooping(true);
            viewGroup.addView(immersiveVideoPlayerView2);
            viewGroup.setVisibility(0);
            this.A00 = immersiveVideoPlayerView2;
        }
        Integer num = immersiveVideoPlayerView2.A09;
        if (num != C0RG.A0C) {
            if (num == C0RG.A01) {
                AbstractC36437HSs.A0V(immersiveVideoPlayerView2).seekTo(1);
                immersiveVideoPlayerView2.A07();
            } else {
                try {
                    ImmersiveVideoPlayerView.A05(immersiveVideoPlayerView2, c27629Cyv.A01);
                    immersiveVideoPlayerView2.A08(false);
                    immersiveVideoPlayerView2.A07 = new KLO(c27629Cyv, this);
                } catch (Exception e) {
                    C18960nH.A0H("EmbodimentMediaView", AbstractC10760Rg.A0Z("Failed to initialize video player for intro video with url: ", c27629Cyv.A01), e);
                    Function1 function1 = this.A01;
                    if (function1 != null) {
                        function1.invoke(e);
                    }
                }
            }
        }
        this.A05.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-110678685);
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A06();
        }
        this.A00 = null;
        FrameLayout frameLayout = this.A04;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        super.onDetachedFromWindow();
        C0DX.A0C(1648834956, iA06);
    }
}
