package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.AutoCompleteTextView;

/* renamed from: X.HmG */
/* loaded from: classes8.dex */
public abstract class AbstractC37275HmG extends AutoCompleteTextView {
    public static void A00(Context context, AttributeSet attributeSet, AbstractC37275HmG abstractC37275HmG) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A19);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId != 0) {
            abstractC37275HmG.setCompletionHint(context.getText(resourceId));
        }
        AbstractC36439HSu.A0v(context, typedArrayObtainStyledAttributes, abstractC37275HmG, 4);
        AbstractC36439HSu.A0y(context, typedArrayObtainStyledAttributes, abstractC37275HmG, 1);
        AbstractC36439HSu.A0x(context, typedArrayObtainStyledAttributes, abstractC37275HmG, 3);
        AbstractC36439HSu.A0w(context, typedArrayObtainStyledAttributes, abstractC37275HmG);
        typedArrayObtainStyledAttributes.recycle();
    }
}
