package p000X;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p093ui.PaymentsFormFooterView;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.ShippingSource;

/* loaded from: classes9.dex */
public final class Nxc implements InterfaceC50521OWp {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public ShippingCommonParams A03;
    public PaymentsFormFooterView A04;
    public AbstractC48678NGv A05;

    @Override // p000X.InterfaceC50521OWp
    public OS4 ApL(ViewGroup viewGroup, FbUserSession fbUserSession, ShippingParams shippingParams) {
        int i;
        this.A04 = new PaymentsFormFooterView(viewGroup.getContext());
        this.A03 = (ShippingCommonParams) shippingParams;
        C0M4 c0m4 = this.A01;
        boolean zA04 = NOr.A04(c0m4);
        PaymentsFormFooterView paymentsFormFooterView = this.A04;
        if (zA04) {
            paymentsFormFooterView.A02.A01.setMovementMethod(new LinkMovementMethod());
            PaymentsFormFooterView paymentsFormFooterView2 = this.A04;
            c0m4.get();
            int i2 = NOr.A03() ? 2132026874 : 2132022705;
            C0M4 c0m42 = this.A00;
            C0DK c0dk = new C0DK(ECK.A0C(c0m42));
            c0dk.A05(new URLSpan("https://m.facebook.com/policy"), 17);
            c0dk.A02(2132021328);
            c0dk.A01();
            SpannableString spannableStringA00 = c0dk.A00();
            C0DK c0dk2 = new C0DK(ECK.A0C(c0m42));
            c0dk2.A02(i2);
            c0dk2.A07("[[payments_terms_token]]", spannableStringA00);
            paymentsFormFooterView2.A02.A01.setText(c0dk2.A00());
        } else {
            paymentsFormFooterView.A02.A01.setText(2132033117);
        }
        ShippingCommonParams shippingCommonParams = this.A03;
        if (shippingCommonParams.shippingSource == ShippingSource.OTHERS) {
            MailingAddress mailingAddress = shippingCommonParams.mailingAddress;
            PaymentsFormFooterView paymentsFormFooterView3 = this.A04;
            if (mailingAddress != null) {
                paymentsFormFooterView3.A01.A00.setText(2132033101);
                this.A04.A01.setOnClickListener(ViewOnClickListenerC48815NbS.A00(this, 41));
                paymentsFormFooterView3 = this.A04;
                i = 0;
            } else {
                i = 8;
            }
            paymentsFormFooterView3.A01.setVisibility(i);
        }
        return this.A04;
    }

    @Override // p000X.InterfaceC50521OWp
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A05 = abstractC48678NGv;
    }
}
