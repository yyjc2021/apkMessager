package p000X;

import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.common.locale.Country;
import com.facebook.payments.p093ui.PaymentFormEditTextView;

/* renamed from: X.Nua, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49691Nua implements OUA {
    public final /* synthetic */ LTG A00;

    public C49691Nua(LTG ltg) {
        this.A00 = ltg;
    }

    @Override // p000X.OUA
    public void ByU(Country country) {
        AddressTypeAheadTextView addressTypeAheadTextView;
        int i;
        LTG ltg = this.A00;
        ltg.A04 = country;
        boolean zEquals = Country.A01.equals(country);
        PaymentFormEditTextView paymentFormEditTextView = ltg.A0E;
        if (zEquals) {
            paymentFormEditTextView.setVisibility(8);
            addressTypeAheadTextView = ltg.A02;
            i = 0;
        } else {
            paymentFormEditTextView.setVisibility(0);
            addressTypeAheadTextView = ltg.A02;
            i = 8;
        }
        addressTypeAheadTextView.setVisibility(i);
        LTG.A03(ltg, ltg.A0A.A1Z());
    }
}
