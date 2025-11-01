package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fig.textinput.FigEditText;
import com.facebook.orca.R;
import com.facebook.payments.form.model.CouponFormData;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.PaymentsFormData;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentsDividerView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class NvS implements InterfaceC50555OYh {
    public FigEditText A00;
    public C47802MoV A01;
    public AbstractC48678NGv A02;
    public final N1X A03 = (N1X) AbstractC272018e.A05(132135);
    public final NMB A04 = AbstractC44814L6t.A0X();

    @Override // p000X.InterfaceC50555OYh
    public /* bridge */ /* synthetic */ void AVo(FbUserSession fbUserSession, C48274MyR c48274MyR, PaymentsFormData paymentsFormData) {
        Context context = c48274MyR.A00.getContext();
        FormFieldAttributes formFieldAttributes = ((CouponFormData) paymentsFormData).A00;
        FigEditText figEditText = new FigEditText(context);
        this.A00 = figEditText;
        figEditText.setId(R.id._name_removed__res_0x7f0b08eb);
        this.A00.A08(1);
        this.A00.A07(formFieldAttributes.A00);
        FigEditText figEditText2 = this.A00;
        String string = formFieldAttributes.A05;
        if (AbstractC29281Ij.A0A(string)) {
            string = context.getString(2132029206);
        }
        figEditText2.setHint(string);
        this.A00.setBackgroundColor(C41601rw.A02.A00(context));
        this.A00.addTextChangedListener(new C46460M2s(formFieldAttributes, this, 1));
        this.A00.setText(formFieldAttributes.A06);
        C48274MyR.A00(this.A00, c48274MyR);
        PaymentsDividerView paymentsDividerView = new PaymentsDividerView(context);
        PaymentsDividerView.A00(paymentsDividerView);
        C48274MyR.A00(paymentsDividerView, c48274MyR);
    }

    @Override // p000X.InterfaceC50555OYh
    public MGR ApT() {
        return MGR.COUPON_CODE_FORM_CONTROLLER;
    }

    @Override // p000X.InterfaceC50555OYh
    public boolean BVA() {
        FigEditText figEditText = this.A00;
        Preconditions.checkNotNull(figEditText);
        int iA06 = AbstractC22358AkJ.A06(AbstractC22356AkH.A0p(figEditText).trim());
        return this.A03.A01() && iA06 > 0 && iA06 <= this.A00.A00;
    }

    @Override // p000X.InterfaceC50555OYh
    public void Bfj(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, String str) {
        String str2;
        switch (str.hashCode()) {
            case -1367724422:
                str2 = "cancel";
                break;
            case 3522941:
                str2 = "save";
                break;
            case 1671764162:
                if (str.equals("display")) {
                    NMB nmb = this.A04;
                    FigEditText figEditText = this.A00;
                    Preconditions.checkNotNull(figEditText);
                    nmb.A07(paymentsLoggingSessionData, AbstractC22356AkH.A0p(figEditText), "coupon");
                    nmb.A02(null, PaymentsFlowStep.A0S, paymentsLoggingSessionData, paymentItemType);
                    return;
                }
                return;
            default:
                return;
        }
        if (str.equals(str2)) {
            NMB nmb2 = this.A04;
            nmb2.A07(paymentsLoggingSessionData, str2, "button_name");
            FigEditText figEditText2 = this.A00;
            Preconditions.checkNotNull(figEditText2);
            nmb2.A07(paymentsLoggingSessionData, AbstractC22356AkH.A0p(figEditText2), "coupon");
            nmb2.A04(PaymentsFlowStep.A0T, paymentsLoggingSessionData, "payflows_click");
        }
    }

    @Override // p000X.InterfaceC50555OYh
    public void C1P() {
        Preconditions.checkArgument(BVA());
        Intent intentA03 = AbstractC76803hP.A03();
        FigEditText figEditText = this.A00;
        Preconditions.checkNotNull(figEditText);
        String strTrim = AbstractC22356AkH.A0p(figEditText).trim();
        if (AbstractC29281Ij.A0A(strTrim)) {
            strTrim = null;
        }
        intentA03.putExtra("extra_coupon_code", strTrim);
        Bundle bundleA0F = AbstractC44812L6r.A0F(intentA03);
        AbstractC48678NGv abstractC48678NGv = this.A02;
        Preconditions.checkNotNull(abstractC48678NGv);
        AbstractC48678NGv.A00(bundleA0F, abstractC48678NGv);
    }

    @Override // p000X.InterfaceC50555OYh
    public void D0o(C47802MoV c47802MoV) {
        this.A01 = c47802MoV;
    }

    @Override // p000X.InterfaceC50555OYh
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A02 = abstractC48678NGv;
    }
}
