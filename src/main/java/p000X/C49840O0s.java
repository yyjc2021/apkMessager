package p000X;

import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.messaging.zombification.PhoneReconfirmationRequestCodeFragment;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import java.util.Locale;

/* renamed from: X.O0s, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49840O0s implements InterfaceC44348KvB {

    /* renamed from: $t */
    public final int f2968$t;
    public final Object A00;

    public C49840O0s(Object obj, int i) {
        this.f2968$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44348KvB
    public void ByT(KQC kqc) {
        switch (this.f2968$t) {
            case 0:
                PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment = (PhoneReconfirmationRequestCodeFragment) this.A00;
                String str = kqc.A02;
                PhoneReconfirmationRequestCodeFragment.A02(phoneReconfirmationRequestCodeFragment, str, AbstractC10760Rg.A0k(str, " ", kqc.A00));
                break;
            case 1:
                C45145LSw.A01(Country.A00(null, kqc.A02), (C45145LSw) this.A00, false);
                break;
            case 2:
                String str2 = kqc.A02;
                Country countryA00 = Country.A00(null, str2);
                LTH lth = (LTH) this.A00;
                PaymentFormEditTextView paymentFormEditTextView = lth.A0N;
                Locale locale = countryA00.A00;
                paymentFormEditTextView.A0l(locale.getDisplayCountry());
                Country country = lth.A0A;
                if (country == null || !LocaleMember.A01(country).equals(locale.getCountry())) {
                    lth.A0A = countryA00;
                }
                LTH.A02(countryA00, lth);
                Country.A00(null, str2);
                break;
        }
    }
}
