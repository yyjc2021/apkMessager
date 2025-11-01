package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class S0N extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f3290$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public S0N(View view, ViewPropertyAnimator viewPropertyAnimator, C44C c44c, C135816Yi c135816Yi, int i) {
        this.f3290$t = i;
        switch (i) {
            case 1:
                this.A03 = c135816Yi;
                this.A01 = c44c;
                this.A02 = view;
                this.A00 = viewPropertyAnimator;
                break;
            case 2:
                this.A00 = c135816Yi;
                this.A02 = c44c;
                this.A01 = viewPropertyAnimator;
                this.A03 = view;
                break;
            default:
                this.A00 = c135816Yi;
                this.A02 = c44c;
                this.A03 = view;
                this.A01 = viewPropertyAnimator;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f3290$t) {
            case 0:
            case 3:
                ((View) this.A03).setAlpha(1.0f);
                break;
            case 1:
                ((View) this.A02).setTranslationY(0.0f);
                break;
            case 2:
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C135816Yi c135816Yi;
        Object obj;
        C44C c44c;
        ArrayList arrayList;
        ArrayList arrayList2;
        C44C c44c2;
        switch (this.f3290$t) {
            case 0:
                AbstractC56224RyX.A1I(this.A01);
                C43621vt c43621vt = (C43621vt) this.A00;
                C44C c44c3 = (C44C) this.A02;
                c43621vt.A0O(c44c3);
                c43621vt.A00.remove(c44c3);
                if (!c43621vt.A0B()) {
                    c43621vt.A06();
                    break;
                }
                break;
            case 1:
                AbstractC56224RyX.A1I(this.A00);
                c135816Yi = (C135816Yi) this.A03;
                obj = this.A01;
                c44c = (C44C) obj;
                c135816Yi.A0O(c44c);
                arrayList = c135816Yi.A01;
                arrayList.remove(c44c);
                c135816Yi.A0V();
                break;
            case 2:
                AbstractC56224RyX.A1I(this.A01);
                ((View) this.A03).setAlpha(1.0f);
                c135816Yi = (C135816Yi) this.A00;
                c44c = (C44C) this.A02;
                c135816Yi.A0Q(c44c);
                arrayList = c135816Yi.A0B;
                arrayList.remove(c44c);
                c135816Yi.A0V();
                break;
            case 3:
                AbstractC56224RyX.A1I(this.A01);
                c135816Yi = (C135816Yi) this.A00;
                obj = this.A02;
                c44c = (C44C) obj;
                c135816Yi.A0O(c44c);
                arrayList = c135816Yi.A01;
                arrayList.remove(c44c);
                c135816Yi.A0V();
                break;
            case 4:
                AbstractC56224RyX.A1I(this.A02);
                AbstractC56224RyX.A1H(this.A03);
                c135816Yi = (C135816Yi) this.A00;
                C57266Sjz c57266Sjz = (C57266Sjz) this.A01;
                c135816Yi.A09(c57266Sjz.A05);
                arrayList2 = c135816Yi.A07;
                c44c2 = c57266Sjz.A05;
                arrayList2.remove(c44c2);
                c135816Yi.A0V();
                break;
            default:
                AbstractC56224RyX.A1I(this.A03);
                AbstractC56224RyX.A1H(this.A02);
                c135816Yi = (C135816Yi) this.A00;
                C57266Sjz c57266Sjz2 = (C57266Sjz) this.A01;
                c135816Yi.A09(c57266Sjz2.A04);
                arrayList2 = c135816Yi.A07;
                c44c2 = c57266Sjz2.A04;
                arrayList2.remove(c44c2);
                c135816Yi.A0V();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        C4Hv c4Hv;
        Object obj;
        switch (this.f3290$t) {
            case 0:
            case 3:
                c4Hv = (C4Hv) this.A00;
                obj = this.A02;
                break;
            case 1:
                c4Hv = (C4Hv) this.A03;
                obj = this.A01;
                break;
            case 2:
                ((C4Hv) this.A00).A0N((C44C) this.A02);
                return;
            default:
                return;
        }
        c4Hv.A0J((C44C) obj);
    }

    public S0N(View view, ViewPropertyAnimator viewPropertyAnimator, C135816Yi c135816Yi, C57266Sjz c57266Sjz, int i) {
        this.f3290$t = i;
        this.A00 = c135816Yi;
        this.A01 = c57266Sjz;
        if (4 - i != 0) {
            this.A03 = viewPropertyAnimator;
            this.A02 = view;
        } else {
            this.A02 = viewPropertyAnimator;
            this.A03 = view;
        }
    }

    public S0N(View view, ViewPropertyAnimator viewPropertyAnimator, C43621vt c43621vt, C44C c44c) {
        this.f3290$t = 0;
        this.A00 = c43621vt;
        this.A02 = c44c;
        this.A03 = view;
        this.A01 = viewPropertyAnimator;
    }
}
