package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import java.util.Locale;
import p000X.AbstractC36435HSq;
import p000X.C0DX;
import p000X.C37292Hme;
import p000X.C5Z1;
import p000X.C5Z3;
import p000X.C5Z4;

/* loaded from: classes8.dex */
public class TextInputEditText extends C37292Hme {
    public boolean A00;
    public final Rect A01;

    public TextInputEditText(Context context, AttributeSet attributeSet, int i) {
        super(C5Z1.A00(context, attributeSet, i, 0), attributeSet, i);
        this.A01 = AbstractC36435HSq.A0Y();
        TypedArray typedArrayA00 = C5Z4.A00(context, attributeSet, C5Z3.A0O, new int[0], i, C01942._name_removed__res_0x7f1f05cc);
        this.A00 = typedArrayA00.getBoolean(0, false);
        typedArrayA00.recycle();
    }

    private TextInputLayout A00() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayoutA00 = A00();
        if (textInputLayoutA00 == null || !this.A00 || rect == null) {
            return;
        }
        Rect rect2 = this.A01;
        textInputLayoutA00.getFocusedRect(rect2);
        rect.bottom = rect2.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        boolean globalVisibleRect = super.getGlobalVisibleRect(rect, point);
        TextInputLayout textInputLayoutA00 = A00();
        if (textInputLayoutA00 != null && this.A00 && rect != null) {
            Rect rect2 = this.A01;
            textInputLayoutA00.getGlobalVisibleRect(rect2, point);
            rect.bottom = rect2.bottom;
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutA00 = A00();
        if (textInputLayoutA00 == null || !textInputLayoutA00.A0p) {
            return super.getHint();
        }
        if (textInputLayoutA00.A0n) {
            return textInputLayoutA00.A0b;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1486108126);
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutA00 = A00();
        if (textInputLayoutA00 != null && textInputLayoutA00.A0p && super.getHint() == null && Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("meizu")) {
            setHint("");
        }
        C0DX.A0C(-1553932031, iA06);
    }

    @Override // p000X.C37292Hme, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            TextInputLayout textInputLayoutA00 = A00();
            editorInfo.hintText = (textInputLayoutA00 == null || !textInputLayoutA00.A0n) ? null : textInputLayoutA00.A0b;
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        A00();
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rect) {
        boolean zRequestRectangleOnScreen = super.requestRectangleOnScreen(rect);
        TextInputLayout textInputLayoutA00 = A00();
        if (textInputLayoutA00 != null && this.A00) {
            Rect rect2 = this.A01;
            rect2.set(0, textInputLayoutA00.getHeight() - getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b), textInputLayoutA00.getWidth(), textInputLayoutA00.getHeight());
            textInputLayoutA00.requestRectangleOnScreen(rect2, true);
        }
        return zRequestRectangleOnScreen;
    }

    public TextInputEditText(Context context) {
        this(context, null);
    }

    public TextInputEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f040340);
    }
}
