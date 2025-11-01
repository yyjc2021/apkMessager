package p000X;

import android.content.Context;
import android.util.TypedValue;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public abstract class JCC {
    @NeverInline
    public static final int A00(Context context, float f) {
        C24750yX.A0G(context, 0);
        return Math.round(TypedValue.applyDimension(1, f, C18O.A08(context)));
    }
}
