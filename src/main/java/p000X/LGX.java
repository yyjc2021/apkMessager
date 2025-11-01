package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.animation.Interpolator;

/* loaded from: classes9.dex */
public final class LGX extends AnimatorListenerAdapter {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Interpolator A02;
    public final /* synthetic */ EnumC44982LFw A03;

    public LGX(Context context, Interpolator interpolator, EnumC44982LFw enumC44982LFw, long j) {
        this.A01 = context;
        this.A03 = enumC44982LFw;
        this.A00 = j;
        this.A02 = interpolator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        NP3.A02(this.A01, this.A02, null, this.A03, Integer.valueOf((int) this.A00));
    }
}
