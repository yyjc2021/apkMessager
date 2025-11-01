package com.facebook.resources.p103ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.google.common.base.Preconditions;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.C0DX;

/* loaded from: classes8.dex */
public class FbAutoUnFocusEditText extends FbEditText implements TextView.OnEditorActionListener {
    public boolean A00;

    public FbAutoUnFocusEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0u, i, 0);
        this.A00 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(2037154036);
        super.onAttachedToWindow();
        setOnEditorActionListener(this);
        C0DX.A0C(2040036540, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1389443239);
        setOnEditorActionListener(null);
        super.onDetachedFromWindow();
        C0DX.A0C(-751459051, iA06);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (textView == this && i == 6) {
            clearFocus();
            if (this.A00) {
                Object objA0q = AbstractC36438HSt.A0q(this);
                Preconditions.checkNotNull(objA0q);
                ((InputMethodManager) objA0q).hideSoftInputFromWindow(getWindowToken(), 0);
            }
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && (i == 4 || i == 66)) {
            clearFocus();
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    public FbAutoUnFocusEditText(Context context) {
        super(context);
    }

    public FbAutoUnFocusEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0u);
        this.A00 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
