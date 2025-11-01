package p000X;

import android.content.Context;
import android.util.TypedValue;
import com.facebook.orca.R;

/* renamed from: X.5wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125915wH {
    public final float A00;
    public final int A01;
    public final int A02;
    public final boolean A03;

    public C125915wH(Context context) {
        boolean z = false;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040345, typedValue, true) && typedValue.type == 18 && typedValue.data != 0) {
            z = true;
        }
        this.A03 = z;
        TypedValue typedValue2 = new TypedValue();
        this.A02 = context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040344, typedValue2, true) ? typedValue2.data : 0;
        TypedValue typedValue3 = new TypedValue();
        this.A01 = context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f04024f, typedValue3, true) ? typedValue3.data : 0;
        this.A00 = context.getResources().getDisplayMetrics().density;
    }
}
