package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.99z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1932799z extends ViewGroup {
    public View A00;
    public View A01;
    public View A02;

    public final void A00(boolean z) {
        if (AbstractC93744aC.A1X(this.A01, this.A02) != z) {
            removeAllViews();
            View view = z ? this.A00 : this.A01;
            if (view != null) {
                this.A02 = view;
                addView(view, new ViewGroup.LayoutParams(-2, -2));
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append('m');
                sbA0k.append(z ? "Fallback" : AbstractC22351AkC.A00(44));
                throw AnonymousClass001.A0Q("View must be non-null prior to being shown", sbA0k);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.A02;
        if (view == null) {
            throw AnonymousClass001.A0P("mVisibleView must be non-null prior to layout");
        }
        view.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view = this.A02;
        if (view == null) {
            throw AnonymousClass001.A0P("mVisibleView must be non-null prior to measurement");
        }
        view.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }
}
