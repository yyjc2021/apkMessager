package p000X;

import android.view.View;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.1x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC44311x6 {
    public static final int A00 = View.MeasureSpec.makeMeasureSpec(0, 0);

    public static final String A00(int i) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        return C18N.A0x(Locale.US, "[%d, %s]", Arrays.copyOf(new Object[]{Integer.valueOf(size), mode == Integer.MIN_VALUE ? "AT_MOST" : mode == 1073741824 ? "EXACTLY" : mode == A00 ? "UNSPECIFIED" : "INVALID"}, 2));
    }
}
