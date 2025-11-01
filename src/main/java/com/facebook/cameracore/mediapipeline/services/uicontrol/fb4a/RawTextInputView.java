package com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import com.facebook.cameracore.mediapipeline.services.uicontrol.RawEditableTextListener;
import com.facebook.widget.text.BetterEditTextView;
import p000X.C0DX;
import p000X.C42144JyP;
import p000X.C42274K1f;
import p000X.C42685KHd;
import p000X.JKN;
import p000X.K4H;

/* loaded from: classes8.dex */
public class RawTextInputView extends BetterEditTextView {
    public InputMethodManager A00;
    public K4H A01;
    public boolean A02;

    public RawTextInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        setInputType(16385);
        setSingleLine();
        setEnabled(false);
        setVisibility(8);
        setImeOptions(6);
        C42685KHd c42685KHd = new C42685KHd(this);
        if (this.A04 == null) {
            C42144JyP c42144JyP = new C42144JyP(this);
            this.A04 = c42144JyP;
            addTextChangedListener(c42144JyP);
            this.A09 = false;
        }
        this.A05 = c42685KHd;
        setOnEditorActionListener(new C42274K1f(this, 2));
        ((BetterEditTextView) this).A01 = new JKN(this);
        this.A00 = (InputMethodManager) context.getSystemService("input_method");
    }

    public void A07() {
        RawEditableTextListener rawEditableTextListener;
        if (this.A02) {
            this.A02 = false;
            K4H k4h = this.A01;
            if (k4h != null && (rawEditableTextListener = k4h.A00) != null) {
                rawEditableTextListener.onExit();
            }
            setEnabled(false);
            clearFocus();
            setFocusable(false);
            setFocusableInTouchMode(false);
            setVisibility(8);
            this.A00.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        A07();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iA06 = C0DX.A06(736524807);
        setMeasuredDimension(1, 1);
        C0DX.A0C(-146085349, iA06);
    }

    public RawTextInputView(Context context) {
        super(context);
        A00(context);
    }

    public RawTextInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
