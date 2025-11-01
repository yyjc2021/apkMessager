package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.rtc.incall.impl.expression.sidebar.SidebarButton;
import com.facebook.smartcapture.p109ui.view.ArrowHintView;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class S2M extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f3312$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public S2M(View view, View view2, SidebarButton sidebarButton, TFE tfe, int i) {
        this.f3312$t = i;
        this.A02 = sidebarButton;
        if (3 - i != 0) {
            this.A01 = view;
            this.A00 = view2;
        } else {
            this.A00 = view;
            this.A01 = view2;
        }
        this.A03 = tfe;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
        AnimatorSet animatorSet;
        C43621vt c43621vt;
        ArrayList arrayList;
        C44C c44c;
        switch (this.f3312$t) {
            case 0:
                AbstractC56224RyX.A1I(this.A02);
                AbstractC56224RyX.A1H(this.A03);
                c43621vt = (C43621vt) this.A00;
                C57263Sjv c57263Sjv = (C57263Sjv) this.A01;
                c43621vt.A09(c57263Sjv.A05);
                arrayList = c43621vt.A02;
                c44c = c57263Sjv.A05;
                arrayList.remove(c44c);
                if (c43621vt.A0B()) {
                    c43621vt.A06();
                    break;
                }
                break;
            case 1:
                AbstractC56224RyX.A1I(this.A03);
                AbstractC56224RyX.A1H(this.A02);
                c43621vt = (C43621vt) this.A00;
                C57263Sjv c57263Sjv2 = (C57263Sjv) this.A01;
                c43621vt.A09(c57263Sjv2.A04);
                arrayList = c43621vt.A02;
                c44c = c57263Sjv2.A04;
                arrayList.remove(c44c);
                if (c43621vt.A0B()) {
                }
                break;
            case 2:
                ((ViewGroup) this.A02).removeView((View) this.A01);
                if (!((C23087Awt) ((MsgrQuicksnapComposerFragment) this.A03).A0O.getValue()).A07) {
                    ((View) this.A00).setVisibility(0);
                }
                View view = (View) this.A00;
                view.setScaleX(0.75f);
                view.setScaleY(0.75f);
                view.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay(100L).setDuration(250L).start();
                break;
            case 3:
                animatorSet = new AnimatorSet();
                animatorSet.play(((TFE) this.A03).A03);
                C0ID.A00(animatorSet);
                break;
            case 4:
                animatorSet = new AnimatorSet();
                TFE tfe = (TFE) this.A03;
                animatorSet.playTogether(tfe.A01, tfe.A02);
                C0ID.A00(animatorSet);
                break;
            default:
                C39024Iew c39024Iew = (C39024Iew) this.A03;
                EnumC39886IwV enumC39886IwV = (EnumC39886IwV) this.A02;
                C39024Iew.A01(enumC39886IwV, c39024Iew);
                ((ArrowHintView) this.A00).A01(enumC39886IwV);
                ((Runnable) this.A01).run();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i;
        Object obj;
        switch (this.f3312$t) {
            case 0:
            case 1:
                return;
            case 2:
                C24750yX.A0G(animator, 0);
                super.onAnimationStart(animator);
                ((View) this.A00).setVisibility(4);
                return;
            case 3:
                ((View) this.A02).setVisibility(4);
                i = 0;
                ((View) this.A00).setVisibility(0);
                obj = this.A01;
                break;
            case 4:
                ((View) this.A02).setVisibility(4);
                i = 0;
                ((View) this.A01).setVisibility(0);
                obj = this.A00;
                break;
            default:
                super.onAnimationStart(animator);
                return;
        }
        ((View) obj).setVisibility(i);
    }

    public S2M(View view, ViewPropertyAnimator viewPropertyAnimator, C57263Sjv c57263Sjv, C43621vt c43621vt, int i) {
        this.f3312$t = i;
        this.A00 = c43621vt;
        this.A01 = c57263Sjv;
        if (i != 0) {
            this.A03 = viewPropertyAnimator;
            this.A02 = view;
        } else {
            this.A02 = viewPropertyAnimator;
            this.A03 = view;
        }
    }

    public S2M(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3312$t = i;
        this.A00 = obj2;
        this.A02 = obj;
        this.A01 = obj4;
        this.A03 = obj3;
    }
}
