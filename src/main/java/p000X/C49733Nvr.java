package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.messenger.core.prefs.method.verification.PaymentMethodVerificationHostActivity;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.paymentmethods.model.PaymentMethod;

/* renamed from: X.Nvr */
/* loaded from: classes9.dex */
public final class C49733Nvr implements InterfaceC50534OXh {

    /* renamed from: $t */
    public final int f2947$t;
    public final Object A00;

    public C49733Nvr(Object obj, int i) {
        this.f2947$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50534OXh
    public void CJW(PaymentMethod paymentMethod) {
        if (this.f2947$t != 0) {
            AbstractC44814L6t.A1B((FbFragmentActivity) this.A00);
        } else {
            C18N.A0I(((PaymentMethodsMessengerPayPreferences) this.A00).A0E).DBR("com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences", "A card already verified event received when verifying a non-verified P2P card");
        }
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdG() {
        if (this.f2947$t != 0) {
            AbstractC44814L6t.A1B((FbFragmentActivity) this.A00);
        }
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdH(NuxFollowUpAction nuxFollowUpAction, PaymentCard paymentCard, VerificationFollowUpAction verificationFollowUpAction) {
        int i;
        int i2;
        int i3 = this.f2947$t;
        Object obj = this.A00;
        if (i3 == 0) {
            PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences = (PaymentMethodsMessengerPayPreferences) obj;
            C186188pa c186188pa = paymentMethodsMessengerPayPreferences.A04;
            FbUserSession fbUserSession = paymentMethodsMessengerPayPreferences.A01;
            C48108Mts c48108MtsA0A = c186188pa.A0A(AbstractC44810L6p.A04(paymentMethodsMessengerPayPreferences, fbUserSession), paymentMethodsMessengerPayPreferences.mFragmentManager, fbUserSession);
            FbUserSession fbUserSession2 = paymentMethodsMessengerPayPreferences.A01;
            AnonymousClass066.A00(fbUserSession2);
            C48108Mts.A00(fbUserSession2, nuxFollowUpAction, c48108MtsA0A, 2132032932, 2132032931);
            PaymentsPreferenceActivity.A05(paymentMethodsMessengerPayPreferences.A06.A00);
            return;
        }
        PaymentMethodVerificationHostActivity paymentMethodVerificationHostActivity = (PaymentMethodVerificationHostActivity) obj;
        paymentMethodVerificationHostActivity.A06 = nuxFollowUpAction;
        if (verificationFollowUpAction != null) {
            String str = verificationFollowUpAction.A02;
            if (!AbstractC29281Ij.A09(str) && "chain".equals(str) && !AbstractC29281Ij.A09(verificationFollowUpAction.A01) && !AbstractC29281Ij.A09(verificationFollowUpAction.A00)) {
                C186188pa c186188pa2 = (C186188pa) paymentMethodVerificationHostActivity.A03.get();
                FbUserSession fbUserSession3 = paymentMethodVerificationHostActivity.A02;
                AnonymousClass066.A00(fbUserSession3);
                C48108Mts c48108MtsA0A2 = c186188pa2.A0A(paymentMethodVerificationHostActivity, paymentMethodVerificationHostActivity.BH4(), fbUserSession3);
                FbUserSession fbUserSession4 = paymentMethodVerificationHostActivity.A02;
                AnonymousClass066.A00(fbUserSession4);
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(c48108MtsA0A2.A00);
                c37893HzjA0T.A03(2132031443);
                c37893HzjA0T.A0A(verificationFollowUpAction.A01);
                c37893HzjA0T.A08(new DialogInterfaceOnClickListenerC48741NQe(5, fbUserSession4, verificationFollowUpAction, c48108MtsA0A2), verificationFollowUpAction.A00);
                c37893HzjA0T.A04(new NQZ(nuxFollowUpAction, c48108MtsA0A2, 8), 2132021593);
                DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA0T.A00();
                dialogC37024HhJA00.setOnCancelListener(new NQT(nuxFollowUpAction, c48108MtsA0A2, 2));
                dialogC37024HhJA00.show();
                return;
            }
        }
        if (paymentMethodVerificationHostActivity.A06.A01) {
            int iOrdinal = ((LBG) paymentMethodVerificationHostActivity.getIntent().getSerializableExtra("payment_flow_type")).ordinal();
            if (iOrdinal == 15) {
                i = 2132031443;
                i2 = 2132031442;
            } else if (iOrdinal != 16) {
                i = 2132032932;
                i2 = 2132032931;
            }
            PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(paymentMethodVerificationHostActivity.getString(i), paymentMethodVerificationHostActivity.getString(i2), paymentMethodVerificationHostActivity.getString(2132021612), null);
            paymentsConfirmDialogFragmentA06.A00 = paymentMethodVerificationHostActivity.A0G;
            paymentsConfirmDialogFragmentA06.A0x(paymentMethodVerificationHostActivity.BH4(), "card_added_confirm_dialog");
            return;
        }
        PaymentMethodVerificationHostActivity.A1E(paymentMethodVerificationHostActivity);
    }
}
