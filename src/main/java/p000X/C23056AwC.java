package p000X;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.AwC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23056AwC extends FrameLayout {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public ComponentTree A07;
    public LithoView A08;
    public C27506CwL A09;
    public Integer A0A;
    public Integer A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public float A0F;
    public ObjectAnimator A0G;

    public static final void A00(C23056AwC c23056AwC) {
        ComponentTree componentTree = c23056AwC.A07;
        LithoView lithoView = c23056AwC.A08;
        if (lithoView.A00 == componentTree || componentTree == null) {
            return;
        }
        C44301x5 c44301x5 = new C44301x5();
        componentTree.A0Q(c44301x5, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        c23056AwC.A03 = c44301x5.A01;
        c23056AwC.A02 = c44301x5.A00;
        lithoView.A12(componentTree);
        int i = -c23056AwC.A05;
        c23056AwC.A04 = i;
        lithoView.setTranslationX(i);
    }

    public static final void A01(C23056AwC c23056AwC) {
        Integer num;
        Integer num2;
        Integer num3;
        C27506CwL c27506CwL = c23056AwC.A09;
        if (c27506CwL != null) {
            for (C23056AwC c23056AwC2 : c27506CwL.A01) {
                if (!C24750yX.areEqual(c23056AwC2, c23056AwC) && (num = c23056AwC2.A0A) != (num2 = C0RG.A0Y) && num != (num3 = C0RG.A0j)) {
                    int i = -c23056AwC2.A05;
                    c23056AwC2.A04 = i;
                    A03(c23056AwC2, num3, num2, i, true);
                }
            }
            c27506CwL.A00 = c23056AwC;
        }
    }

    public static final void A02(C23056AwC c23056AwC) {
        ObjectAnimator objectAnimator = c23056AwC.A0G;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = c23056AwC.A0G;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            c23056AwC.A0G = null;
        }
        c23056AwC.A04 = 0;
        c23056AwC.A08.setTranslationX(0.0f);
        c23056AwC.A0A = C0RG.A0Y;
    }

    public static final void A03(C23056AwC c23056AwC, Integer num, Integer num2, float f, boolean z) {
        int i;
        if (!c23056AwC.A0D && c23056AwC.A0B == C0RG.A00) {
            if (c23056AwC.getLayoutDirection() == 1) {
                i = c23056AwC.A04;
                f = Math.max(f, i);
            }
            f = Math.min(f, c23056AwC.A04);
        } else if (!c23056AwC.A0E && c23056AwC.A0B == C0RG.A01) {
            if (c23056AwC.getLayoutDirection() != 1) {
                i = c23056AwC.A04 - c23056AwC.A06;
                f = Math.max(f, i);
            }
            f = Math.min(f, c23056AwC.A04);
        }
        LithoView lithoView = c23056AwC.A08;
        if (lithoView.getX() != f) {
            if (!z) {
                c23056AwC.A0A = num2;
                lithoView.setTranslationX(f);
                return;
            }
            c23056AwC.A0A = num;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lithoView, "translationX", f);
            objectAnimatorOfFloat.addListener(new C23008AvM(num2, c23056AwC, 2));
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            C0ID.A00(objectAnimatorOfFloat);
            c23056AwC.A0G = objectAnimatorOfFloat;
        }
    }

    private final boolean A04(float f) {
        if (!AbstractC93754aD.A1R(getLayoutDirection())) {
            if (f < 0.0f && (this.A06 > 0 || this.A08.getTranslationX() > this.A04)) {
                return true;
            }
            if (f >= 0.0f) {
                return this.A05 > 0 || this.A08.getTranslationX() < ((float) this.A04);
            }
            return false;
        }
        if (f <= 0.0f || (this.A06 <= 0 && this.A08.getTranslationX() >= this.A04)) {
            return f <= 0.0f && this.A08.getTranslationX() > ((float) this.A04);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        C24750yX.A0G(motionEvent, 0);
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float f = rawX - this.A0F;
                if (Math.abs(f) > this.A01) {
                    z = true;
                    if (!A04(f)) {
                    }
                }
            }
            this.A00 = rawX;
            return z;
        }
        this.A0F = rawX;
        z = false;
        this.A00 = rawX;
        return z;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.A08.measure(View.MeasureSpec.makeMeasureSpec(this.A03, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(this.A02, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(359162967);
        C24750yX.A0G(motionEvent, 0);
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 1) {
            float f = this.A04;
            LithoView lithoView = this.A08;
            if (AbstractC165607oQ.A01(lithoView.getTranslationX(), this.A04) > 100.0f) {
                Integer num = this.A0B;
                Integer num2 = C0RG.A00;
                if (num != num2 || lithoView.getTranslationX() <= this.A04 + 100) {
                    if (this.A0B == C0RG.A01 && lithoView.getTranslationX() < this.A04 - 100) {
                        A00(this);
                        A03(this, C0RG.A0N, C0RG.A0C, this.A04 - this.A06, true);
                    }
                    A03(this, null, null, f, true);
                    this.A0B = C0RG.A0C;
                    requestDisallowInterceptTouchEvent(false);
                    z = false;
                } else {
                    A03(this, C0RG.A01, num2, getLayoutDirection() == 1 ? this.A04 + this.A06 : 0.0f, true);
                }
                A01(this);
                this.A0B = C0RG.A0C;
                requestDisallowInterceptTouchEvent(false);
                z = false;
            } else {
                A03(this, null, null, f, true);
                this.A0B = C0RG.A0C;
                requestDisallowInterceptTouchEvent(false);
                z = false;
            }
        } else if (action != 2) {
            if (action == 3) {
            }
            z = false;
        } else {
            requestDisallowInterceptTouchEvent(true);
            float f2 = rawX - this.A00;
            if (A04(f2)) {
                A00(this);
                this.A0B = f2 > 0.0f ? C0RG.A00 : C0RG.A01;
                A03(this, null, null, this.A08.getTranslationX() + f2, false);
            }
        }
        this.A00 = rawX;
        C0DX.A0B(-1455410779, iA05);
        return z;
    }
}
