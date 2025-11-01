package com.facebook.browser.lite.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import java.util.regex.Pattern;
import p000X.AbstractC48728NNx;
import p000X.C0DX;
import p000X.C0RG;
import p000X.LLK;

/* loaded from: classes9.dex */
public class BrowserLiteGestureDelegateView extends LinearLayout {
    public double A00;
    public float A01;
    public int A02;
    public GestureDetector A03;
    public BrowserLiteWrapperView A04;
    public Integer A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public BrowserLiteGestureDelegateView(Context context) {
        super(context);
    }

    private boolean A00() {
        BrowserLiteWrapperView browserLiteWrapperView = this.A04;
        if (browserLiteWrapperView != null) {
            this.A01 = 0.0f;
            this.A06 = false;
            if (!this.A07) {
                float f = -browserLiteWrapperView.getY();
                BrowserLiteWrapperView browserLiteWrapperView2 = this.A04;
                if (f < browserLiteWrapperView2.A03 * 0.34f) {
                    browserLiteWrapperView2.A01(6, null);
                    return true;
                }
                browserLiteWrapperView2.A02(new DecelerateInterpolator(1.5f), null, browserLiteWrapperView2.A00, 300L);
                return true;
            }
            this.A07 = false;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer num;
        BrowserLiteWrapperView browserLiteWrapperView = this.A04;
        if (browserLiteWrapperView == null || !this.A09 || browserLiteWrapperView.A0B) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            BrowserLiteWrapperView browserLiteWrapperView2 = this.A04;
            if (browserLiteWrapperView2.A0B) {
                return false;
            }
            View view = ((LLK) browserLiteWrapperView2.A07).A0B;
            if (view == null) {
                num = C0RG.A0N;
            } else {
                Pattern pattern = AbstractC48728NNx.A01;
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                num = ((float) iArr[1]) > motionEvent.getRawY() ? C0RG.A00 : motionEvent.getRawY() > ((float) (iArr[1] + this.A04.A08.ArS())) ? C0RG.A0C : C0RG.A01;
            }
            this.A05 = num;
            BrowserLiteWrapperView browserLiteWrapperView3 = this.A04;
            if (!browserLiteWrapperView3.A0B) {
                ObjectAnimator objectAnimator = browserLiteWrapperView3.A04;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ViewPropertyAnimator viewPropertyAnimator = browserLiteWrapperView3.A06;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
            }
        } else if (action == 1 || action == 3) {
            A00();
        }
        return this.A03.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        BrowserLiteWrapperView browserLiteWrapperView;
        int iA05 = C0DX.A05(-1134559594);
        if (!this.A09 || (browserLiteWrapperView = this.A04) == null || browserLiteWrapperView.A0B) {
            i = -1461012081;
        } else {
            boolean zOnTouchEvent = this.A03.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                C0DX.A0B(-1808168411, iA05);
                return true;
            }
            if (action == 1 || action == 3) {
                zA00 = A00();
                i = 332757770;
            } else {
                zA00 = zOnTouchEvent || super.onTouchEvent(motionEvent);
                i = 1411668866;
            }
        }
        C0DX.A0B(i, iA05);
        return zA00;
    }

    public BrowserLiteGestureDelegateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
