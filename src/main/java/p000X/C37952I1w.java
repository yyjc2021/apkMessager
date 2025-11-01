package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* renamed from: X.I1w, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37952I1w extends AbstractC40272J7r {
    public final int A00;
    public final int A01;
    public final Drawable A02;

    public C37952I1w(Drawable drawable, boolean z) {
        this.A02 = drawable;
        int intrinsicHeight = -1;
        this.A01 = (z || (drawable instanceof NinePatchDrawable)) ? -1 : drawable.getIntrinsicWidth();
        if (!z && !(drawable instanceof NinePatchDrawable)) {
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        this.A00 = intrinsicHeight;
    }
}
