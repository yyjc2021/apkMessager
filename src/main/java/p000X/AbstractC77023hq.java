package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.3hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC77023hq {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A00(Drawable drawable, Drawable drawable2) {
        if (drawable == 0) {
            return drawable2 == 0;
        }
        if (drawable2 != 0) {
            return ((drawable instanceof C4E4) && (drawable2 instanceof C4E4)) ? ((C4E4) drawable).BX4((C4E4) drawable2) : drawable.equals(drawable2);
        }
        return false;
    }
}
