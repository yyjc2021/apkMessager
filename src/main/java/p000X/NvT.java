package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fig.deprecated.button.FigToggleButton;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.ItemFormData;
import com.facebook.payments.form.model.PaymentsFormData;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.text.NumberFormat;

/* loaded from: classes9.dex */
public final class NvT implements InterfaceC50555OYh {
    public Context A00;
    public Intent A01;
    public N1X A02;
    public C47802MoV A03;
    public ItemFormData A04;
    public AbstractC48678NGv A05;

    private PaymentFormEditTextView A00(FormFieldAttributes formFieldAttributes, String str, int i) {
        PaymentFormEditTextView paymentFormEditTextView = new PaymentFormEditTextView(this.A00, null);
        paymentFormEditTextView.setId(i);
        paymentFormEditTextView.setBackgroundResource(C01872._name_removed__res_0x7f180003);
        paymentFormEditTextView.A0Z(formFieldAttributes.A05);
        int i2 = formFieldAttributes.A02.inputType;
        FbAutoCompleteTextView fbAutoCompleteTextView = paymentFormEditTextView.A02;
        fbAutoCompleteTextView.setInputType(i2);
        int i3 = formFieldAttributes.A00;
        if (Integer.MAX_VALUE != i3) {
            paymentFormEditTextView.A0k(i3);
        }
        Context context = paymentFormEditTextView.getContext();
        paymentFormEditTextView.setPadding(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), AbstractC36436HSr.A0A(context.getResources()), context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), 0);
        fbAutoCompleteTextView.addTextChangedListener(new C46461M2t(this, formFieldAttributes, str, i));
        paymentFormEditTextView.A0l(formFieldAttributes.A06);
        return paymentFormEditTextView;
    }

    @Override // p000X.InterfaceC50555OYh
    public /* bridge */ /* synthetic */ void AVo(FbUserSession fbUserSession, C48274MyR c48274MyR, PaymentsFormData paymentsFormData) throws Resources.NotFoundException {
        ItemFormData itemFormData = (ItemFormData) paymentsFormData;
        Preconditions.checkNotNull(itemFormData, "ItemFormData is not set");
        this.A04 = itemFormData;
        this.A01.putExtra("extra_parcelable", itemFormData.A02);
        ItemFormData itemFormData2 = this.A04;
        View[] viewArr = new View[1];
        if (itemFormData2.A03 != null) {
            C38969IdQ c38969IdQ = new C38969IdQ(this.A00);
            ItemFormData itemFormData3 = this.A04;
            Preconditions.checkNotNull(itemFormData3);
            c38969IdQ.A00(itemFormData3.A03);
            viewArr[0] = c38969IdQ;
            c48274MyR.A01(viewArr);
            CustomLinearLayout customLinearLayout = c48274MyR.A00;
            C48274MyR.A00(ECF.A0C(ECH.A06(customLinearLayout), customLinearLayout, C01932._name_removed__res_0x7f1e0740), c48274MyR);
        } else {
            viewArr[0] = A00((FormFieldAttributes) itemFormData2.A04.get(ML6.TITLE), "extra_title", R.id._name_removed__res_0x7f0b08ee);
            c48274MyR.A01(viewArr);
            ImmutableMap immutableMap = this.A04.A04;
            ML6 ml6 = ML6.SUBTITLE;
            if (immutableMap.containsKey(ml6)) {
                C48274MyR.A00(A00((FormFieldAttributes) this.A04.A04.get(ml6), "extra_subtitle", R.id._name_removed__res_0x7f0b08ed), c48274MyR);
            }
        }
        ImmutableMap immutableMap2 = this.A04.A04;
        ML6 ml62 = ML6.PRICE;
        if (immutableMap2.containsKey(ml62)) {
            C48274MyR.A00(A00((FormFieldAttributes) this.A04.A04.get(ml62), "extra_numeric", R.id._name_removed__res_0x7f0b08ec), c48274MyR);
        }
        if (this.A04.A01 > 1) {
            CustomLinearLayout customLinearLayout2 = c48274MyR.A00;
            C48274MyR.A00(ECF.A0C(ECH.A06(customLinearLayout2), customLinearLayout2, C01932._name_removed__res_0x7f1e0740), c48274MyR);
            ItemFormData itemFormData4 = this.A04;
            int i = itemFormData4.A00;
            int i2 = itemFormData4.A01;
            C46372Lyi c46372Lyi = new C46372Lyi(this.A00);
            c46372Lyi.A0E(C01932._name_removed__res_0x7f1e068b);
            c46372Lyi.A06 = AbstractC93764aE.A0P(c46372Lyi, R.id._name_removed__res_0x7f0b0bea);
            c46372Lyi.A03 = (FigToggleButton) AbstractC07540Bh.A02(c46372Lyi, R.id._name_removed__res_0x7f0b067e);
            c46372Lyi.A04 = (FigToggleButton) AbstractC07540Bh.A02(c46372Lyi, R.id._name_removed__res_0x7f0b0a65);
            c46372Lyi.A07 = NumberFormat.getIntegerInstance();
            c46372Lyi.setBackgroundResource(C01872._name_removed__res_0x7f180003);
            Context context = c46372Lyi.getContext();
            c46372Lyi.setPadding(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), AbstractC36436HSr.A0A(context.getResources()), context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), AbstractC36436HSr.A0A(context.getResources()));
            c46372Lyi.A05 = new C47801MoU(this);
            Preconditions.checkArgument(1 <= i2);
            c46372Lyi.A02 = 1;
            c46372Lyi.A00 = i;
            c46372Lyi.A01 = i2;
            ViewOnClickListenerC48815NbS.A01(c46372Lyi.A03, c46372Lyi, 43);
            ViewOnClickListenerC48815NbS.A01(c46372Lyi.A04, c46372Lyi, 44);
            C46372Lyi.A00(c46372Lyi);
            C48274MyR.A00(c46372Lyi, c48274MyR);
            CustomLinearLayout customLinearLayout3 = c48274MyR.A00;
            C48274MyR.A00(ECF.A0C(ECH.A06(customLinearLayout3), customLinearLayout3, C01932._name_removed__res_0x7f1e0738), c48274MyR);
        }
    }

    @Override // p000X.InterfaceC50555OYh
    public MGR ApT() {
        return MGR.ITEM_FORM_CONTROLLER;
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
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_activity_result_data", this.A01);
        AbstractC48678NGv abstractC48678NGv = this.A05;
        Preconditions.checkNotNull(abstractC48678NGv);
        AbstractC48678NGv.A00(bundleA0G, abstractC48678NGv);
    }

    @Override // p000X.InterfaceC50555OYh
    public void D0o(C47802MoV c47802MoV) {
        this.A03 = c47802MoV;
    }

    @Override // p000X.InterfaceC50555OYh
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A05 = abstractC48678NGv;
    }
}
