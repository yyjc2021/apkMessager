package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* renamed from: X.4Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC89184Dw extends TextView {
    public static void A01(Context context, AttributeSet attributeSet, AbstractC89184Dw abstractC89184Dw) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1B);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            abstractC89184Dw.setContentDescription(context.getText(resourceId));
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId2 != 0) {
            abstractC89184Dw.setHint(context.getText(resourceId2));
        }
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId3 != 0) {
            abstractC89184Dw.setImeActionLabel(context.getText(resourceId3), abstractC89184Dw.getImeActionId());
        }
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId4 != 0) {
            abstractC89184Dw.setText(context.getText(resourceId4));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
