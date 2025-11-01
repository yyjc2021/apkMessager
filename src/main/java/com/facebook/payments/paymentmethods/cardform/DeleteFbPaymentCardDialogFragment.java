package com.facebook.payments.paymentmethods.cardform;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import p000X.AbstractC165617oR;
import p000X.AbstractC48678NGv;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C271818c;
import p000X.C46842MSk;
import p000X.C47959MrA;
import p000X.G5D;
import p000X.NMB;
import p000X.OUO;

/* loaded from: classes9.dex */
public class DeleteFbPaymentCardDialogFragment extends ConfirmActionDialogFragment implements OUO {
    public CardFormParams A00;
    public AbstractC48678NGv A01;
    public C46842MSk A02;
    public final C0M4 A03 = C271818c.A00(132002);

    public static DeleteFbPaymentCardDialogFragment A06(CardFormParams cardFormParams, FbPaymentCard fbPaymentCard, int i, int i2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_fb_payment_card", fbPaymentCard);
        bundleA0G.putParcelable("extra_card_form_style", cardFormParams);
        bundleA0G.putInt("extra_message_res_id", i);
        bundleA0G.putInt("extra_remove_message_res_id", i2);
        DeleteFbPaymentCardDialogFragment deleteFbPaymentCardDialogFragment = new DeleteFbPaymentCardDialogFragment();
        deleteFbPaymentCardDialogFragment.setArguments(bundleA0G);
        return deleteFbPaymentCardDialogFragment;
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        G5D g5d = new G5D(getString(requireArguments().getInt("extra_remove_message_res_id")), getString(2132019801));
        g5d.A03 = getString(requireArguments().getInt("extra_message_res_id"));
        g5d.A05 = false;
        super.A00 = new ConfirmActionParams(g5d);
        NMB nmb = (NMB) this.A03.get();
        CardFormCommonParams cardFormCommonParamsAeC = this.A00.AeC();
        nmb.A02(null, PaymentsFlowStep.A1p, cardFormCommonParamsAeC.cardFormAnalyticsParams.paymentsLoggingSessionData, cardFormCommonParamsAeC.paymentItemType);
        return super.A0y(bundle);
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment
    public void A1R() {
        A0z();
        ((NMB) this.A03.get()).A04(PaymentsFlowStep.A1p, this.A00.AeC().cardFormAnalyticsParams.paymentsLoggingSessionData, "payflows_cancel");
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment
    public void A1S() {
        ((NMB) this.A03.get()).A04(PaymentsFlowStep.A1p, this.A00.AeC().cardFormAnalyticsParams.paymentsLoggingSessionData, "payflows_click");
        Parcelable parcelable = requireArguments().getParcelable("extra_fb_payment_card");
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("extra_mutation", "action_delete_payment_card");
        bundleA0G.putParcelable("extra_fb_payment_card", parcelable);
        this.A01.A05(new C47959MrA(bundleA0G, C0RG.A0C));
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A01 = abstractC48678NGv;
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-679870932);
        super.onCreate(bundle);
        this.A02 = (C46842MSk) AbstractC165617oR.A0l(this, 132052);
        this.A00 = (CardFormParams) requireArguments().getParcelable("extra_card_form_style");
        C0DX.A08(-1461445917, iA02);
    }
}
