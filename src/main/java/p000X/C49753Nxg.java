package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.simplescreen.model.PayPalConsentScreenExtraData;
import com.facebook.payments.simplescreen.model.SimpleScreenExtraData;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Preconditions;

/* renamed from: X.Nxg */
/* loaded from: classes9.dex */
public final class C49753Nxg implements InterfaceC50556OYi {
    public Context A00;
    public C0M4 A01;
    public N2J A02;
    public NMB A03;
    public C46843MSl A04;
    public AbstractC48678NGv A05;

    @Override // p000X.InterfaceC50556OYi
    public void ADz() {
        AbstractC44814L6t.A1E(this.A01);
    }

    @Override // p000X.InterfaceC50556OYi
    public String BJz() {
        return this.A00.getResources().getString(2132030291);
    }

    @Override // p000X.InterfaceC50556OYi
    public TitleBarButtonSpec BK3() {
        return null;
    }

    @Override // p000X.InterfaceC50556OYi
    public /* bridge */ /* synthetic */ void BTB(ViewStub viewStub, FbUserSession fbUserSession, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, SimpleScreenExtraData simpleScreenExtraData) throws Resources.NotFoundException {
        PayPalConsentScreenExtraData payPalConsentScreenExtraData = (PayPalConsentScreenExtraData) simpleScreenExtraData;
        View viewA04 = AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e062e);
        PayPalBillingAgreement payPalBillingAgreement = payPalConsentScreenExtraData.A00;
        Preconditions.checkArgument(AnonymousClass001.A1P(payPalBillingAgreement.isCibConversionNeeded ? 1 : 0, 1));
        ((TextView) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b055f)).setText(payPalBillingAgreement.cibConsentText);
        TextView textView = (TextView) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b055e);
        C37178Hjw c37178Hjw = new C37178Hjw(5, viewA04, payPalBillingAgreement, this);
        Context context = this.A00;
        C0DK c0dkA0M = AbstractC44812L6r.A0M(context);
        c0dkA0M.A03(context.getResources().getString(2132030279));
        c0dkA0M.A06(c37178Hjw, "[[paypal_policies]]", context.getResources().getString(2132030278), 33);
        AbstractC36439HSu.A1E(textView);
        AbstractC44813L6s.A0t(textView, c0dkA0M);
        AbstractC46369Lyd abstractC46369Lyd = (AbstractC46369Lyd) AbstractC07540Bh.A02(viewA04, R.id._name_removed__res_0x7f0b054e);
        String string = payPalConsentScreenExtraData.A01;
        if (string == null) {
            string = abstractC46369Lyd.getResources().getString(2132030276);
        }
        abstractC46369Lyd.A0V(string);
        abstractC46369Lyd.A02.setAlpha(1.0f);
        abstractC46369Lyd.A00.setVisibility(8);
        abstractC46369Lyd.A0U();
        abstractC46369Lyd.setEnabled(true);
        abstractC46369Lyd.setOnClickListener(new ViewOnClickListenerC48806NbJ(2, paymentItemType, paymentsLoggingSessionData, fbUserSession, this, payPalBillingAgreement, abstractC46369Lyd));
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
        this.A05 = abstractC48678NGv;
    }
}
