package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.form.model.PaymentsFormData;
import com.facebook.payments.form.model.ShippingMethodFormData;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p093ui.PaymentsDividerView;
import com.facebook.payments.p093ui.PaymentsFormFooterView;
import com.google.common.base.Preconditions;
import java.math.BigDecimal;
import java.util.Currency;

/* loaded from: classes9.dex */
public final class NvR implements InterfaceC50555OYh {
    public int A00;
    public Context A01;
    public N1X A02;
    public C47802MoV A03;
    public ShippingMethodFormData A04;
    public PaymentFormEditTextView A05;
    public PaymentFormEditTextView A06;
    public AbstractC48678NGv A07;

    @Override // p000X.InterfaceC50555OYh
    public /* bridge */ /* synthetic */ void AVo(FbUserSession fbUserSession, C48274MyR c48274MyR, PaymentsFormData paymentsFormData) {
        ShippingMethodFormData shippingMethodFormData = (ShippingMethodFormData) paymentsFormData;
        Preconditions.checkNotNull(shippingMethodFormData, "Shipping Form Data has not been set.");
        this.A04 = shippingMethodFormData;
        PaymentFormEditTextView paymentFormEditTextView = this.A06;
        AbstractC44813L6s.A0s(new M2q(this, 4), paymentFormEditTextView);
        PaymentFormEditTextView paymentFormEditTextView2 = this.A05;
        AbstractC44813L6s.A0s(new M2q(this, 4), paymentFormEditTextView2);
        c48274MyR.A01(paymentFormEditTextView, paymentFormEditTextView2);
        PaymentsDividerView paymentsDividerView = new PaymentsDividerView(this.A01);
        PaymentsDividerView.A00(paymentsDividerView);
        C48274MyR.A00(paymentsDividerView, c48274MyR);
        PaymentsFormFooterView paymentsFormFooterView = new PaymentsFormFooterView(c48274MyR.A00.getContext());
        paymentsFormFooterView.A02.A01.setText(2132033127);
        C48274MyR.A00(paymentsFormFooterView, c48274MyR);
    }

    @Override // p000X.InterfaceC50555OYh
    public MGR ApT() {
        return MGR.SHIPPING_METHOD_FORM_CONTROLLER;
    }

    @Override // p000X.InterfaceC50555OYh
    public boolean BVA() {
        return (AbstractC29281Ij.A0A(AbstractC22356AkH.A0p(this.A06.A02)) || AbstractC29281Ij.A0A(AbstractC22356AkH.A0p(this.A05.A02))) ? false : true;
    }

    @Override // p000X.InterfaceC50555OYh
    public void Bfj(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, String str) {
    }

    @Override // p000X.InterfaceC50555OYh
    public void C1P() {
        Preconditions.checkArgument(BVA());
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("extra_text", AbstractC22356AkH.A0p(this.A06.A02));
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        Currency currency = this.A04.A00;
        intentA03.putExtra("extra_currency_amount", new CurrencyAmount(currency.getCurrencyCode(), new BigDecimal(AbstractC22356AkH.A0p(this.A05.A02))));
        AbstractC48678NGv.A00(AbstractC44812L6r.A0F(intentA03), this.A07);
    }

    @Override // p000X.InterfaceC50555OYh
    public void D0o(C47802MoV c47802MoV) {
        this.A03 = c47802MoV;
    }

    @Override // p000X.InterfaceC50555OYh
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A07 = abstractC48678NGv;
    }
}
