package p000X;

import android.R;
import android.content.Context;
import android.graphics.Typeface;

/* renamed from: X.JdH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41167JdH {
    public static final int[] A00 = {R.attr.textSize, R.attr.textColor, R.attr.fontFamily};

    public static final Typeface A00(Context context, String str) {
        return C43911wQ.A00(context, null, C0RG.A00, "sans-serif-light".equals(str) ? C0RG.A00 : "sans-serif-medium".equals(str) ? C0RG.A0C : "sans-serif-bold".equals(str) ? C0RG.A0N : C0RG.A01);
    }
}
