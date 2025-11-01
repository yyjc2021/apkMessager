package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.creation.p062ui.ClippedQuicksnapFrameLayout;
import com.facebook.orca.R;

/* renamed from: X.AvN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23009AvN extends AnimatorListenerAdapter {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ViewGroup A01;
    public final /* synthetic */ FrameLayout A02;
    public final /* synthetic */ ImageView A03;
    public final /* synthetic */ MsgrQuicksnapComposerFragment A04;
    public final /* synthetic */ ClippedQuicksnapFrameLayout A05;

    public C23009AvN(Context context, ViewGroup viewGroup, FrameLayout frameLayout, ImageView imageView, MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment, ClippedQuicksnapFrameLayout clippedQuicksnapFrameLayout) {
        this.A03 = imageView;
        this.A04 = msgrQuicksnapComposerFragment;
        this.A00 = context;
        this.A01 = viewGroup;
        this.A02 = frameLayout;
        this.A05 = clippedQuicksnapFrameLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = this.A04;
        ((QP3) C273418w.A0D(msgrQuicksnapComposerFragment.A0E)).A01(this.A00);
        C0K4 c0k4 = msgrQuicksnapComposerFragment.A0O;
        if (((C23087Awt) c0k4.getValue()).A07 && msgrQuicksnapComposerFragment.mView != null) {
            ViewGroup viewGroup = this.A01;
            viewGroup.findViewById(R.id._name_removed__res_0x7f0b0ef5).setVisibility(0);
            View viewFindViewById = viewGroup.findViewById(R.id._name_removed__res_0x7f0b0ef9);
            viewFindViewById.setVisibility(0);
            viewFindViewById.setBackgroundColor(AbstractC22352AkD.A0d(msgrQuicksnapComposerFragment.A0M).BHB());
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC27922DEv(9, viewGroup, AbstractC42681u7.A02(null, null, new C22471AmB(viewFindViewById, viewGroup, msgrQuicksnapComposerFragment, null, 3), AbstractC22355AkG.A0D(msgrQuicksnapComposerFragment), 3), msgrQuicksnapComposerFragment, viewFindViewById));
            C23087Awt c23087Awt = (C23087Awt) c0k4.getValue();
            c23087Awt.A07 = false;
            c23087Awt.A00();
        }
        this.A02.removeView(this.A05);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        C24750yX.A0G(animator, 0);
        super.onAnimationStart(animator);
        this.A03.setVisibility(4);
    }
}
