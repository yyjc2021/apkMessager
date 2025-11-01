package p000X;

import com.facebook.common.locale.Country;
import com.facebook.payments.common.country.PaymentsCountrySelectorView;

/* loaded from: classes9.dex */
public final class NuZ implements OUA {
    public final /* synthetic */ C48045Msf A00;

    public NuZ(C48045Msf c48045Msf) {
        this.A00 = c48045Msf;
    }

    @Override // p000X.OUA
    public void ByU(Country country) {
        PaymentsCountrySelectorView paymentsCountrySelectorView = this.A00.A01;
        if (paymentsCountrySelectorView != null) {
            paymentsCountrySelectorView.A0l(country.A00.getDisplayCountry());
        }
    }
}
