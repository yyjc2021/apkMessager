package p000X;

import android.os.Bundle;
import com.facebook.common.locale.Country;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerScreenFetcherParams;

/* renamed from: X.O0t */
/* loaded from: classes9.dex */
public final class C49841O0t implements InterfaceC44348KvB {

    /* renamed from: $t */
    public final int f2969$t;
    public final Object A00;
    public final Object A01;

    public C49841O0t(Object obj, Object obj2, int i) {
        this.f2969$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC44348KvB
    public void ByT(KQC kqc) {
        if (this.f2969$t == 0) {
            ((InterfaceC44348KvB) this.A01).ByT(kqc);
            Ly5.A05((Ly5) this.A00);
            return;
        }
        C48054Mso c48054Mso = (C48054Mso) this.A01;
        Country countryA00 = Country.A00(null, kqc.A02);
        NxG nxG = c48054Mso.A01;
        AbstractC48678NGv abstractC48678NGv = c48054Mso.A02;
        PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = nxG.A01;
        PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams2 = new PaymentMethodsPickerScreenFetcherParams(countryA00, paymentMethodsPickerScreenFetcherParams.A01, paymentMethodsPickerScreenFetcherParams.A02);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_reset_data", paymentMethodsPickerScreenFetcherParams2);
        abstractC48678NGv.A05(new C47959MrA(bundleA0G, C0RG.A0Y));
        ((C46375Lyt) this.A00).A00.setText(kqc.A01);
    }
}
