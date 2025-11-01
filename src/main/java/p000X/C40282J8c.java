package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.J8c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40282J8c {
    public float A00;
    public View A01;
    public Float A02;
    public Float A03;
    public C0K4 A04;

    public final void A00(int i, int i2) {
        Float f = this.A02;
        if (f == null && this.A00 == 1.0f) {
            return;
        }
        float size = View.MeasureSpec.getSize(i);
        float size2 = View.MeasureSpec.getSize(i2);
        float fFloatValue = f == null ? size2 : size / f.floatValue();
        float f2 = this.A00;
        float f3 = fFloatValue * f2;
        float f4 = f2 * size;
        if (f3 > size2 || f4 > size) {
            return;
        }
        this.A01.measure(View.MeasureSpec.makeMeasureSpec((int) f4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec((int) f3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    public final void A01(int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.A02 == null) {
            if (this.A00 < 1.0f) {
                int i6 = (int) (i5 * 0.0336f);
                View view = this.A01;
                view.layout(i6, i6, view.getMeasuredWidth() + i6, AbstractC36435HSq.A0O(view, i6));
                return;
            }
            return;
        }
        int i7 = i4 - i2;
        View view2 = this.A01;
        int measuredHeight = view2.getMeasuredHeight();
        if (measuredHeight < i7) {
            Float f = this.A02;
            if (f == null) {
                throw AnonymousClass001.A0O();
            }
            float fFloatValue = f.floatValue();
            C0K4 c0k4 = this.A04;
            float f2 = i5;
            float f3 = (((CV5) c0k4.getValue()).A03 + ((CV5) c0k4.getValue()).A04) - ((CV5) c0k4.getValue()).A02;
            float f4 = ((i7 - (f2 / fFloatValue)) - f3) - (((CV5) c0k4.getValue()).A01 + ((CV5) c0k4.getValue()).A00);
            Float fValueOf = f4 >= 0.0f ? Float.valueOf(f3 + (f4 / 2.0f)) : null;
            this.A03 = fValueOf;
            if (fValueOf != null) {
                int i8 = this.A00 < 1.0f ? (int) (f2 * 0.0336f) : 0;
                int iFloatValue = ((int) fValueOf.floatValue()) + i8;
                view2.layout(i8, iFloatValue, view2.getMeasuredWidth() + i8, iFloatValue + measuredHeight);
            }
        }
    }
}
