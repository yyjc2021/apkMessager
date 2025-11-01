package p000X;

import android.graphics.Canvas;

/* loaded from: classes8.dex */
public abstract class JBH {
    public static final void A00(Canvas canvas, boolean z) {
        if (z) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
