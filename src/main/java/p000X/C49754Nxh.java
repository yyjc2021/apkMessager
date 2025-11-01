package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentsFormFooterView;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.view.SimplePaymentMethodView;
import com.facebook.payments.simplescreen.model.EditPayPalScreenExtraData;
import com.facebook.payments.simplescreen.model.SimpleScreenExtraData;
import com.facebook.widget.titlebar.TitleBarButtonSpec;

/* renamed from: X.Nxh */
/* loaded from: classes9.dex */
public final class C49754Nxh implements InterfaceC50556OYi {
    public Context A00;
    public View A01;
    public ProgressBar A02;
    public C5EU A03;
    public C0M4 A04;
    public C46843MSl A05;
    public PaymentsFormFooterView A06;
    public AbstractC48678NGv A07;

    @Override // p000X.InterfaceC50556OYi
    public void ADz() {
        AbstractC44814L6t.A1E(this.A04);
    }

    @Override // p000X.InterfaceC50556OYi
    public String BJz() {
        return this.A00.getResources().getString(2132021934);
    }

    @Override // p000X.InterfaceC50556OYi
    public TitleBarButtonSpec BK3() {
        return null;
    }

    @Override // p000X.InterfaceC50556OYi
    public /* bridge */ /* synthetic */ void BTB(ViewStub viewStub, FbUserSession fbUserSession, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, SimpleScreenExtraData simpleScreenExtraData) {
        View viewA04 = AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e01b8);
        this.A06 = (PaymentsFormFooterView) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b08e1);
        this.A02 = (ProgressBar) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b1226);
        this.A01 = AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b0586);
        SimplePaymentMethodView simplePaymentMethodView = (SimplePaymentMethodView) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b10f7);
        PayPalBillingAgreement payPalBillingAgreementA00 = ((EditPayPalScreenExtraData) simpleScreenExtraData).A00();
        simplePaymentMethodView.A01(payPalBillingAgreementA00);
        PaymentsFormFooterView paymentsFormFooterView = this.A06;
        paymentsFormFooterView.A0F(this.A07);
        paymentsFormFooterView.A01.A00.setText(this.A03.getTransformation(this.A00.getResources().getString(2132031597), this.A06));
        this.A06.A01.setVisibility(0);
        PaymentsFormFooterView paymentsFormFooterView2 = this.A06;
        paymentsFormFooterView2.A02.A0G(AbstractC93734aB.A0H("https://m.facebook.com/payer_protection"), Uri.parse("https://m.facebook.com/payments_terms"));
        PaymentsFormFooterView paymentsFormFooterView3 = this.A06;
        paymentsFormFooterView3.A01.setOnClickListener(new ViewOnClickListenerC48817NbU(18, fbUserSession, this, payPalBillingAgreementA00));
    }

    @Override // p000X.InterfaceC50556OYi
    public void Bo6(int i, int i2) {
    }

    @Override // p000X.InterfaceC50556OYi
    public void CaG(FbUserSession fbUserSession) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC50556OYi
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A07 = abstractC48678NGv;
    }
}
