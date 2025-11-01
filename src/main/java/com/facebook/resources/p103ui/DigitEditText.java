package com.facebook.resources.p103ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.google.common.base.Preconditions;
import p000X.C272118f;
import p000X.C37266Hm7;
import p000X.C40867JVt;
import p000X.C80963pR;
import p000X.HTK;

/* loaded from: classes8.dex */
public class DigitEditText extends HTK {
    public C40867JVt A00;
    public C80963pR A01;

    public DigitEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        HTK.A05(context, attributeSet, this);
        A00();
    }

    private void A00() {
        C80963pR c80963pR = (C80963pR) C272118f.A01(114688);
        this.A01 = c80963pR;
        this.A00 = null;
        Preconditions.checkNotNull(c80963pR);
        addTextChangedListener(c80963pR);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        C37266Hm7 c37266Hm7 = new C37266Hm7(this, this);
        editorInfo.inputType = 3;
        return c37266Hm7;
    }

    public DigitEditText(Context context) {
        super(context);
        A00();
    }

    public DigitEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        HTK.A05(context, attributeSet, this);
        A00();
    }
}
