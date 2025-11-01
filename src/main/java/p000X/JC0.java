package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.media.attachment.Kaleidoscope;

/* loaded from: classes8.dex */
public abstract class JC0 {
    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(ViewGroup.LayoutParams layoutParams, JPX jpx, float f, int i, int i2) {
        boolean z;
        if (f <= 0.0f || layoutParams == null) {
            return;
        }
        int i3 = layoutParams.height;
        if (i3 != 0) {
            z = i3 == -2;
        }
        if (z) {
            jpx.A00 = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(jpx.A01) - i) / f) + i2), jpx.A00), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            return;
        }
        int i4 = layoutParams.width;
        if (i4 == 0 || i4 == -2) {
            jpx.A01 = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(jpx.A00) - i2) * f) + i), jpx.A01), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        }
    }
}
