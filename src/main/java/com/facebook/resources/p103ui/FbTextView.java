package com.facebook.resources.p103ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import p000X.AbstractC89184Dw;
import p000X.C0DX;
import p000X.InterfaceC89924Hk;

/* loaded from: classes8.dex */
public class FbTextView extends AbstractC89184Dw implements InterfaceC89924Hk {
    public boolean A00;

    public FbTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC89184Dw.A01(context, attributeSet, this);
        this.A00 = false;
    }

    private void A02(boolean z) {
        for (Drawable drawable : getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setVisible(z, false);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(115317600);
        super.onAttachedToWindow();
        this.A00 = true;
        A02(getVisibility() == 0);
        C0DX.A0C(-2049096741, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(696275721);
        super.onDetachedFromWindow();
        this.A00 = false;
        A02(false);
        C0DX.A0C(-400404299, iA06);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        boolean z = false;
        A02(false);
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        if (this.A00 && getVisibility() == 0) {
            z = true;
        }
        A02(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        boolean z = false;
        A02(false);
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        if (this.A00 && getVisibility() == 0) {
            z = true;
        }
        A02(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        if (this.A00) {
            z = getVisibility() == 0;
        }
        A02(z);
    }

    public FbTextView(Context context) {
        super(context);
        this.A00 = false;
    }

    public FbTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AbstractC89184Dw.A01(context, attributeSet, this);
        this.A00 = false;
    }

    public FbTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC89184Dw.A01(context, attributeSet, this);
        this.A00 = false;
    }
}
