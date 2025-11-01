package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Switch;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.HubFormButtonView;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.view.SimplePaymentMethodView;
import com.facebook.payments.simplescreen.model.EditPayPalScreenExtraData;
import com.facebook.payments.simplescreen.model.SimpleScreenExtraData;
import com.facebook.widget.titlebar.TitleBarButtonSpec;

/* renamed from: X.Nxi */
/* loaded from: classes9.dex */
public final class C49755Nxi implements InterfaceC50556OYi {
    public Context A00;
    public View A01;
    public View A02;
    public ViewGroup A03;
    public Button A04;
    public ProgressBar A05;
    public Switch A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public InterfaceC76673fl A0D;
    public PaymentsLoggingSessionData A0E;
    public PaymentItemType A0F;
    public PayPalBillingAgreement A0G;
    public HubFormButtonView A0H;
    public AbstractC48678NGv A0I;

    @Override // p000X.InterfaceC50556OYi
    public void ADz() {
        AbstractC44814L6t.A1E(this.A0B);
    }

    @Override // p000X.InterfaceC50556OYi
    public String BJz() {
        return this.A00.getResources().getString(2132034722);
    }

    @Override // p000X.InterfaceC50556OYi
    public TitleBarButtonSpec BK3() {
        if (this.A02.getVisibility() != 0 || !this.A06.isEnabled()) {
            return null;
        }
        TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
        JUQ juq = new JUQ();
        juq.A08 = true;
        juq.A07 = this.A00.getString(2132019799);
        return new TitleBarButtonSpec(juq);
    }

    @Override // p000X.InterfaceC50556OYi
    public /* bridge */ /* synthetic */ void BTB(ViewStub viewStub, FbUserSession fbUserSession, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, SimpleScreenExtraData simpleScreenExtraData) {
        EditPayPalScreenExtraData editPayPalScreenExtraData = (EditPayPalScreenExtraData) simpleScreenExtraData;
        View viewA04 = AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e07d3);
        PayPalBillingAgreement payPalBillingAgreementA00 = editPayPalScreenExtraData.A00();
        this.A0G = payPalBillingAgreementA00;
        this.A05 = (ProgressBar) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b1226);
        this.A01 = AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b0586);
        this.A0H = (HubFormButtonView) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b12de);
        ((SimplePaymentMethodView) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b10f7)).A01(this.A0G);
        this.A0E = paymentsLoggingSessionData;
        this.A0F = paymentItemType;
        this.A0H.A00.setText(2132034726);
        this.A0H.setOnClickListener(new ViewOnClickListenerC48803NbG(5, fbUserSession, DialogInterfaceOnClickListenerC48749NQv.A01(this, 63), new DialogInterfaceOnClickListenerC48741NQe(6, fbUserSession, this.A0G, this), this));
        this.A03 = (ViewGroup) viewA04.requireViewById(R.id._name_removed__res_0x7f0b10d8);
        this.A04 = (Button) viewA04.requireViewById(R.id._name_removed__res_0x7f0b10f5);
        ((C48653NEr) C272118f.A01(115068)).A01(this.A03, 2132024905, this.A0G.A05);
        this.A04.setVisibility(AbstractC165627oS.A01(payPalBillingAgreementA00.A05 ? 1 : 0));
        ViewOnClickListenerC48815NbS.A01(this.A04, this, 42);
        this.A04.setText(2132024913);
        this.A02 = viewA04.requireViewById(R.id._name_removed__res_0x7f0b0d2e);
        this.A06 = (Switch) viewA04.requireViewById(R.id._name_removed__res_0x7f0b0d31);
        this.A02.setVisibility(editPayPalScreenExtraData.A02 ? 0 : 8);
        this.A06.setChecked(this.A0G.A04);
        this.A06.setEnabled(!this.A0G.A04);
    }

    @Override // p000X.InterfaceC50556OYi
    public void Bo6(int i, int i2) {
        AbstractC48678NGv abstractC48678NGv;
        if (i == 2000 && i2 == -1 && (abstractC48678NGv = this.A0I) != null) {
            AbstractC48678NGv.A01(abstractC48678NGv);
        }
    }

    @Override // p000X.InterfaceC50556OYi
    public void CaG(FbUserSession fbUserSession) {
        if (this.A06.isChecked()) {
            C47g c47gA04 = ((NjN) this.A09.get()).A04(fbUserSession, this.A0G.f3805id, ((FbUserSessionImpl) fbUserSession).A00);
            C1E6.A0C(this.A0C, new C45218La2(this, 5), c47gA04);
        }
        AbstractC48678NGv abstractC48678NGv = this.A0I;
        if (abstractC48678NGv != null) {
            AbstractC48678NGv.A01(abstractC48678NGv);
        }
    }

    @Override // p000X.InterfaceC50556OYi
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A0I = abstractC48678NGv;
    }
}
