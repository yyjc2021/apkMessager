package com.facebook.messaging.widget.toolbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.ImageButton;
import androidx.appcompat.widget.Toolbar;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class ThemeCompatToolbar extends Toolbar {
    public ThemeCompatToolbar(Context context, AttributeSet attributeSet, int i) {
        C24750yX.A0G(context, 1);
        if (attributeSet != null) {
            TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A2S, i, 0);
            int resourceId = typedArrayA0I.getResourceId(0, 0);
            typedArrayA0I.recycle();
            if (resourceId != 0) {
                context = new ContextThemeWrapper(context, resourceId);
            }
        }
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1B);
        String strA01 = AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 3);
        if (!TextUtils.isEmpty(strA01)) {
            A0H();
        }
        ImageButton imageButton = this.A09;
        if (imageButton != null) {
            imageButton.setContentDescription(strA01);
        }
        A0Q(AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 2));
        A0R(AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 1));
        A0S(AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeCompatToolbar(Context context) {
        super(context, null);
        C24750yX.A0G(context, 1);
    }

    public ThemeCompatToolbar(Context context, AttributeSet attributeSet) {
        C24750yX.A0G(context, 1);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2S, 0, 0);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (resourceId != 0) {
                context = new ContextThemeWrapper(context, resourceId);
            }
        }
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
