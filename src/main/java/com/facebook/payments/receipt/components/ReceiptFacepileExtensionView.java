package com.facebook.payments.receipt.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22352AkD;
import p000X.C0M4;
import p000X.C18P;
import p000X.ECG;
import p000X.LyS;

/* loaded from: classes9.dex */
public class ReceiptFacepileExtensionView extends CustomLinearLayout {
    public ViewGroup A00;
    public C0M4 A01;
    public LyS A02;

    public ReceiptFacepileExtensionView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        this.A01 = AbstractC22352AkD.A0J(getContext(), 66203);
        A0E(C01932._name_removed__res_0x7f1e06b6);
        this.A00 = (ViewGroup) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b17fc);
        C18P.A11(this, (MigColorScheme) ECG.A0t(this.A01));
    }

    public ReceiptFacepileExtensionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public ReceiptFacepileExtensionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
