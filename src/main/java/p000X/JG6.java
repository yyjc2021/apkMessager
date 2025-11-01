package p000X;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes8.dex */
public abstract class JG6 {
    public static final void A00(View view, int i) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C24750yX.A0G(view, 0);
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(i, AbstractC43441vY.A0n);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(3, "layout_width");
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(4, "layout_height");
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            marginLayoutParams.bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            marginLayoutParams.leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
            marginLayoutParams.rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
