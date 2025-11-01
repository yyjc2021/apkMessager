package com.facebook.widget.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.facebook.resources.p103ui.FbButton;
import p000X.AbstractC43441vY;
import p000X.AbstractC84683wh;
import p000X.AbstractC84693wi;
import p000X.C0RG;
import p000X.C42157Jyc;
import p000X.C43911wQ;

/* loaded from: classes8.dex */
public class BetterButton extends FbButton {
    public BetterButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A08);
        int i = typedArrayObtainStyledAttributes.getInt(1, -1);
        int i2 = typedArrayObtainStyledAttributes.getInt(2, -1);
        C43911wQ.A02(getTypeface(), this, i == -1 ? C0RG.A01 : AbstractC84683wh.A00[i], i2 == -1 ? C0RG.A0Y : AbstractC84693wi.A00[i2]);
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            setTransformationMethod(new C42157Jyc(context.getResources()));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public BetterButton(Context context) {
        this(context, null);
    }

    public BetterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context, attributeSet);
    }
}
