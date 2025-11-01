package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.facebook.messaging.rtc.incall.impl.expression.sidebar.SidebarButton;

/* loaded from: classes11.dex */
public final class TwC implements Runnable {
    public static final String __redex_internal_original_name = "ThumbnailAnimationManager$performAnimation$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ SidebarButton A02;
    public final /* synthetic */ TFE A03;

    public TwC(View view, View view2, SidebarButton sidebarButton, TFE tfe) {
        this.A03 = tfe;
        this.A01 = view;
        this.A00 = view2;
        this.A02 = sidebarButton;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TFE tfe = this.A03;
        View view = this.A01;
        View view2 = this.A00;
        SidebarButton sidebarButton = this.A02;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sidebarButton, "rotationY", 0.0f, -90.0f);
        objectAnimatorOfFloat.setDuration(250L);
        tfe.A00 = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "rotationY", -90.0f, -180.0f);
        objectAnimatorOfFloat2.setDuration(250L);
        tfe.A05 = objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "rotationY", -90.0f, -180.0f);
        objectAnimatorOfFloat3.setDuration(250L);
        tfe.A04 = objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "rotationY", -180.0f, -270.0f);
        objectAnimatorOfFloat4.setDuration(250L);
        tfe.A01 = objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, "rotationY", -180.0f, -270.0f);
        objectAnimatorOfFloat5.setDuration(250L);
        tfe.A02 = objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(sidebarButton, "rotationY", -270.0f, -360.0f);
        objectAnimatorOfFloat6.setDuration(250L);
        tfe.A03 = objectAnimatorOfFloat6;
        ObjectAnimator objectAnimator = tfe.A01;
        if (objectAnimator != null) {
            objectAnimator.setStartDelay(1500L);
        }
        ObjectAnimator objectAnimator2 = tfe.A02;
        if (objectAnimator2 != null) {
            objectAnimator2.setStartDelay(1500L);
        }
        ObjectAnimator objectAnimator3 = tfe.A03;
        if (objectAnimator3 != null) {
            objectAnimator3.addListener(new Hh5(3, view2, sidebarButton, view));
        }
        ObjectAnimator objectAnimator4 = tfe.A01;
        if (objectAnimator4 != null) {
            objectAnimator4.addListener(new S2M(view, view2, sidebarButton, tfe, 3));
        }
        ObjectAnimator objectAnimator5 = tfe.A04;
        if (objectAnimator5 != null) {
            objectAnimator5.addListener(new S2M(view2, view, sidebarButton, tfe, 4));
        }
        ObjectAnimator objectAnimator6 = tfe.A00;
        if (objectAnimator6 != null) {
            objectAnimator6.addListener(new C36896Hf6(tfe, 15));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(tfe.A00);
        C0ID.A00(animatorSet);
    }
}
