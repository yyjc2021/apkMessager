package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes11.dex */
public final class TY2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: $t */
    public final int f3344$t;
    public final Object A00;

    public TY2(Object obj, int i) {
        this.f3344$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view;
        if (this.f3344$t != 0) {
            SKM skm = (SKM) this.A00;
            skm.A07.getViewTreeObserver().removeOnPreDrawListener(this);
            skm.A00 = skm.A07.getMeasuredHeight();
            return true;
        }
        C56364S3i c56364S3i = (C56364S3i) this.A00;
        c56364S3i.postInvalidateOnAnimation();
        ViewGroup viewGroup = c56364S3i.A04;
        if (viewGroup == null || (view = c56364S3i.A02) == null) {
            return true;
        }
        viewGroup.endViewTransition(view);
        c56364S3i.A04.postInvalidateOnAnimation();
        c56364S3i.A04 = null;
        c56364S3i.A02 = null;
        return true;
    }
}
