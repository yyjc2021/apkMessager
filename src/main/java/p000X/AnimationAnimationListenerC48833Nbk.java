package p000X;

import android.view.View;
import android.view.animation.Animation;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;

/* renamed from: X.Nbk */
/* loaded from: classes9.dex */
public final class AnimationAnimationListenerC48833Nbk implements Animation.AnimationListener {

    /* renamed from: $t */
    public final int f2842$t;
    public final Object A00;

    public AnimationAnimationListenerC48833Nbk(Object obj, int i) {
        this.f2842$t = i;
        this.A00 = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        View view;
        switch (this.f2842$t) {
            case 0:
                ((AbstractC44967LEr) this.A00).A1Y();
                return;
            case 1:
                view = ((PartialNuxCameraFragment) this.A00).A07;
                break;
            default:
                view = ((LJT) this.A00).A00;
                if (view == null) {
                    return;
                }
                break;
        }
        view.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        if (1 - this.f2842$t == 0) {
            ((PartialNuxCameraFragment) this.A00).A07.setVisibility(0);
        }
    }
}
