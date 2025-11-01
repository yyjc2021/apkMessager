package com.facebook.widget.text;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.resources.p103ui.FbEditText;
import p000X.InterfaceC44352KvF;

/* loaded from: classes8.dex */
public class SoftKeyboardStateAwareEditText extends FbEditText implements View.OnFocusChangeListener {
    public InterfaceC44352KvF A00;
    public boolean A01;

    public SoftKeyboardStateAwareEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = false;
        setOnFocusChangeListener(this);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        InterfaceC44352KvF interfaceC44352KvF = this.A00;
        if (interfaceC44352KvF != null) {
            boolean z2 = this.A01;
            if (z) {
                if (z2) {
                    return;
                } else {
                    interfaceC44352KvF.CB6();
                }
            } else if (!z2) {
                return;
            }
            this.A01 = !this.A01;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        boolean z;
        if (this.A00 == null) {
            return super.onKeyPreIme(i, keyEvent);
        }
        if (i == 4 && (z = this.A01)) {
            this.A01 = !z;
            clearFocus();
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    public SoftKeyboardStateAwareEditText(Context context) {
        super(context);
        this.A01 = false;
        setOnFocusChangeListener(this);
    }

    public SoftKeyboardStateAwareEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = false;
        setOnFocusChangeListener(this);
    }
}
