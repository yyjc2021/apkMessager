package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC22355AkG;
import p000X.C0DX;
import p000X.C5Z3;
import p000X.ECF;
import p000X.InterfaceC44152Krw;

/* loaded from: classes8.dex */
public class SnackbarContentLayout extends LinearLayout implements InterfaceC44152Krw {
    public Button A00;
    public TextView A01;
    public int A02;
    public int A03;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5Z3.A0L);
        this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private boolean A00(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.A01.getPaddingTop() == i2 && this.A01.getPaddingBottom() == i3) {
            return z;
        }
        TextView textView = this.A01;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i2, textView.getPaddingEnd(), i3);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i2, textView.getPaddingRight(), i3);
        return true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(146968401);
        super.onFinishInflate();
        this.A01 = ECF.A0D(this, R.id._name_removed__res_0x7f0b14b8);
        this.A00 = (Button) findViewById(R.id._name_removed__res_0x7f0b14b6);
        C0DX.A0C(-674656186, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        boolean zA00;
        super.onMeasure(i, i2);
        int i3 = this.A03;
        if (i3 > 0 && getMeasuredWidth() > i3) {
            i = AbstractC22355AkG.A00(i3);
            super.onMeasure(i, i2);
        }
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f07001e);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        if (this.A01.getLayout().getLineCount() > 1) {
            int i4 = this.A02;
            if (i4 > 0 && this.A00.getMeasuredWidth() > i4) {
                zA00 = A00(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2);
            }
            if (zA00) {
                return;
            }
            super.onMeasure(i, i2);
            return;
        }
        dimensionPixelSize = dimensionPixelSize2;
        zA00 = A00(0, dimensionPixelSize, dimensionPixelSize);
        if (zA00) {
        }
    }

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }
}
