package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fig.textinput.FigEditText;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.NoteFormData;
import com.facebook.payments.form.model.PaymentsFormData;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentsDividerView;
import com.facebook.payments.p093ui.PaymentsFormFooterView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class NvP implements InterfaceC50555OYh {
    public Context A00;
    public FigEditText A01;
    public N1X A02;
    public C47802MoV A03;
    public AbstractC48678NGv A04;

    @Override // p000X.InterfaceC50555OYh
    public /* bridge */ /* synthetic */ void AVo(FbUserSession fbUserSession, C48274MyR c48274MyR, PaymentsFormData paymentsFormData) {
        FormFieldAttributes formFieldAttributes = ((NoteFormData) paymentsFormData).A00;
        Context context = this.A00;
        FigEditText figEditText = new FigEditText(context);
        this.A01 = figEditText;
        figEditText.setId(R.id._name_removed__res_0x7f0b08f0);
        this.A01.setGravity(48);
        this.A01.setMinLines(4);
        this.A01.A08(1);
        this.A01.A07(formFieldAttributes.A00);
        FigEditText figEditText2 = this.A01;
        String string = formFieldAttributes.A05;
        if (AbstractC29281Ij.A0A(string)) {
            string = context.getString(2132029206);
        }
        figEditText2.setHint(string);
        this.A01.setBackgroundResource(C01872._name_removed__res_0x7f180003);
        this.A01.addTextChangedListener(new C46460M2s(formFieldAttributes, this, 2));
        this.A01.setText(formFieldAttributes.A06);
        C48274MyR.A00(this.A01, c48274MyR);
        PaymentsDividerView paymentsDividerView = new PaymentsDividerView(this.A00);
        PaymentsDividerView.A00(paymentsDividerView);
        C48274MyR.A00(paymentsDividerView, c48274MyR);
        PaymentsFormFooterView paymentsFormFooterView = new PaymentsFormFooterView(c48274MyR.A00.getContext());
        paymentsFormFooterView.A02.A01.setText(2132029210);
        C48274MyR.A00(paymentsFormFooterView, c48274MyR);
    }

    @Override // p000X.InterfaceC50555OYh
    public MGR ApT() {
        return MGR.NOTE_FORM_CONTROLLER;
    }

    @Override // p000X.InterfaceC50555OYh
    public boolean BVA() {
        return this.A02.A01();
    }

    @Override // p000X.InterfaceC50555OYh
    public void Bfj(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType, String str) {
    }

    @Override // p000X.InterfaceC50555OYh
    public void C1P() {
        Preconditions.checkArgument(this.A02.A01());
        Intent intentA03 = AbstractC76803hP.A03();
        FigEditText figEditText = this.A01;
        Preconditions.checkNotNull(figEditText);
        intentA03.putExtra("extra_note", AbstractC22356AkH.A0p(figEditText));
        intentA03.putExtra("extra_purchase_info_extension_identifier", MLD.A09);
        Bundle bundleA0F = AbstractC44812L6r.A0F(intentA03);
        AbstractC48678NGv abstractC48678NGv = this.A04;
        Preconditions.checkNotNull(abstractC48678NGv);
        AbstractC48678NGv.A00(bundleA0F, abstractC48678NGv);
    }

    @Override // p000X.InterfaceC50555OYh
    public void D0o(C47802MoV c47802MoV) {
        this.A03 = c47802MoV;
    }

    @Override // p000X.InterfaceC50555OYh
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A04 = abstractC48678NGv;
    }
}
