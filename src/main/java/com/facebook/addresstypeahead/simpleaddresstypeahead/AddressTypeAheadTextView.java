package com.facebook.addresstypeahead.simpleaddresstypeahead;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;
import p000X.AbstractC08530Ft;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C34001Fzm;
import p000X.C45801zo;
import p000X.C47822Mop;
import p000X.C48844Nbv;
import p000X.LJF;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class AddressTypeAheadTextView extends TextInputLayout {
    public Handler A00;
    public C34001Fzm A01;
    public AddressTypeAheadInput A02;
    public LJF A03;
    public C0M4 A04;
    public C47822Mop A05;
    public FbAutoCompleteTextView A06;
    public Runnable A07;
    public String A08;
    public boolean A09;
    public InputMethodManager A0A;

    public AddressTypeAheadTextView(Context context) {
        super(context, null);
        this.A09 = false;
        A02();
    }

    private void A02() {
        this.A04 = AbstractC44814L6t.A0G();
        this.A01 = (C34001Fzm) AbstractC272018e.A05(99503);
        Context context = getContext();
        this.A0A = (InputMethodManager) C28231Dh.A01(context, 131209);
        setOrientation(1);
        this.A00 = new Handler();
        LJF ljf = new LJF(context, C01932._name_removed__res_0x7f1e0051, AnonymousClass001.A0t());
        ljf.A02 = (C45801zo) C272118f.A01(67699);
        ljf.A00 = 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = ljf;
        AbstractC44812L6r.A1F(context);
        FbAutoCompleteTextView fbAutoCompleteTextView = new FbAutoCompleteTextView(context);
        this.A06 = fbAutoCompleteTextView;
        fbAutoCompleteTextView.setAdapter(this.A03);
        this.A06.setHint(getResources().getString(2132018052));
        this.A06.setImeOptions(268435462);
        this.A06.setSingleLine(true);
        this.A06.setTextSize(0, r2.getDimensionPixelSize(C01882._name_removed__res_0x7f190017));
        this.A06.setTextColor(AbstractC08530Ft.A02(context, C01872._name_removed__res_0x7f180345));
        this.A06.setTextAlignment(5);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        A0S(C01942._name_removed__res_0x7f1f03c9);
        this.A0m = true;
        this.A06.setOnItemClickListener(new C48844Nbv(this, 0));
        addView(this.A06);
        this.A06.setEnabled(isEnabled());
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.View
    public void setEnabled(boolean z) {
        FbAutoCompleteTextView fbAutoCompleteTextView = this.A06;
        if (fbAutoCompleteTextView != null) {
            fbAutoCompleteTextView.setEnabled(z);
        }
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.A06.setOnFocusChangeListener(onFocusChangeListener);
    }

    public AddressTypeAheadTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A09 = false;
        A02();
    }

    public AddressTypeAheadTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A09 = false;
        A02();
    }
}
