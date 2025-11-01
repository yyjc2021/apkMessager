package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.confirmation.ConfirmationCommonParams;
import com.facebook.payments.confirmation.ConfirmationCommonParamsCore;
import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.receipt.PaymentsReceiptActivity;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.util.HashSet;

/* renamed from: X.Nuo */
/* loaded from: classes9.dex */
public final class C49704Nuo implements InterfaceC50533OXg {
    public Context A00;
    public ViewerContext A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public InterfaceC76673fl A07;
    public C47307Mfu A08;
    public NOr A09;
    public AbstractC48678NGv A0A;

    private void A00(PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData) {
        if (paymentsLoggingSessionData != null) {
            ((NMB) this.A05.get()).A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_click");
        }
    }

    @Override // p000X.InterfaceC50533OXg
    /* renamed from: A01 */
    public void BPw(FbUserSession fbUserSession, SimpleConfirmationData simpleConfirmationData) {
        ConfirmationCommonParams confirmationCommonParams = simpleConfirmationData.A00;
        ConfirmationCommonParamsCore confirmationCommonParamsCore = confirmationCommonParams.A02;
        PaymentItemType paymentItemType = confirmationCommonParamsCore.A06;
        if (confirmationCommonParamsCore.A0A) {
            if (simpleConfirmationData.A01.contains(MGl.ACTIVATE_SECURITY_PIN)) {
                return;
            }
            MXN mxn = (MXN) this.A02.get();
            Context context = this.A00;
            PaymentsLoggingSessionData paymentsLoggingSessionData = confirmationCommonParams.A02.A05;
            Intent intentA00 = mxn.A00(context, fbUserSession, paymentsLoggingSessionData, paymentItemType);
            if (intentA00 != null) {
                A00(PaymentsFlowStep.A0Z, paymentsLoggingSessionData);
                AbstractC10200Or.A09(context, intentA00);
            }
        }
    }

    public void A02(L6L l6l, SimpleConfirmationData simpleConfirmationData) {
        AbstractC48678NGv abstractC48678NGv;
        Intent intentA1A;
        String str;
        MGl mGlAfs = l6l.Afs();
        int iOrdinal = mGlAfs.ordinal();
        if (iOrdinal == 5) {
            C49710Nuu c49710Nuu = (C49710Nuu) l6l;
            PaymentItemType paymentItemType = c49710Nuu.A00;
            if (paymentItemType == PaymentItemType.A0B && ((str = c49710Nuu.A01) == null || str.equals(ConstantsKt.CAMERA_ID_FRONT))) {
                ((GSD) this.A04.get()).A05(this.A00, C33651cP.A11);
                return;
            }
            if (AbstractC47329MgH.A00(C18N.A0v(C1CO.A08(), 36873462476046398L)).contains(paymentItemType.mValue)) {
                String str2 = c49710Nuu.A03;
                Preconditions.checkNotNull(str2);
                ((GSD) this.A04.get()).A05(this.A00, str2);
                return;
            }
            if (!(!AbstractC47329MgH.A00(C18N.A0v(C1CO.A08(), 36873462473162811L)).contains(paymentItemType.mValue))) {
                Uri uriA08 = AbstractC44815L6u.A08(this.A03, StringFormatUtil.formatStrLocaleSafe("https://facebook.com/settings?tab=payments&id=%s", c49710Nuu.A01));
                if (uriA08 != null) {
                    this.A0A.A03(AbstractC93734aB.A0C().setData(uriA08.buildUpon().build()));
                    return;
                }
                return;
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            SY0 sy0A00 = paymentItemType.A00();
            C2N6.A07(sy0A00, "paymentModulesClient");
            String str3 = c49710Nuu.A01;
            C2N6.A07(str3, "productId");
            ReceiptComponentControllerParams receiptComponentControllerParams = new ReceiptComponentControllerParams(sy0A00, null, str3, hashSetA0x);
            PaymentsDecoratorParams.A01();
            ReceiptCommonParams receiptCommonParams = new ReceiptCommonParams(new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, PaymentsTitleBarStyle.A05, PaymentsTitleBarTitleStyle.A03, null, null, null, false), receiptComponentControllerParams, null);
            abstractC48678NGv = this.A0A;
            intentA1A = PaymentsReceiptActivity.A1A(this.A00, this.A01, receiptCommonParams);
        } else {
            if (iOrdinal == 0) {
                ConfirmationCommonParamsCore confirmationCommonParamsCore = simpleConfirmationData.A00.A02;
                PaymentsLoggingSessionData paymentsLoggingSessionData = confirmationCommonParamsCore.A05;
                PaymentItemType paymentItemType2 = confirmationCommonParamsCore.A06;
                if (!NOr.A01()) {
                    A00(PaymentsFlowStep.A0a, paymentsLoggingSessionData);
                    AbstractC48678NGv abstractC48678NGv2 = this.A0A;
                    Context context = this.A00;
                    C48205Mvu c48205Mvu = new C48205Mvu(EnumC46577MGe.A06);
                    c48205Mvu.A0F = true;
                    c48205Mvu.A09 = paymentsLoggingSessionData;
                    c48205Mvu.A0A = paymentItemType2;
                    abstractC48678NGv2.A04(AbstractC44812L6r.A08(context, c48205Mvu), 1);
                    return;
                }
                A00(PaymentsFlowStep.A1P, paymentsLoggingSessionData);
                C0M4 c0m4 = C95914eP.A07().A02.A00;
                if (paymentsLoggingSessionData == null) {
                    c0m4.get();
                } else {
                    c0m4.get();
                    C24750yX.A0G(this.A00, 0);
                }
                Intent data = AbstractC93734aB.A0C().setData(AbstractC93734aB.A0H("fb-messenger://payments/settings"));
                if (data != null) {
                    this.A0A.A02(data);
                    return;
                }
                return;
            }
            if (iOrdinal != 1) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mGlAfs, "Unsupported ", AnonymousClass001.A0k()));
            }
            abstractC48678NGv = this.A0A;
            intentA1A = ((HQV) this.A06.get()).Au8(this.A00, ((C49709Nut) l6l).A01);
        }
        abstractC48678NGv.A02(intentA1A);
    }

    @Override // p000X.InterfaceC50533OXg
    public /* bridge */ /* synthetic */ void Buq(FbUserSession fbUserSession, ConfirmationData confirmationData, L6L l6l) {
        A02(l6l, (SimpleConfirmationData) confirmationData);
    }

    @Override // p000X.InterfaceC50533OXg
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A0A = abstractC48678NGv;
    }
}
