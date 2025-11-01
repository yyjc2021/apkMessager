package p000X;

import android.animation.Animator;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class LJS extends FrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public Animator.AnimatorListener A03;
    public Animator.AnimatorListener A04;
    public GestureDetector.OnGestureListener A05;
    public GestureDetector A06;
    public Interpolator A07;
    public Interpolator A08;
    public InterfaceC50441OSu A09;
    public InterfaceC50442OSv A0A;
    public ViewTreeObserverOnGlobalLayoutListenerC36897Hf7 A0B;
    public AbstractC36771Hd1 A0C;
    public C36768Hcy A0D;
    public Integer A0E;
    public Runnable A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public static void A00(LJS ljs) {
        AccessibilityManager accessibilityManager;
        if (ljs.A00 == 0 || ljs.A0J) {
            return;
        }
        Runnable runnable = ljs.A0F;
        ljs.removeCallbacks(runnable);
        int recommendedTimeoutMillis = ljs.A00;
        if (Build.VERSION.SDK_INT >= 29 && (accessibilityManager = (AccessibilityManager) ljs.getContext().getSystemService("accessibility")) != null && accessibilityManager.isEnabled()) {
            recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(recommendedTimeoutMillis, 3);
        }
        ljs.postDelayed(runnable, recommendedTimeoutMillis);
    }

    private boolean A01() {
        if (!this.A0G) {
            if (getTranslationY() <= getHeight() / 2.0f) {
                A03(null, this.A02);
                return true;
            }
            A02(this.A01);
        }
        return true;
    }

    public void A02(int i) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        removeCallbacks(this.A0F);
        this.A0J = true;
        if (getContext() == null || !isAttachedToWindow()) {
            InterfaceC50441OSu interfaceC50441OSu = this.A09;
            if (interfaceC50441OSu != null) {
                interfaceC50441OSu.C18();
                return;
            }
            return;
        }
        clearAnimation();
        if (this.A0H) {
            clearAnimation();
            viewPropertyAnimatorAlpha = animate().setDuration(i).setInterpolator(this.A07).alpha(0.0f).scaleX(1.5f).scaleY(1.5f);
        } else {
            clearAnimation();
            boolean zEquals = this.A0E.equals(C0RG.A00);
            int height = getHeight();
            if (zEquals) {
                height = -height;
            }
            viewPropertyAnimatorAlpha = animate().setDuration(i).translationY(height).setInterpolator(this.A07).alpha(0.0f);
        }
        viewPropertyAnimatorAlpha.setListener(this.A03);
        ViewTreeObserverOnGlobalLayoutListenerC36897Hf7 viewTreeObserverOnGlobalLayoutListenerC36897Hf7 = this.A0B;
        if (viewTreeObserverOnGlobalLayoutListenerC36897Hf7 != null) {
            viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A03.clear();
            ViewTreeObserver viewTreeObserver = viewTreeObserverOnGlobalLayoutListenerC36897Hf7.A02.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC36897Hf7);
            }
            this.A0B = null;
        }
    }

    public void A03(Animator.AnimatorListener animatorListener, int i) {
        clearAnimation();
        animate().setDuration(i).translationY(0.0f).setInterpolator(this.A08).alpha(1.0f).setListener(animatorListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1065279139);
        super.onDetachedFromWindow();
        C36768Hcy c36768Hcy = this.A0D;
        if (c36768Hcy != null) {
            c36768Hcy.A03();
            this.A0D = null;
            this.A0C = null;
        }
        C0DX.A0C(1929518435, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            removeCallbacks(this.A0F);
        } else if (action == 1 || action == 3) {
            A00(this);
            A01();
        }
        return this.A06.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(-538809931);
        boolean zOnTouchEvent = this.A06.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        boolean zA01 = true;
        if (action == 0) {
            this.A0G = false;
            i = -1153010405;
        } else {
            if (action != 1 && action != 3) {
                boolean z = zOnTouchEvent || super.onTouchEvent(motionEvent);
                C0DX.A0B(-759278360, iA05);
                return z;
            }
            A00(this);
            zA01 = A01();
            i = -688547336;
        }
        C0DX.A0B(i, iA05);
        return zA01;
    }
}
