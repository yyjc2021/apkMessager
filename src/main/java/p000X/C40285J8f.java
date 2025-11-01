package p000X;

import com.facebookpay.form.model.AddressFormFieldsConfig;
import com.fbpay.hub.paymentmethods.api.FbPayNewCreditCardOption;
import com.fbpay.hub.paymentmethods.api.FbPayNewPayPalOption;
import com.google.common.collect.ImmutableList;

/* renamed from: X.J8f, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40285J8f {
    public AddressFormFieldsConfig A00;
    public FbPayNewCreditCardOption A01;
    public FbPayNewPayPalOption A02;
    public ImmutableList A03;
    public ImmutableList A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40285J8f) {
                C40285J8f c40285J8f = (C40285J8f) obj;
                if (!C24750yX.areEqual(this.A03, c40285J8f.A03) || !C24750yX.areEqual(this.A00, c40285J8f.A00) || !C24750yX.areEqual(this.A01, c40285J8f.A01) || !C24750yX.areEqual(this.A02, c40285J8f.A02) || !C24750yX.areEqual(this.A04, c40285J8f.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A03)))) * 31);
    }
}
