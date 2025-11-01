package p000X;

import com.facebookpay.form.model.AddressFormFieldsConfig;
import com.google.common.collect.ImmutableList;

/* renamed from: X.MYo */
/* loaded from: classes9.dex */
public final class C46969MYo {
    public AddressFormFieldsConfig A00;
    public ImmutableList A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46969MYo) {
                C46969MYo c46969MYo = (C46969MYo) obj;
                if (!C24750yX.areEqual(this.A01, c46969MYo.A01) || !C24750yX.areEqual(this.A00, c46969MYo.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }
}
