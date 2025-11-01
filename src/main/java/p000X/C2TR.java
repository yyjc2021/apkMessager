package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.2TR, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2TR {
    public static final int A00(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int i3 = Integer.MIN_VALUE;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return AbstractC44311x6.A00;
            }
            i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            if (mode != 1073741824) {
                throw C18O.A0V("Invalid spec mode: ", mode);
            }
        }
        int iMax = Math.max(0, size - i2);
        int i4 = AbstractC44311x6.A00;
        return View.MeasureSpec.makeMeasureSpec(iMax, i3);
    }
}
