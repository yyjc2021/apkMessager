package com.facebook.resources.p103ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import p000X.AbstractC37275HmG;
import p000X.C0M4;
import p000X.C272118f;
import p000X.ECF;
import p000X.InterfaceC44462Kx4;

/* loaded from: classes8.dex */
public class FbAutoCompleteTextView extends AbstractC37275HmG {
    public C0M4 A00;
    public InterfaceC44462Kx4 A01;

    public FbAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC37275HmG.A00(context, attributeSet, this);
        A0B();
    }

    private void A0B() {
        this.A00 = ECF.A0U(getContext(), 99741);
        addTextChangedListener((TextWatcher) C272118f.A01(114688));
    }

    public boolean A0C() {
        return false;
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        InterfaceC44462Kx4 interfaceC44462Kx4;
        boolean zIsPopupShowing = isPopupShowing();
        if (!A0C()) {
            super.showDropDown();
        }
        if (zIsPopupShowing || (interfaceC44462Kx4 = this.A01) == null) {
            return;
        }
        interfaceC44462Kx4.CUQ();
    }

    public FbAutoCompleteTextView(Context context) {
        super(context);
    }

    public FbAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC37275HmG.A00(context, attributeSet, this);
        A0B();
    }
}
