package p000X;

import android.text.Layout;

/* loaded from: classes8.dex */
public abstract class JCA {
    public static int A00(Layout layout) {
        if (layout == null) {
            return 0;
        }
        int lineCount = layout.getLineCount();
        int iMax = 0;
        for (int i = 0; i < lineCount; i++) {
            iMax = Math.max(iMax, (int) layout.getLineRight(i));
        }
        return iMax;
    }
}
