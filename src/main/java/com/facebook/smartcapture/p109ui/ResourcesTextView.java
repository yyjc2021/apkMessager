package com.facebook.smartcapture.p109ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class ResourcesTextView extends TextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourcesTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A24);
        AbstractC36439HSu.A0v(context, typedArrayA0H, this, 3);
        AbstractC36439HSu.A0y(context, typedArrayA0H, this, 1);
        AbstractC36439HSu.A0x(context, typedArrayA0H, this, 2);
        AbstractC36439HSu.A0w(context, typedArrayA0H, this);
        typedArrayA0H.recycle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourcesTextView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourcesTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourcesTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(context, attributeSet);
    }
}
