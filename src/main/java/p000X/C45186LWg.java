package p000X;

import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;

/* renamed from: X.LWg */
/* loaded from: classes9.dex */
public final class C45186LWg extends C45I {
    public final /* synthetic */ PaymentsLoggingSessionData A00;
    public final /* synthetic */ PaymentItemType A01;
    public final /* synthetic */ C48633NDj A02;
    public final /* synthetic */ ShippingAddressFormInput A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public C45186LWg(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, C48633NDj c48633NDj, ShippingAddressFormInput shippingAddressFormInput, String str, boolean z) {
        this.A02 = c48633NDj;
        this.A00 = paymentsLoggingSessionData;
        this.A04 = str;
        this.A03 = shippingAddressFormInput;
        this.A05 = z;
        this.A01 = paymentItemType;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C58462jc c58462jcA0K;
        HT4 ht4 = (HT4) obj;
        if ((ht4 == null || ht4.A0L(-465451254, C58462jc.class, 374749762) != null) && (c58462jcA0K = C18N.A0K(C18N.A0K(ht4, -465451254, 374749762), -860066186, -1973844842)) != null) {
            C48633NDj c48633NDj = this.A02;
            c48633NDj.A05.A06(c48633NDj.A03.A01(c58462jcA0K, this.A00, this.A01));
        } else {
            C48633NDj c48633NDj2 = this.A02;
            C48633NDj.A01(PaymentsFlowStep.A0p, this.A00, c48633NDj2, this.A03, this.A04, this.A05, false);
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C48633NDj c48633NDj = this.A02;
        PaymentsLoggingSessionData paymentsLoggingSessionData = this.A00;
        c48633NDj.A00.getString(2132033121);
        PaymentItemType paymentItemType = this.A01;
        c48633NDj.A04.A05(PaymentsFlowStep.A0p, paymentsLoggingSessionData, th);
        c48633NDj.A05.A06(c48633NDj.A03.A02(paymentsLoggingSessionData, paymentItemType, th));
    }
}
