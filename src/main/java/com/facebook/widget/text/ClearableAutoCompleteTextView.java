package com.facebook.widget.text;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36440HSv;
import p000X.AbstractC43441vY;
import p000X.AbstractC49292Ff;
import p000X.C0DX;
import p000X.C41601rw;
import p000X.C45801zo;
import p000X.C45811zp;
import p000X.InterfaceC44625Kzj;

/* loaded from: classes8.dex */
public class ClearableAutoCompleteTextView extends FbAutoCompleteTextView {
    public Drawable A00;
    public InterfaceC44625Kzj A01;

    public ClearableAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = InterfaceC44625Kzj.A00;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A09, i, 0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        Integer numA0b = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 2) {
                this.A00 = typedArrayObtainStyledAttributes.getDrawable(index);
            } else if (index == 3) {
                numA0b = AbstractC36440HSv.A0b(typedArrayObtainStyledAttributes, index, 0);
            }
        }
        if (this.A00 == null) {
            Drawable drawable = context.getDrawable(C01903.fb_ic_cross_16);
            this.A00 = drawable;
            int iA02 = C41601rw.A02.A02(context);
            C45811zp c45811zp = C45801zo.A03;
            drawable.setColorFilter(C45811zp.A00(iA02));
            if (numA0b != null) {
                int iIntValue = numA0b.intValue();
                Drawable drawable2 = this.A00;
                if (drawable2 != null) {
                    drawable2.setTint(iIntValue);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Drawable drawable;
        super.onTextChanged(charSequence, i, i2, i3);
        Drawable drawable2 = this.A00;
        if (drawable2 != null) {
            Drawable drawable3 = AbstractC29281Ij.A0A(charSequence) ? null : drawable2;
            boolean zA00 = AbstractC49292Ff.A00(getContext());
            Drawable[] compoundDrawables = getCompoundDrawables();
            if (zA00) {
                drawable = drawable3;
                drawable3 = compoundDrawables[2];
            } else {
                drawable = compoundDrawables[0];
            }
            setCompoundDrawablesWithIntrinsicBounds(drawable, compoundDrawables[1], drawable3, compoundDrawables[3]);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1210508626);
        if (motionEvent.getAction() == 1) {
            Context context = getContext();
            boolean zA00 = AbstractC49292Ff.A00(context);
            float x = motionEvent.getX();
            if (zA00 ? x < getCompoundPaddingLeft() : x > getWidth() - getCompoundPaddingRight()) {
                Drawable drawable = getCompoundDrawables()[AbstractC49292Ff.A00(context) ? (char) 0 : (char) 2];
                Drawable drawable2 = this.A00;
                if (drawable2 != null && drawable2 == drawable) {
                    setText("");
                }
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(242983379, iA05);
        return zOnTouchEvent;
    }

    public ClearableAutoCompleteTextView(Context context) {
        this(context, null);
    }

    public ClearableAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }
}
