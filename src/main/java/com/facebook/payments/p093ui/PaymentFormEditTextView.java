package com.facebook.payments.p093ui;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47328MgG;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C43911wQ;
import p000X.C48719NNc;
import p000X.M0V;

/* loaded from: classes9.dex */
public class PaymentFormEditTextView extends TextInputLayout {
    public C0M4 A00;
    public C48719NNc A01;
    public FbAutoCompleteTextView A02;
    public Integer A03;
    public boolean A04;
    public boolean A05;

    public PaymentFormEditTextView(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void A0e(boolean z) {
        FbAutoCompleteTextView fbAutoCompleteTextView;
        super.A0e(z);
        C48719NNc c48719NNc = this.A01;
        if (c48719NNc == null || (fbAutoCompleteTextView = this.A02) == null) {
            return;
        }
        AbstractC47328MgG.A00(fbAutoCompleteTextView, c48719NNc, z);
    }

    public String A0g() {
        return AbstractC22356AkH.A0p(this.A02);
    }

    public void A0h() {
        this.A04 = true;
        setBackgroundResource(C01903.buyershipping_tetra_textview_background);
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(2132344837);
        setPadding(dimensionPixelSize, resources.getDimensionPixelSize(2132344832), dimensionPixelSize, dimensionPixelSize);
        FbAutoCompleteTextView fbAutoCompleteTextView = this.A02;
        fbAutoCompleteTextView.setTextSize(0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190051));
        fbAutoCompleteTextView.setBackground(null);
        this.A0m = true;
    }

    public void A0i() {
        this.A02.setBackgroundTintList(ColorStateList.valueOf(AbstractC44810L6p.A0H(this.A00).A1C(getContext()).A06()));
    }

    public void A0j() {
        this.A02.setBackgroundTintList(ColorStateList.valueOf(AbstractC44810L6p.A0H(this.A00).A1C(getContext()).A07()));
    }

    public void A0k(int i) {
        if (i > 0) {
            this.A02.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public void A0l(CharSequence charSequence) {
        if (charSequence != null) {
            this.A02.setText(charSequence);
        }
    }

    public void A0m(String str) {
        if (this.A04) {
            return;
        }
        A0Y(str);
        A0e(AnonymousClass001.A1S(str));
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.View
    public void setEnabled(boolean z) {
        FbAutoCompleteTextView fbAutoCompleteTextView;
        if (this.A05 || (fbAutoCompleteTextView = this.A02) == null) {
            return;
        }
        fbAutoCompleteTextView.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        FbAutoCompleteTextView fbAutoCompleteTextView = this.A02;
        if (fbAutoCompleteTextView != null) {
            fbAutoCompleteTextView.setKeyListener(null);
            fbAutoCompleteTextView.setFocusable(false);
            fbAutoCompleteTextView.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        FbAutoCompleteTextView fbAutoCompleteTextView = this.A02;
        if (fbAutoCompleteTextView != null) {
            fbAutoCompleteTextView.setOnFocusChangeListener(onFocusChangeListener);
        }
    }

    public PaymentFormEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A04 = false;
        this.A00 = AbstractC44814L6t.A0H();
        this.A03 = (Integer) AbstractC272018e.A05(132495);
        this.A01 = AbstractC44810L6p.A0H(this.A00).A1C(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        A0S(C01942._name_removed__res_0x7f1f03c9);
        C48719NNc c48719NNc = this.A01;
        C06D.A02(c48719NNc);
        A0U(ColorStateList.valueOf(c48719NNc.A07()));
        this.A0m = true;
        M0V m0v = new M0V(context, this);
        this.A02 = m0v;
        m0v.setTextAlignment(5);
        this.A02.setImeOptions(268435462);
        this.A02.setSingleLine(true);
        FbAutoCompleteTextView fbAutoCompleteTextView = this.A02;
        Resources resources = getResources();
        fbAutoCompleteTextView.setTextSize(0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190118));
        Context context2 = getContext();
        C06D.A02(context2);
        C48719NNc c48719NNc2 = this.A01;
        C06D.A02(c48719NNc2);
        this.A02.setTextColor(AbstractC36438HSt.A0O(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}}, c48719NNc2.A08(), c48719NNc2.A05()));
        AbstractC47328MgG.A00(this.A02, c48719NNc2, false);
        A0U(ColorStateList.valueOf(AbstractC44810L6p.A0H(this.A00).A1C(context2).A07()));
        FbAutoCompleteTextView fbAutoCompleteTextView2 = this.A02;
        C43911wQ.A02(fbAutoCompleteTextView2.getTypeface(), fbAutoCompleteTextView2, C0RG.A00, C0RG.A01);
        addView(this.A02);
        if (this.A02.getBackground() != null) {
            Drawable drawableNewDrawable = this.A02.getBackground().getConstantState().newDrawable();
            int iIntValue = this.A03.intValue();
            FbAutoCompleteTextView fbAutoCompleteTextView3 = this.A02;
            if (iIntValue >= 16) {
                fbAutoCompleteTextView3.setBackground(drawableNewDrawable);
            } else {
                fbAutoCompleteTextView3.setBackgroundDrawable(drawableNewDrawable);
            }
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1p, i, 0);
        A0k(typedArrayObtainStyledAttributes.getInteger(3, 0));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId > 0) {
            AbstractC44814L6t.A12(resources, this, resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId2 > 0) {
            A0e(true);
            A0Y(resources.getString(resourceId2));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.A02.setImeOptions(5);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public PaymentFormEditTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
