package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentMethodsMessengerPayPreferences;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nvs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49734Nvs implements InterfaceC50534OXh {
    public final /* synthetic */ PaymentMethodsMessengerPayPreferences A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public C49734Nvs(PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences, boolean z, boolean z2) {
        this.A00 = paymentMethodsMessengerPayPreferences;
        this.A02 = z;
        this.A01 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // p000X.InterfaceC50534OXh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CJW(PaymentMethod paymentMethod) {
        boolean z;
        AnonymousClass066.A04(paymentMethod instanceof PaymentCard);
        PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences = this.A00;
        PaymentCard paymentCard = (PaymentCard) paymentMethod;
        boolean z2 = this.A02;
        boolean z3 = this.A01;
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(paymentMethodsMessengerPayPreferences.A0F);
        if (LNY.A00 == null) {
            synchronized (LNY.class) {
                if (LNY.A00 == null) {
                    LNY.A00 = new LNY(c35291fiA09);
                }
            }
        }
        C45075LNs.A06(LNY.A00, "p2p_initiate_edit_card", "p2p_settings");
        if (paymentCard instanceof PartialPaymentCard) {
            throw new IllegalAccessError("Cannot access CommercePaymentEligible for locally constructed PaymentCard");
        }
        if (paymentCard.A09) {
            z = paymentCard.A0D ? false : true;
        }
        CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(PaymentsFlowStep.A2R, NDK.A00(PaymentsFlowName.PAYMENT_SETTINGS), LBG.A0P.analyticsModule);
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation);
        CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(PaymentsDecoratorParams.A01(), null, null, false, false, false, false, false);
        CardFormStyle cardFormStyle = CardFormStyle.P2P_PAY_EDIT;
        PaymentItemType paymentItemType = z ? PaymentItemType.A09 : PaymentItemType.A0C;
        new PaymentsDecoratorParams(paymentsDecoratorAnimation);
        Parcelable.Creator creator = Country.CREATOR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C180158da c180158da = paymentMethodsMessengerPayPreferences.A05;
        AnonymousClass066.A00(c180158da);
        Country countryA00 = c180158da.A00();
        if (countryA00 == null) {
            countryA00 = Country.A01;
        }
        P2pCardFormParams p2pCardFormParams = new P2pCardFormParams(new CardFormCommonParams(countryA00, paymentItemType, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, paymentCard, null, true, false, false), null, z3, !paymentMethodsMessengerPayPreferences.A0D, z2, false);
        Context context = paymentMethodsMessengerPayPreferences.getContext();
        AnonymousClass066.A00(context);
        Preconditions.checkNotNull(context);
        Intent intentA0E = C18N.A0E(context, CardFormActivity.class);
        intentA0E.putExtra("card_form_params", p2pCardFormParams);
        AbstractC10200Or.A06(paymentMethodsMessengerPayPreferences.A1Q(), intentA0E, 6);
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdG() {
    }

    @Override // p000X.InterfaceC50534OXh
    public void CdH(NuxFollowUpAction nuxFollowUpAction, PaymentCard paymentCard, VerificationFollowUpAction verificationFollowUpAction) {
        PaymentMethodsMessengerPayPreferences paymentMethodsMessengerPayPreferences = this.A00;
        C186188pa c186188pa = paymentMethodsMessengerPayPreferences.A04;
        FbUserSession fbUserSession = paymentMethodsMessengerPayPreferences.A01;
        C48108Mts c48108MtsA0A = c186188pa.A0A(AbstractC44810L6p.A04(paymentMethodsMessengerPayPreferences, fbUserSession), paymentMethodsMessengerPayPreferences.mFragmentManager, fbUserSession);
        FbUserSession fbUserSession2 = paymentMethodsMessengerPayPreferences.A01;
        AnonymousClass066.A00(fbUserSession2);
        C48108Mts.A00(fbUserSession2, nuxFollowUpAction, c48108MtsA0A, 2132032932, 2132032931);
        PaymentsPreferenceActivity.A05(paymentMethodsMessengerPayPreferences.A06.A00);
    }
}
