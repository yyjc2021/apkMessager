package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.form.model.AmountFormData;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.PaymentsFormData;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.google.common.base.Preconditions;
import java.math.BigDecimal;

/* loaded from: classes9.dex */
public final class NvQ implements InterfaceC50555OYh {
    public Context A00;
    public C183928l4 A01;
    public C47802MoV A02;
    public AmountFormData A03;
    public PaymentFormEditTextView A04;
    public AbstractC48678NGv A05;

    @Override // p000X.InterfaceC50555OYh
    public /* bridge */ /* synthetic */ void AVo(FbUserSession fbUserSession, C48274MyR c48274MyR, PaymentsFormData paymentsFormData) {
        Activity activityA07;
        AmountFormData amountFormData = (AmountFormData) paymentsFormData;
        this.A03 = amountFormData;
        PaymentFormEditTextView paymentFormEditTextView = (PaymentFormEditTextView) LayoutInflater.from(this.A00).inflate(C01932._name_removed__res_0x7f1e0065, (ViewGroup) null, false);
        this.A04 = paymentFormEditTextView;
        C48274MyR.A00(paymentFormEditTextView, c48274MyR);
        AbstractC44813L6s.A0s(new C46460M2s(fbUserSession, this, 0), this.A04);
        FormFieldAttributes formFieldAttributes = amountFormData.A02;
        Preconditions.checkNotNull(formFieldAttributes);
        AbstractC44813L6s.A16(this.A04, formFieldAttributes.A02.inputType);
        this.A04.A0Z(formFieldAttributes.A05);
        this.A04.A0e(true);
        String str = formFieldAttributes.A06;
        if (str != null && !str.equals(AbstractC22356AkH.A0p(this.A04.A02))) {
            this.A04.A0l(str);
        }
        this.A04.A02.setOnEditorActionListener(new C48849Nc3(this, 6));
        if (!this.A03.A08 && (activityA07 = AbstractC44812L6r.A07(this.A00)) != null) {
            this.A04.requestFocus();
            activityA07.getWindow().setSoftInputMode(5);
        }
        if (this.A03.A09) {
            this.A04.setPadding(0, 0, 0, 0);
        }
    }

    @Override // p000X.InterfaceC50555OYh
    public MGR ApT() {
        return MGR.AMOUNT_FORM_CONTROLLER;
    }

    @Override // p000X.InterfaceC50555OYh
    public boolean BVA() {
        String str;
        String strA0p = AbstractC22356AkH.A0p(this.A04.A02);
        AmountFormData amountFormData = this.A03;
        if (!AbstractC29281Ij.A0A(strA0p) && ((str = amountFormData.A06) == null || AbstractC29281Ij.A09(strA0p) || strA0p.matches(str))) {
            try {
                BigDecimal bigDecimal = new BigDecimal(strA0p);
                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                CurrencyAmount currencyAmount = new CurrencyAmount(amountFormData.A03, bigDecimal);
                CurrencyAmount currencyAmount2 = amountFormData.A01;
                if (currencyAmount2 != null && currencyAmount.compareTo(currencyAmount2) < 0) {
                    return false;
                }
                CurrencyAmount currencyAmount3 = amountFormData.A00;
                if (currencyAmount3 != null) {
                    return currencyAmount.compareTo(currencyAmount3) <= 0;
                }
                return true;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50555OYh
    public void Bfj(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, String str) {
    }

    @Override // p000X.InterfaceC50555OYh
    public void C1P() {
        Preconditions.checkArgument(BVA());
        Activity activityA07 = AbstractC44812L6r.A07(this.A00);
        if (activityA07 != null) {
            AbstractC1072652a.A00(activityA07);
        }
        Intent intentA03 = AbstractC76803hP.A03();
        String strA0p = AbstractC22356AkH.A0p(this.A04.A02);
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        intentA03.putExtra("extra_currency_amount", AbstractC44812L6r.A0j(strA0p, this.A03.A03));
        AbstractC48678NGv.A00(AbstractC44812L6r.A0F(intentA03), this.A05);
    }

    @Override // p000X.InterfaceC50555OYh
    public void D0o(C47802MoV c47802MoV) {
        this.A02 = c47802MoV;
    }

    @Override // p000X.InterfaceC50555OYh
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A05 = abstractC48678NGv;
    }
}
