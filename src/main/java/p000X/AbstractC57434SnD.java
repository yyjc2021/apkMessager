package p000X;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: X.SnD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57434SnD {
    public static int A00(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }
}
