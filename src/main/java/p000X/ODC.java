package p000X;

import com.facebook.browser.lite.views.BrowserLiteWrapperView;

/* loaded from: classes9.dex */
public final class ODC implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteGestureDelegateView$BrowserLiteGestureDetector$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ C45002LIy A02;

    public ODC(C45002LIy c45002LIy, float f, float f2) {
        this.A02 = c45002LIy;
        this.A00 = f;
        this.A01 = f2;
    }

    @Override // java.lang.Runnable
    public void run() {
        BrowserLiteWrapperView browserLiteWrapperView = this.A02.A00.A04;
        int i = (int) this.A00;
        int i2 = (int) (-this.A01);
        LVK lvkBKL = browserLiteWrapperView.A09.BKL();
        if (lvkBKL != null) {
            M1G m1g = ((LVJ) lvkBKL).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.flingScroll(i, i2);
        }
    }
}
