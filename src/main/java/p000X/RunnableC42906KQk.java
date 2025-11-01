package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;

/* renamed from: X.KQk */
/* loaded from: classes8.dex */
public final class RunnableC42906KQk implements Runnable {
    public static final String __redex_internal_original_name = "GDPRConsentDetailFragment$3$1";
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC36989Hgd A00;

    public RunnableC42906KQk(ViewTreeObserverOnPreDrawListenerC36989Hgd viewTreeObserverOnPreDrawListenerC36989Hgd) {
        this.A00 = viewTreeObserverOnPreDrawListenerC36989Hgd;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ViewTreeObserverOnPreDrawListenerC36989Hgd viewTreeObserverOnPreDrawListenerC36989Hgd = this.A00;
        FragmentActivity activity = ((Fragment) viewTreeObserverOnPreDrawListenerC36989Hgd.A00).getActivity();
        if (activity != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, R.anim._name_removed__res_0x7f010085);
            animationLoadAnimation.setAnimationListener(new K18(this, 0));
            ((View) viewTreeObserverOnPreDrawListenerC36989Hgd.A02).startAnimation(animationLoadAnimation);
        }
    }
}
