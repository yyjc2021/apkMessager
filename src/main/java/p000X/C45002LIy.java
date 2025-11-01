package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;
import com.facebook.browser.lite.views.BrowserLiteGestureDelegateView;
import com.facebook.browser.lite.views.BrowserLiteWrapperView;

/* renamed from: X.LIy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45002LIy extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ BrowserLiteGestureDelegateView A00;

    public C45002LIy(BrowserLiteGestureDelegateView browserLiteGestureDelegateView) {
        this.A00 = browserLiteGestureDelegateView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        LVK lvkBKL;
        BrowserLiteGestureDelegateView browserLiteGestureDelegateView = this.A00;
        BrowserLiteWrapperView browserLiteWrapperView = browserLiteGestureDelegateView.A04;
        if (browserLiteWrapperView == null) {
            return false;
        }
        if (browserLiteGestureDelegateView.A05 == C0RG.A0C && (lvkBKL = browserLiteWrapperView.A09.BKL()) != null) {
            M1G m1g = ((LVJ) lvkBKL).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            if (m1g.getScrollY() > 0) {
                return false;
            }
        }
        if (Math.abs(f2) < 3500.0f) {
            return false;
        }
        if (f2 <= 0.0f) {
            BrowserLiteWrapperView browserLiteWrapperView2 = browserLiteGestureDelegateView.A04;
            long y = (long) ((browserLiteWrapperView2.A00 - browserLiteWrapperView2.getY()) / (-f2));
            BrowserLiteWrapperView browserLiteWrapperView3 = browserLiteGestureDelegateView.A04;
            browserLiteWrapperView3.A02(null, new ODC(this, f, f2), browserLiteWrapperView3.A00, y);
        } else {
            if (browserLiteGestureDelegateView.A08) {
                return false;
            }
            browserLiteGestureDelegateView.A04.A01(5, null);
        }
        browserLiteGestureDelegateView.A07 = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[RETURN] */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int scrollY;
        float y;
        BrowserLiteErrorScreen browserLiteErrorScreen;
        BrowserLiteGestureDelegateView browserLiteGestureDelegateView = this.A00;
        BrowserLiteWrapperView browserLiteWrapperView = browserLiteGestureDelegateView.A04;
        if (browserLiteWrapperView != null) {
            LVK lvkBKL = browserLiteWrapperView.A09.BKL();
            if (lvkBKL != null) {
                M1G m1g = ((LVJ) lvkBKL).A02;
                scrollY = m1g != null ? m1g.getScrollY() : -1;
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            if (browserLiteGestureDelegateView.A05 == C0RG.A0C) {
                float y2 = browserLiteGestureDelegateView.A04.getY();
                BrowserLiteWrapperView browserLiteWrapperView2 = browserLiteGestureDelegateView.A04;
                if (y2 != browserLiteWrapperView2.A00) {
                    y = browserLiteGestureDelegateView.A04.getY() - (f2 * ((float) browserLiteGestureDelegateView.A00));
                    browserLiteGestureDelegateView.A04.A02(null, null, y, 0L);
                    browserLiteGestureDelegateView.A06 = true;
                    if (y <= browserLiteGestureDelegateView.A04.A00 + browserLiteGestureDelegateView.A02) {
                        return true;
                    }
                } else if (scrollY <= 0 || browserLiteGestureDelegateView.A06) {
                    LLK llk = (LLK) browserLiteWrapperView2.A07;
                    BrowserLiteErrorScreen browserLiteErrorScreen2 = llk.A0b;
                    if ((browserLiteErrorScreen2 == null || browserLiteErrorScreen2.getVisibility() != 0) && (((browserLiteErrorScreen = llk.A0c) == null || browserLiteErrorScreen.getVisibility() != 0) && browserLiteGestureDelegateView.A06)) {
                        if (f2 > 0.0f || scrollY > 0) {
                            float f3 = browserLiteGestureDelegateView.A01 + f2;
                            browserLiteGestureDelegateView.A01 = f3;
                            float f4 = f3 >= 0.0f ? f3 : 0.0f;
                            browserLiteGestureDelegateView.A01 = f4;
                            int i = (int) f4;
                            LVK lvkBKL2 = browserLiteGestureDelegateView.A04.A09.BKL();
                            if (lvkBKL2 != null) {
                                M1G m1g2 = ((LVJ) lvkBKL2).A02;
                                if (m1g2 != null) {
                                    m1g2.setScrollY(i);
                                }
                                AbstractC44810L6p.A14();
                                throw C0RU.createAndThrow();
                            }
                            browserLiteGestureDelegateView.A06 = true;
                            return false;
                        }
                    }
                    y = browserLiteGestureDelegateView.A04.getY() - (f2 * ((float) browserLiteGestureDelegateView.A00));
                    browserLiteGestureDelegateView.A04.A02(null, null, y, 0L);
                    browserLiteGestureDelegateView.A06 = true;
                    if (y <= browserLiteGestureDelegateView.A04.A00 + browserLiteGestureDelegateView.A02) {
                    }
                }
            }
        }
        return false;
    }
}
