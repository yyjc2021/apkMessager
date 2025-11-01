package p000X;

import android.content.Context;
import android.util.DisplayMetrics;

/* renamed from: X.Ouu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51530Ouu extends C4O8 {
    public C51530Ouu(Context context) {
        super(context);
    }

    @Override // p000X.C4O8
    public float A06(DisplayMetrics displayMetrics) {
        C24750yX.A0G(displayMetrics, 0);
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // p000X.C4O8
    public int A0A(int i, int i2, int i3, int i4, int i5) {
        return (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2));
    }
}
