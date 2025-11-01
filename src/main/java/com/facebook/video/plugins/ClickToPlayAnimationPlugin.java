package com.facebook.video.plugins;

import android.animation.Animator;
import android.content.Context;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36436HSr;
import p000X.AbstractC39151IhR;
import p000X.C24750yX;
import p000X.C36896Hf6;
import p000X.C39140IhC;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ClickToPlayAnimationPlugin extends AbstractC39151IhR {
    public final Animator.AnimatorListener A00;
    public final ImageView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickToPlayAnimationPlugin(Context context) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        A0D(C01932._name_removed__res_0x7f1e0121);
        ((AbstractC39151IhR) this).A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0470);
        C39140IhC.A03(this, 51);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = new C36896Hf6((Object) this, 28);
        this.A01 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b11c5);
        C39140IhC.A03(this, 50);
    }

    private final void A00(int i) {
        ImageView imageView = this.A01;
        Animator.AnimatorListener animatorListener = this.A00;
        C24750yX.A0G(imageView, 0);
        AbstractC36436HSr.A18(imageView);
        imageView.setImageResource(i);
        imageView.setScaleX(0.5f);
        imageView.setScaleY(0.5f);
        imageView.setAlpha(1.0f);
        imageView.setVisibility(0);
        imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(0.5f).setDuration(250L).setListener(animatorListener);
    }

    @Override // p000X.AbstractC39151IhR
    public void A0i() {
        super.A0i();
        A00(C01892.fullscreen_pause_icon);
    }

    @Override // p000X.AbstractC39151IhR
    public void A0j() {
        super.A0j();
        A00(C01892.fullscreen_play_icon);
    }
}
