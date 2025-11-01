package p000X;

import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* renamed from: X.Iou */
/* loaded from: classes8.dex */
public class C39430Iou extends AbstractC39432Iow {
    public Paint A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final JX6 A04;
    public final Integer A05;
    public final int A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39430Iou(DisplayMetrics displayMetrics, JX6 jx6, Integer num, int i, int i2) {
        super(displayMetrics, i);
        C24750yX.A0G(num, 1);
        this.A05 = num;
        this.A03 = i;
        this.A04 = jx6;
        this.A06 = C09670Ly.A01(TypedValue.applyDimension(1, 1.0f, displayMetrics));
        super.A01 = i2;
        super.A01 = i2;
        float fApplyDimension = TypedValue.applyDimension(2, 2.0f, displayMetrics);
        this.A01 = fApplyDimension;
        float fApplyDimension2 = TypedValue.applyDimension(2, 8.0f, displayMetrics);
        this.A02 = fApplyDimension2;
        float f = super.A00;
        float f2 = fApplyDimension + fApplyDimension2;
        super.A00 = f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x005a  */
    @Override // p000X.AbstractC42158Jyd, android.text.style.LeadingMarginSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getLeadingMargin(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        float f2;
        JX6 jx6 = this.A04;
        if (jx6 == null) {
            return super.getLeadingMargin(z);
        }
        int i6 = this.A03;
        if (z) {
            int iA00 = jx6.A00(i6) + jx6.A03;
            if (i6 != 0) {
                if (i6 == 1) {
                    f2 = 0.7f;
                } else if (i6 != 2) {
                    i5 = 0;
                } else {
                    f2 = 0.715f;
                }
                i5 = (int) (jx6.A00 * f2);
            } else {
                i5 = jx6.A01;
            }
            i3 = iA00 + i5;
            i4 = this.A06;
        } else {
            int iA002 = jx6.A00(i6);
            if (i6 == 0) {
                i = jx6.A03;
            } else if (i6 == 1) {
                i = jx6.A04;
            } else if (i6 != 2) {
                i3 = 0;
                if (i6 != 0) {
                    if (i6 == 1) {
                        f = 0.7f;
                    } else if (i6 != 2) {
                        i4 = 0;
                    } else {
                        f = 0.715f;
                    }
                    i4 = (int) (jx6.A00 * f);
                } else {
                    i4 = jx6.A01;
                }
            } else {
                i2 = jx6.A06;
                i3 = i2 + iA002;
                if (i6 != 0) {
                }
            }
            i2 = i * 2;
            i3 = i2 + iA002;
            if (i6 != 0) {
            }
        }
        return i3 + i4;
    }
}
