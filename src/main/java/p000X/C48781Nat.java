package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;

/* renamed from: X.Nat, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48781Nat implements TextWatcher {
    public boolean A00 = false;
    public final /* synthetic */ LTH A01;

    public C48781Nat(LTH lth) {
        this.A01 = lth;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.A00) {
            LTH lth = this.A01;
            LTH.A01(lth).A04(CardFormParams.A00(lth).paymentItemType.mValue);
            this.A00 = false;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
