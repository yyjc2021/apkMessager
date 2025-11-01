package com.facebook.zero.cms;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AbstractC93754aD;
import p000X.C272118f;

/* loaded from: classes8.dex */
public class ZeroCmsTextView extends FbTextView {
    public String A00;
    public final ZeroCmsUtil A01;

    public ZeroCmsTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = (ZeroCmsUtil) C272118f.A01(49602);
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2g);
        this.A00 = AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 1);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        String str = resourceId != 0 ? (String) context.getText(resourceId) : null;
        if (this.A00 != null) {
            String strA04 = this.A01.A04(AbstractC93754aD.A0N(context), this.A00, str);
            setText(strA04);
            setContentDescription(strA04);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public ZeroCmsTextView(Context context) {
        super(context);
        this.A01 = (ZeroCmsUtil) C272118f.A01(49602);
        A00(context, null);
    }

    public ZeroCmsTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = (ZeroCmsUtil) C272118f.A01(49602);
        A00(context, attributeSet);
    }
}
