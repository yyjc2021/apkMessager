package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.JsX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41962JsX {
    public final C0M4 A00 = ECG.A0B();

    public static int A00(Context context) {
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040424, typedValueA0g, true);
        return typedValueA0g.data;
    }

    public static void A01(View view) throws Resources.NotFoundException {
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(2132344832);
        Context context = view.getContext();
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407b8, typedValueA0g, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValueA0g.data, new int[]{R.attr._name_removed__res_0x7f0407b8});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        int i = dimensionPixelOffset + dimensionPixelSize;
        view.setPadding(i, view.getPaddingTop(), i, view.getPaddingBottom());
    }

    public static void A02(View view) throws Resources.NotFoundException {
        Context context = view.getContext();
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407b8, typedValueA0g, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedValueA0g.data, new int[]{R.attr._name_removed__res_0x7f0407b8});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        view.setPadding(dimensionPixelSize, view.getPaddingTop(), dimensionPixelSize, view.getPaddingBottom());
    }

    public void A03(View view) {
        C18N.A14(this.A00).execute(new KV3(view, this));
    }
}
