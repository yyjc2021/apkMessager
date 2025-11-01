package p000X;

import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.surveyplatform.remix.p113ui.RemixFooterFragment;
import com.facebook.surveyplatform.remix.p113ui.RemixSurveyDialogActivity;
import java.util.List;

/* loaded from: classes8.dex */
public final class K18 implements Animation.AnimationListener {

    /* renamed from: $t */
    public final int f2330$t;
    public final Object A00;

    public K18(Object obj, int i) {
        this.f2330$t = i;
        this.A00 = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        String str;
        switch (this.f2330$t) {
            case 0:
                ViewTreeObserverOnPreDrawListenerC36989Hgd viewTreeObserverOnPreDrawListenerC36989Hgd = ((RunnableC42906KQk) this.A00).A00;
                C37773HxD c37773HxD = (C37773HxD) viewTreeObserverOnPreDrawListenerC36989Hgd.A00;
                if (c37773HxD.getActivity() != null) {
                    C62082rd c62082rd = (C62082rd) viewTreeObserverOnPreDrawListenerC36989Hgd.A01;
                    if (c62082rd.A1V() && c62082rd.mView != null) {
                        FragmentActivity activity = c37773HxD.getActivity();
                        String str2 = c37773HxD.A04;
                        C0X0 c0x0BH4 = activity.BH4();
                        List<Fragment> listA0B = c0x0BH4.A0U.A0B();
                        C0A7 c0a7 = new C0A7(c0x0BH4);
                        for (Fragment fragment : listA0B) {
                            if (fragment != null && (fragment instanceof C37773HxD) && (str = ((C37773HxD) fragment).A04) != null && !str.equals(str2)) {
                                c0a7.A0L(fragment);
                            }
                        }
                        c0a7.A07();
                        activity.BH4().A0s();
                        Window window = c37773HxD.requireActivity().getWindow();
                        AnonymousClass066.A00(window);
                        window.clearFlags(16);
                        if (c37773HxD.A03 != null) {
                            c37773HxD.A08.get();
                            AnonymousClass066.A00(c37773HxD.A01);
                            C41927Jrs.A00(c37773HxD, c37773HxD.A03);
                            break;
                        }
                    }
                }
                break;
            case 1:
            case 3:
            default:
                ((View) this.A00).setVisibility(8);
                break;
            case 2:
                FrameLayout frameLayout = ((CZL) this.A00).A02;
                if (frameLayout != null) {
                    frameLayout.removeView(null);
                    break;
                }
                break;
            case 4:
                try {
                    ((RemixFooterFragment) this.A00).A05.A00(EnumC39887IwW.DISMISS_SURVEY);
                } catch (C79303mM e) {
                    C18960nH.A0M("Survey Remix: ", "%s: Cancelling violated the state machine. %s %s PLEASE FIX.", e, "Survey Remix: ", "You might have cancelled the survey mutiple times.", "We're dismissing the view since we're in an unknown state.");
                }
                C09Z c09z = (C09Z) this.A00;
                FragmentActivity activity2 = c09z.getActivity();
                if (activity2 != null && (activity2 instanceof RemixSurveyDialogActivity)) {
                    activity2.finish();
                }
                c09z.A0z();
                break;
            case 5:
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
