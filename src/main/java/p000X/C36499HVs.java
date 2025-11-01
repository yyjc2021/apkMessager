package p000X;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.facebook.messaging.media.viewer.adapter.MediaViewPager;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HVs */
/* loaded from: classes8.dex */
public final class C36499HVs implements Animator.AnimatorListener {

    /* renamed from: $t */
    public final int f2137$t;
    public final Object A00;

    @NeverInline
    public C36499HVs(Object obj, int i) {
        this.f2137$t = i;
        this.A00 = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2137$t) {
            case 3:
                C24750yX.A0G(animator, 0);
                animator.removeListener(this);
                ((C176048Jr) this.A00).A07 = false;
                break;
            case 4:
                C24750yX.A0G(animator, 0);
                animator.removeListener(this);
                ((C176048Jr) this.A00).A08 = false;
                break;
            case 5:
                ((MsgrCallControlsView) this.A00).A02 = false;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        String str;
        switch (this.f2137$t) {
            case 0:
                C125665vm c125665vm = (C125665vm) this.A00;
                boolean z = c125665vm.A0R;
                if (!z) {
                    c125665vm.A04(z);
                }
                TextView textView = c125665vm.A0C;
                textView.announceForAccessibility(textView.getText());
                return;
            case 1:
                MediaViewFragment.A0C((MediaViewFragment) this.A00);
                return;
            case 2:
                MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                float f = mediaViewFragment.A0x ? 0.8f : 1.0f;
                View view = mediaViewFragment.A07;
                if (view != null) {
                    view.setAlpha(f);
                }
                MediaViewPager mediaViewPager = mediaViewFragment.A0H;
                if (mediaViewPager == null) {
                    str = "mediaViewPager";
                } else {
                    mediaViewPager.setTranslationY(0.0f);
                    C40995JaQ c40995JaQ = mediaViewFragment.A0I;
                    if (c40995JaQ == null) {
                        str = "mediaViewPagerController";
                    } else {
                        int i = mediaViewFragment.A0x ? 204 : 255;
                        Drawable background = c40995JaQ.A03.getBackground();
                        if (background != null) {
                            background.setAlpha(i);
                        }
                        C41971Jsi c41971Jsi = mediaViewFragment.A0T;
                        if (c41971Jsi != null) {
                            c41971Jsi.A04.setAlpha(f);
                            return;
                        }
                        str = "mediaViewOverlayController";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                C24750yX.A0G(animator, 0);
                animator.removeListener(this);
                ((C176048Jr) this.A00).A07 = false;
                return;
            case 4:
                C24750yX.A0G(animator, 0);
                animator.removeListener(this);
                ((C176048Jr) this.A00).A08 = false;
                return;
            default:
                ((MsgrCallControlsView) this.A00).A02 = false;
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        if (5 - this.f2137$t == 0) {
            ((MsgrCallControlsView) this.A00).A02 = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        String str;
        switch (this.f2137$t) {
            case 0:
                C125665vm c125665vm = (C125665vm) this.A00;
                boolean z = c125665vm.A0R;
                if (z) {
                    c125665vm.A04(z);
                    return;
                }
                return;
            case 1:
                MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                View view = mediaViewFragment.A07;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                C40995JaQ c40995JaQ = mediaViewFragment.A0I;
                if (c40995JaQ == null) {
                    str = "mediaViewPagerController";
                } else {
                    Drawable background = c40995JaQ.A03.getBackground();
                    if (background != null) {
                        background.setAlpha(0);
                    }
                    C41971Jsi c41971Jsi = mediaViewFragment.A0T;
                    if (c41971Jsi != null) {
                        c41971Jsi.A04.setVisibility(8);
                        return;
                    }
                    str = "mediaViewOverlayController";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                return;
            case 3:
                ((C176048Jr) this.A00).A07 = true;
                return;
            case 4:
                ((C176048Jr) this.A00).A08 = true;
                return;
            default:
                ((MsgrCallControlsView) this.A00).A02 = true;
                return;
        }
    }
}
