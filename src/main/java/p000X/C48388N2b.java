package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.N2b */
/* loaded from: classes9.dex */
public final class C48388N2b {
    public Activity A00;
    public Context A01;
    public C35291fi A02;
    public C0NH A03;
    public InterfaceC76673fl A04;
    public C46974MYt A05;
    public N2D A06;
    public NjG A07;
    public ND2 A08;
    public C6UO A09;
    public NjN A0A;
    public InterfaceC50534OXh A0B;
    public C48184MvV A0C;
    public C06I A0D;
    public ListenableFuture A0E;
    public ListenableFuture A0F;
    public ListenableFuture A0G;
    public Executor A0H;
    public InterfaceC12750aj A0I;

    public static void A00(Country country, C48388N2b c48388N2b, String str) {
        C48184MvV c48184MvV = c48388N2b.A0C;
        Fragment fragment = c48184MvV.A00;
        ND2 nd2 = c48388N2b.A08;
        Context context = c48388N2b.A01;
        boolean z = c48184MvV.A07;
        if (fragment != null) {
            AbstractC10200Or.A04(ND2.A00(context, country, nd2, null, str, z), fragment, 50);
        } else {
            AbstractC10200Or.A06(c48388N2b.A00, ND2.A00(context, country, nd2, null, str, z), 50);
        }
    }

    public void A01(Intent intent, FbUserSession fbUserSession, int i, int i2) {
        InterfaceC50534OXh interfaceC50534OXh = this.A0B;
        if (interfaceC50534OXh != null) {
            if (i == 50 || i == 1000 || i == 1001) {
                if (i2 != -1) {
                    if (i2 == 0) {
                        interfaceC50534OXh.CdG();
                    }
                } else if (intent != null) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("selected_payment_method");
                    Parcelable parcelableExtra2 = intent.getParcelableExtra("partial_payment_card");
                    Parcelable parcelableExtra3 = intent.getParcelableExtra("verification_follow_up_action");
                    if (parcelableExtra2 == null && parcelableExtra == null) {
                        return;
                    }
                    C1E6.A0E(new C49933O4s(5, parcelableExtra2, parcelableExtra3, this, fbUserSession, parcelableExtra), this.A0F, this.A0H);
                }
            }
        }
    }

    public void A02(FbUserSession fbUserSession, InterfaceC50534OXh interfaceC50534OXh, C48184MvV c48184MvV) {
        String str;
        this.A0C = c48184MvV;
        this.A0B = interfaceC50534OXh;
        this.A0F = this.A07.A01(fbUserSession);
        C48184MvV c48184MvV2 = this.A0C;
        if (c48184MvV2.A04 == MH2.NEW) {
            str = c48184MvV2.A06;
        } else {
            PaymentCard paymentCard = c48184MvV2.A03;
            str = c48184MvV2.A06;
            if (paymentCard != null) {
                if (!paymentCard.BRL() && paymentCard.Bck()) {
                    this.A0B.CJW(paymentCard);
                    return;
                }
                C45075LNs.A06(C45066LNj.A00(this.A02), "p2p_initiate_edit_card", this.A0C.A02.analyticsModule);
                CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(PaymentsFlowStep.A2R, AbstractC47321Mg9.A00(this.A09.A00, null), this.A0C.A02.analyticsModule);
                CardFormStyle cardFormStyle = CardFormStyle.P2P_PAY_EDIT;
                PaymentItemType paymentItemType = PaymentItemType.A0C;
                PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, null, null, null, null, null, false);
                CardFormStyleParams cardFormStyleParams = new CardFormStyleParams();
                cardFormStyleParams.title = null;
                cardFormStyleParams.saveButtonText = null;
                cardFormStyleParams.paymentsDecoratorParams = paymentsDecoratorParams;
                cardFormStyleParams.showDeleteButton = false;
                cardFormStyleParams.showSubmitButton = false;
                cardFormStyleParams.hidePaymentsFormFooterView = false;
                cardFormStyleParams.hideLoadingState = false;
                cardFormStyleParams.hideCardIcon = false;
                cardFormStyleParams.enableHubTitleBar = false;
                cardFormStyleParams.shouldStripPadding = false;
                cardFormStyleParams.showCardholderNameField = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Parcelable.Creator creator = Country.CREATOR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Country country = this.A0C.A01;
                if (country == null) {
                    country = Country.A01;
                }
                P2pCardFormParams p2pCardFormParams = new P2pCardFormParams(new CardFormCommonParams(country, paymentItemType, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, paymentCard, null, true, false, false), null, false, false, false, !LBG.A0P.equals(r1.A02));
                Context context = this.A01;
                Preconditions.checkNotNull(context);
                Intent intentA0E = C18N.A0E(context, CardFormActivity.class);
                intentA0E.putExtra("card_form_params", p2pCardFormParams);
                Fragment fragment = this.A0C.A00;
                C070909i c070909iA06 = this.A0D.A06();
                if (fragment == null) {
                    c070909iA06.A0A(this.A00, intentA0E, 1001);
                    return;
                } else {
                    c070909iA06.A0D(intentA0E, this.A0C.A00, 1001);
                    return;
                }
            }
            if (c48184MvV2.A02 == LBG.A0K) {
                ImmutableList immutableList = c48184MvV2.A05;
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    PaymentCard paymentCard2 = (PaymentCard) it.next();
                    if (paymentCard2 instanceof PartialPaymentCard) {
                        throw new IllegalAccessError("Cannot access IsDefaultReceiving for locally constructed PaymentCard");
                    }
                    if (!paymentCard2.A0A) {
                        builderA0x.add((Object) paymentCard2);
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                C4GG it2 = immutableListBuild.iterator();
                while (it2.hasNext()) {
                    PaymentCard paymentCard3 = (PaymentCard) it2.next();
                    if (paymentCard3 instanceof PartialPaymentCard) {
                        throw new IllegalAccessError("Cannot access PersonaTransferEligible for locally constructed PaymentCard");
                    }
                    if (paymentCard3.A0D) {
                        builderA0x2.add((Object) paymentCard3);
                    }
                }
                if (!builderA0x2.build().isEmpty()) {
                    C45075LNs.A06(C45066LNj.A00(this.A02), "p2p_initiate_select_card", this.A0C.A02.analyticsModule);
                }
            }
        }
        if (AbstractC85763z2.A02(this.A0E)) {
            this.A0E.cancel(true);
        }
        NjN njN = this.A0A;
        C2AH c2ahA00 = L7T.A00(njN.A07(fbUserSession, null), njN, 44);
        this.A0E = c2ahA00;
        C1E6.A0E(new C49924O4j(this, fbUserSession, str, 2), c2ahA00, this.A0H);
    }
}
