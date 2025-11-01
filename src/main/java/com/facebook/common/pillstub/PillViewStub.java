package com.facebook.common.pillstub;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import p000X.AbstractC43441vY;
import p000X.C272118f;
import p000X.C865641e;
import p000X.InterfaceC88614Az;

/* loaded from: classes4.dex */
public class PillViewStub extends View {
    public static final C865641e A01 = C865641e.A03(40.0d, 7.0d);
    public InterfaceC88614Az A00;

    public PillViewStub(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        A00(attributeSet, i, i2);
    }

    private void A00(AttributeSet attributeSet, int i, int i2) {
        this.A00 = (InterfaceC88614Az) C272118f.A01(147528);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC43441vY.A1u, i, i2);
            typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        setTag(R.id._name_removed__res_0x7f0b08ba, true);
    }

    public PillViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(attributeSet, i, 0);
    }

    public PillViewStub(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        A00(attributeSet, 0, 0);
    }
}
