package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionData;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionPaymentMethod;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.CreditCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentOption;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N3y {
    public boolean A00 = false;

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A08() {
        boolean z;
        C48205Mvu c48205Mvu;
        Bundle bundleA0G;
        String str;
        String str2;
        String strA0k;
        if (this instanceof C46348Lxe) {
            return ((C46348Lxe) this).A03.A08();
        }
        if (!(this instanceof C46350Lxg)) {
            return AbstractC76803hP.A0E(true);
        }
        C46350Lxg c46350Lxg = (C46350Lxg) this;
        PaymentMethod paymentMethod = c46350Lxg.A08;
        AbstractC93744aC.A17(c46350Lxg.A00);
        if (paymentMethod instanceof FbPaymentCard) {
            FbPaymentCard fbPaymentCard = (FbPaymentCard) paymentMethod;
            if (fbPaymentCard.BbK()) {
                boolean z2 = fbPaymentCard instanceof CreditCard;
                if (z2 || (fbPaymentCard instanceof PaymentCard)) {
                    if (z2) {
                        str2 = ((CreditCard) fbPaymentCard).A01;
                        strA0k = fbPaymentCard.AvQ();
                    } else {
                        PaymentCard paymentCard = (PaymentCard) fbPaymentCard;
                        str2 = paymentCard.A07;
                        strA0k = AbstractC10760Rg.A0k(paymentCard.A05, " \u2022 ", fbPaymentCard.AvQ());
                    }
                    c46350Lxg.A0E = C18N.A0f();
                    c48205Mvu = new C48205Mvu(EnumC46577MGe.A08);
                    bundleA0G = C18N.A0G();
                    C06D.A02(str2);
                    C06D.A02(str2);
                    bundleA0G.putString("CREDENTIAL_ID", str2);
                    bundleA0G.putString("CARD_INFO", strA0k);
                    bundleA0G.putString("AUTH_PURPOSE", "SECURITY_ALL");
                    bundleA0G.putString("PAYMENT_TYPE", PaymentItemType.A0C.mValue);
                    AbstractC47407Mhc.A00(bundleA0G);
                    str = "CSC";
                    c48205Mvu.A0C = str;
                    c48205Mvu.A03 = bundleA0G;
                    PaymentPinParams paymentPinParams = new PaymentPinParams(c48205Mvu);
                    c46350Lxg.A0N.get();
                    AbstractC10200Or.A04(PaymentPinV2Activity.A1A(c46350Lxg.A00, paymentPinParams), c46350Lxg.A01, 54);
                    return c46350Lxg.A0E;
                }
                z = true;
            } else {
                boolean z3 = paymentMethod instanceof PayPalBillingAgreement;
                if (z3) {
                    PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) paymentMethod;
                    if (payPalBillingAgreement.A05) {
                        c46350Lxg.A0E = C18N.A0f();
                        c48205Mvu = new C48205Mvu(EnumC46577MGe.A08);
                        bundleA0G = C18N.A0G();
                        String str3 = payPalBillingAgreement.A01;
                        C06D.A02(str3);
                        C06D.A02(str3);
                        bundleA0G.putString("CREDENTIAL_ID", str3);
                        bundleA0G.putString("AUTH_PURPOSE", "SECURITY_ALL");
                        String str4 = payPalBillingAgreement.A02;
                        C06D.A02(str4);
                        C06D.A02(str4);
                        bundleA0G.putString("PAYPAL_LOGIN_URL", str4);
                        bundleA0G.putString("PAYMENT_TYPE", PaymentItemType.A0C.mValue);
                        AbstractC47407Mhc.A00(bundleA0G);
                        str = "PAYPAL_ACCESS_TOKEN";
                        c48205Mvu.A0C = str;
                        c48205Mvu.A03 = bundleA0G;
                        PaymentPinParams paymentPinParams2 = new PaymentPinParams(c48205Mvu);
                        c46350Lxg.A0N.get();
                        AbstractC10200Or.A04(PaymentPinV2Activity.A1A(c46350Lxg.A00, paymentPinParams2), c46350Lxg.A01, 54);
                        return c46350Lxg.A0E;
                    }
                }
                if (z3) {
                    PayPalBillingAgreement payPalBillingAgreement2 = (PayPalBillingAgreement) paymentMethod;
                    if (BigDecimal.ZERO.compareTo(c46350Lxg.A05.A00().A01.setScale(2, 6)) != 0) {
                        AbstractC10200Or.A04(C46350Lxg.A00(c46350Lxg, payPalBillingAgreement2), c46350Lxg.A01, 52);
                        SettableFuture settableFutureA0f = C18N.A0f();
                        c46350Lxg.A0F = settableFutureA0f;
                        return settableFutureA0f;
                    }
                    z = false;
                } else {
                    z = true;
                }
            }
        }
        return AbstractC76803hP.A0E(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x00e8, code lost:
    
        if (r10.BN0().size() >= p000X.ECH.A00(r10.BN0().contains(r7) ? 1 : 0)) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A09(FbUserSession fbUserSession, String str) {
        MG4 mg4;
        if (this instanceof C46348Lxe) {
            C46348Lxe c46348Lxe = (C46348Lxe) this;
            if ("REQUEST".equals(str) || !(c46348Lxe.A03.A08 instanceof PaymentCard)) {
                return c46348Lxe.A03.A09(fbUserSession, str);
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            MH2 mh2 = MH2.VERIFY;
            c46348Lxe.A00.getString(2132017998);
            C46348Lxe.A00(fbUserSession, c46348Lxe, new C49735Nvt(fbUserSession, c46348Lxe, settableFutureA0f, str), mh2);
            return settableFutureA0f;
        }
        if (this instanceof C46347Lxd) {
            C4GG it = ((C46347Lxd) this).A01.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                ImmutableList immutableListA0d = ht4A0V.A0d(GraphQLStringDefUtil.A00(), "GraphQLPeerToPeerPaymentAction", 1503093179);
                if (immutableListA0d == null || immutableListA0d.contains(str)) {
                    if (ht4A0V.getBooleanValue(1991481633)) {
                        mg4 = MG4.FORCE_EXIT;
                        break;
                    }
                }
            }
            mg4 = MG4.SUCCESS;
        } else if (this instanceof C46350Lxg) {
            C46350Lxg c46350Lxg = (C46350Lxg) this;
            if (!"REQUEST".equals(str)) {
                PaymentMethod paymentMethod = c46350Lxg.A08;
                if (paymentMethod instanceof FbPaymentCard) {
                    FbPaymentCard fbPaymentCard = (FbPaymentCard) paymentMethod;
                    ImmutableList immutableListBN0 = fbPaymentCard.BN0();
                    VerifyField verifyField = VerifyField.CSC;
                    if (immutableListBN0.contains(verifyField)) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        if (mobileConfigUnsafeContext.AcD(C1DO.A0A, 2342153521735532940L)) {
                            double dAkJ = mobileConfigUnsafeContext.AkJ(37154937451905089L);
                            Parcelable.Creator creator = CurrencyAmount.CREATOR;
                            if (c46350Lxg.A05.A00().compareTo(new CurrencyAmount(c46350Lxg.A05.A00().A00, new BigDecimal(dAkJ))) <= 0) {
                            }
                        }
                        PaymentItemType paymentItemType = PaymentItemType.A0C;
                        String string = paymentItemType.toString();
                        CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams(PaymentsFlowStep.A2R, NDK.A00(PaymentsFlowName.P2P), string);
                        PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
                        new PaymentsDecoratorParams(paymentsDecoratorAnimation);
                        CardFormStyleParams cardFormStyleParams = new CardFormStyleParams(PaymentsDecoratorParams.A01(), null, c46350Lxg.A00.getString(2132035136), false, false, false, false, false);
                        CardFormStyle cardFormStyle = CardFormStyle.SIMPLE;
                        new PaymentsDecoratorParams(paymentsDecoratorAnimation);
                        Country country = Country.A01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        CardFormCommonParams cardFormCommonParams = new CardFormCommonParams(country, paymentItemType, cardFormAnalyticsParams, cardFormStyle, cardFormStyleParams, fbPaymentCard, null, true, false, false);
                        Context context = c46350Lxg.A00;
                        Preconditions.checkNotNull(context);
                        Intent intentA0E = C18N.A0E(context, CardFormActivity.class);
                        intentA0E.putExtra("card_form_params", cardFormCommonParams);
                        AbstractC10200Or.A04(intentA0E, c46350Lxg.A01, 51);
                        SettableFuture settableFutureA0f2 = C18N.A0f();
                        c46350Lxg.A0G = settableFutureA0f2;
                        return settableFutureA0f2;
                    }
                } else {
                    if (paymentMethod instanceof PayPalBillingAgreement) {
                        C46350Lxg.A06(c46350Lxg, (PayPalBillingAgreement) paymentMethod);
                        SettableFuture settableFutureA0f22 = C18N.A0f();
                        c46350Lxg.A0G = settableFutureA0f22;
                        return settableFutureA0f22;
                    }
                    if (c46350Lxg.A08 == null) {
                        if (c46350Lxg.A06 != null && !c46350Lxg.A0A.isEmpty()) {
                            c46350Lxg.A0G = C18N.A0f();
                            if (c46350Lxg.A0A.size() == 1) {
                                c46350Lxg.A06.A00((String) C18N.A0p(c46350Lxg.A09));
                            } else {
                                ArrayList arrayListA01 = C46350Lxg.A01(c46350Lxg);
                                NQZ nqz = new NQZ(fbUserSession, c46350Lxg, 6);
                                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(c46350Lxg.A00);
                                c37893HzjA0T.A0B(c46350Lxg.A0M.getString(2132020063));
                                CharSequence[] charSequenceArr = (CharSequence[]) arrayListA01.toArray(new CharSequence[arrayListA01.size()]);
                                JXT jxt = ((C41804Jnv) c37893HzjA0T).A01;
                                jxt.A0L = charSequenceArr;
                                jxt.A04 = nqz;
                                jxt.A01 = c46350Lxg.A0L;
                                c37893HzjA0T.A01();
                            }
                            return c46350Lxg.A0G;
                        }
                        mg4 = MG4.FAILURE;
                    }
                }
            }
            mg4 = MG4.SUCCESS;
        } else {
            if (this instanceof C46349Lxf) {
                C46349Lxf c46349Lxf = (C46349Lxf) this;
                if (!"REQUEST".equals(str)) {
                    c46349Lxf.A0A = C18N.A0f();
                    if (c46349Lxf.A0D) {
                        C46349Lxf.A01(fbUserSession, c46349Lxf);
                    } else {
                        ListenableFuture listenableFutureA00 = C46349Lxf.A00(fbUserSession, c46349Lxf);
                        if (listenableFutureA00 != null) {
                            C1E6.A0E(L9u.A00(fbUserSession, c46349Lxf, 29), listenableFutureA00, c46349Lxf.A0C);
                        }
                        mg4 = MG4.FAILURE;
                    }
                    return c46349Lxf.A0A;
                }
            }
            mg4 = MG4.SUCCESS;
        }
        return new C1FJ(mg4);
    }

    public void A0A(int i, int i2, Intent intent) {
        PaymentMethod paymentMethod;
        if (this instanceof C46348Lxe) {
            C46348Lxe c46348Lxe = (C46348Lxe) this;
            FbUserSession fbUserSessionA0F = ECI.A0F(c46348Lxe.A02);
            if (i == 1000 || i == 1001) {
                c46348Lxe.A07.A01(intent, fbUserSessionA0F, i, i2);
                return;
            }
            switch (i) {
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                case 51:
                case 52:
                case 53:
                case 54:
                    c46348Lxe.A03.A0A(i, i2, intent);
                    break;
            }
            return;
        }
        if (this instanceof C46350Lxg) {
            C46350Lxg c46350Lxg = (C46350Lxg) this;
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c46350Lxg.A00);
            if (i == 50) {
                if (i2 != -1 || intent == null) {
                    SettableFuture settableFuture = c46350Lxg.A0G;
                    if (settableFuture != null) {
                        settableFuture.set(MG4.CANCELLED);
                        return;
                    }
                    return;
                }
                if (!((N3y) c46350Lxg).A00 || (paymentMethod = (PaymentMethod) intent.getParcelableExtra("selected_payment_method")) == null) {
                    return;
                }
                String id = paymentMethod.getId();
                ImmutableList immutableList = c46350Lxg.A0B;
                if (immutableList != null) {
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        if (((PaymentOption) it.next()).getId().equals(id)) {
                            C46350Lxg.A03(fbUserSessionA0N, c46350Lxg, paymentMethod);
                            return;
                        }
                    }
                }
                c46350Lxg.A0I(fbUserSessionA0N, paymentMethod);
                return;
            }
            if (i != 51) {
                if (i == 52) {
                    if (i2 == -1) {
                        MYY myy = c46350Lxg.A03;
                        PaypalFundingOptionData paypalFundingOptionData = (PaypalFundingOptionData) intent.getParcelableExtra("funding_option_id");
                        PayPalBillingAgreement payPalBillingAgreement = (PayPalBillingAgreement) c46350Lxg.A08;
                        PaypalFundingOptionPaymentMethod paypalFundingOptionPaymentMethod = new PaypalFundingOptionPaymentMethod();
                        paypalFundingOptionPaymentMethod.A00 = paypalFundingOptionData;
                        paypalFundingOptionPaymentMethod.A01 = payPalBillingAgreement;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        myy.A01(paypalFundingOptionPaymentMethod);
                    }
                    SettableFuture settableFuture2 = c46350Lxg.A0F;
                    if (settableFuture2 != null) {
                        ECG.A1S(settableFuture2, i2 == -1);
                        c46350Lxg.A0F = null;
                        return;
                    }
                    return;
                }
                if (i != 53) {
                    if (i == 54) {
                        SettableFuture settableFuture3 = c46350Lxg.A0E;
                        if (settableFuture3 != null) {
                            ECG.A1S(settableFuture3, -1 == i2);
                            c46350Lxg.A0E = null;
                        }
                        c46350Lxg.A0J = false;
                        C46350Lxg.A02(fbUserSessionA0N, c46350Lxg);
                        return;
                    }
                    return;
                }
                if (i2 == -1) {
                    PaypalFundingOptionData paypalFundingOptionData2 = (PaypalFundingOptionData) intent.getParcelableExtra("funding_option_id");
                    PayPalBillingAgreement payPalBillingAgreement2 = (PayPalBillingAgreement) c46350Lxg.A08;
                    PaypalFundingOptionPaymentMethod paypalFundingOptionPaymentMethod2 = new PaypalFundingOptionPaymentMethod();
                    paypalFundingOptionPaymentMethod2.A00 = paypalFundingOptionData2;
                    paypalFundingOptionPaymentMethod2.A01 = payPalBillingAgreement2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C46350Lxg.A03(fbUserSessionA0N, c46350Lxg, paypalFundingOptionPaymentMethod2);
                }
            }
            SettableFuture settableFuture4 = c46350Lxg.A0G;
            if (settableFuture4 != null) {
                settableFuture4.set(i2 == -1 ? MG4.SUCCESS : MG4.CANCELLED);
                c46350Lxg.A0G = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(View view, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        FbTextView fbTextView;
        CurrencyAmount currencyAmountA01;
        if (this instanceof C46348Lxe) {
            ((C46348Lxe) this).A03.A0B(view, p2pPaymentConfig, p2pPaymentData);
            return;
        }
        if (this instanceof C46350Lxg) {
            C46350Lxg c46350Lxg = (C46350Lxg) this;
            M2C m2c = (M2C) view;
            AbstractC93744aC.A17(c46350Lxg.A00);
            PaymentMethod paymentMethod = c46350Lxg.A08;
            if (!AbstractC85763z2.A02(c46350Lxg.A0C)) {
                z = AbstractC85763z2.A02(c46350Lxg.A0D);
            }
            if (!c46350Lxg.A0H) {
                z2 = C46350Lxg.A07(c46350Lxg);
            }
            boolean zA07 = C46350Lxg.A07(c46350Lxg);
            boolean zA1W = AbstractC165627oS.A1W(C46350Lxg.A01(c46350Lxg).size(), 1);
            m2c.A03.setVisibility(8);
            FbTextView fbTextView2 = m2c.A08;
            if (z) {
                fbTextView2.setVisibility(0);
                m2c.A05.setVisibility(0);
                m2c.A0A.setVisibility(8);
                m2c.A04.setVisibility(8);
                m2c.A09.setVisibility(8);
                return;
            }
            if (paymentMethod == null) {
                fbTextView2.setVisibility(8);
                m2c.A05.setVisibility(8);
                m2c.A0A.setVisibility(8);
                m2c.A04.setVisibility(8);
                m2c.A09.setVisibility(0);
                m2c.A09.setText(2132030189);
                AbstractC36439HSu.A0z(m2c.getContext(), m2c.A09, C01872._name_removed__res_0x7f1802c5);
                return;
            }
            if (z2) {
                fbTextView2.setVisibility(8);
                m2c.A05.setVisibility(8);
                m2c.A0A.setVisibility(0);
                m2c.A04.setVisibility(8);
                m2c.A09.setVisibility(8);
                Resources resources = m2c.getResources();
                int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190002);
                m2c.A0A.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
                m2c.A0A.setTextColor(AbstractC22353AkE.A03(m2c.getContext(), EnumC41571rt.A0z));
                m2c.A0A.setText(zA07 ? AbstractC93744aC.A0l(resources, paymentMethod.AkG(resources), 2132029932) : resources.getString(2132024403));
                return;
            }
            fbTextView2.setVisibility(8);
            m2c.A05.setVisibility(8);
            m2c.A0A.setVisibility(0);
            m2c.A04.setVisibility(zA1W ? 0 : 8);
            m2c.A09.setVisibility(0);
            m2c.A0A.setText(AbstractC10760Rg.A0Z(paymentMethod.AkG(m2c.getResources()), " \u00b7 "));
            m2c.A0A.setPadding(0, 0, 0, 0);
            FbTextView fbTextView3 = m2c.A0A;
            Context context = m2c.getContext();
            int i = C01872._name_removed__res_0x7f1800da;
            AbstractC36439HSu.A0z(context, fbTextView3, C01872._name_removed__res_0x7f1800da);
            if (!(paymentMethod instanceof PaypalFundingOptionPaymentMethod) || (currencyAmountA01 = ((PaypalFundingOptionPaymentMethod) paymentMethod).A00.A01()) == null) {
                m2c.A09.setText(2132030189);
                fbTextView = m2c.A09;
                i = C01872._name_removed__res_0x7f1802c5;
            } else {
                AbstractC36438HSt.A13(context, m2c.A09, currencyAmountA01.A03(C0RG.A0C, m2c.A07.A00.A04()), 2132030178);
                fbTextView = m2c.A09;
            }
            AbstractC36439HSu.A0z(context, fbTextView, i);
            if (zA1W) {
                View view2 = (View) m2c.A04.getParent();
                view2.post(new RunnableC50080OBs(view2, m2c));
            }
        }
    }

    public boolean A0C() {
        if (this instanceof C46348Lxe) {
            return ((C46348Lxe) this).A03.A0C();
        }
        if (!(this instanceof C46350Lxg)) {
            return true;
        }
        C46350Lxg c46350Lxg = (C46350Lxg) this;
        if ((c46350Lxg.A08 == null && c46350Lxg.A06 == null) || c46350Lxg.A0H || C46350Lxg.A07(c46350Lxg) || AbstractC85763z2.A02(c46350Lxg.A0C) || AbstractC85763z2.A02(c46350Lxg.A0D)) {
            return false;
        }
        if (c46350Lxg.A08 != null) {
            return true;
        }
        ImmutableList immutableList = c46350Lxg.A0B;
        return immutableList != null && immutableList.isEmpty();
    }

    public View A0D(Context context, ViewGroup viewGroup) {
        if (this instanceof C46348Lxe) {
            return ((C46348Lxe) this).A03.A0D(context, viewGroup);
        }
        if (!(this instanceof C46350Lxg)) {
            return null;
        }
        M2C m2c = new M2C(context);
        m2c.A00 = ViewOnClickListenerC48815NbS.A00(m2c, 27);
        m2c.A01 = ViewOnClickListenerC48815NbS.A00(m2c, 28);
        m2c.A07 = (JOM) AbstractC272018e.A05(114939);
        m2c.A0E(C01932._name_removed__res_0x7f1e05ff);
        m2c.A08 = AbstractC36436HSr.A0j(m2c, R.id._name_removed__res_0x7f0b003e);
        m2c.A03 = AbstractC07540Bh.A02(m2c, R.id._name_removed__res_0x7f0b01db);
        m2c.A02 = AbstractC07540Bh.A02(m2c, R.id._name_removed__res_0x7f0b01dc);
        m2c.A05 = AbstractC07540Bh.A02(m2c, R.id._name_removed__res_0x7f0b1226);
        m2c.A0A = AbstractC36436HSr.A0j(m2c, R.id._name_removed__res_0x7f0b10df);
        m2c.A09 = AbstractC36436HSr.A0j(m2c, R.id._name_removed__res_0x7f0b10d2);
        m2c.A04 = AbstractC07540Bh.A02(m2c, R.id._name_removed__res_0x7f0b10d7);
        m2c.A02.setOnClickListener(m2c.A00);
        View view = m2c.A04;
        View.OnClickListener onClickListener = m2c.A01;
        view.setOnClickListener(onClickListener);
        m2c.A0A.setOnClickListener(onClickListener);
        m2c.A09.setOnClickListener(onClickListener);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        m2c.A06 = ((C46350Lxg) this).A0Q;
        return m2c;
    }

    public ListenableFuture A0E(FbUserSession fbUserSession) {
        boolean z;
        if (this instanceof C46348Lxe) {
            return ((C46348Lxe) this).A03.A0E(fbUserSession);
        }
        if (!(this instanceof C46350Lxg)) {
            return AbstractC76803hP.A0E(true);
        }
        C46350Lxg c46350Lxg = (C46350Lxg) this;
        ImmutableList immutableList = c46350Lxg.A04.A0D;
        if (immutableList == null) {
            z = false;
        } else {
            c46350Lxg.A0A = immutableList;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (strA0h.equals("DEBIT_CARD") && c46350Lxg.A0M.getString(2132032867) != null) {
                    builderA0x.add((Object) strA0h);
                }
            }
            c46350Lxg.A09 = builderA0x.build();
            C46350Lxg.A02(fbUserSession, c46350Lxg);
            z = true;
        }
        return C1E6.A09(Boolean.valueOf(z));
    }

    public Integer A0F() {
        if ((this instanceof C46348Lxe) || (this instanceof C46350Lxg)) {
            return C0RG.A01;
        }
        return null;
    }

    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        if (this instanceof C46348Lxe) {
            C46348Lxe c46348Lxe = (C46348Lxe) this;
            ((N3y) c46348Lxe).A00 = true;
            c46348Lxe.A00 = context;
            c46348Lxe.A04 = p2pPaymentConfig;
            c46348Lxe.A01 = c62082rd;
            c46348Lxe.A06 = n1y;
            C46350Lxg c46350Lxg = c46348Lxe.A03;
            c46350Lxg.A0G(context, bundle, fbUserSession, c62082rd, myy, p2pPaymentConfig, p2pPaymentData, n1y);
            c46350Lxg.A06 = c46348Lxe.A05;
            return;
        }
        if (this instanceof C46347Lxd) {
            C46347Lxd c46347Lxd = (C46347Lxd) this;
            ((N3y) c46347Lxd).A00 = true;
            c46347Lxd.A00 = context;
            c46347Lxd.A0H(p2pPaymentData);
            return;
        }
        if (!(this instanceof C46350Lxg)) {
            C46349Lxf c46349Lxf = (C46349Lxf) this;
            ((N3y) c46349Lxf).A00 = true;
            c46349Lxf.A02 = c62082rd;
            c46349Lxf.A07 = p2pPaymentData;
            c46349Lxf.A08 = n1y;
            c46349Lxf.A06 = myy;
            c46349Lxf.A00 = context;
            C46349Lxf.A00(fbUserSession, c46349Lxf);
            return;
        }
        C46350Lxg c46350Lxg2 = (C46350Lxg) this;
        ((N3y) c46350Lxg2).A00 = true;
        c46350Lxg2.A00 = context;
        c46350Lxg2.A01 = c62082rd;
        c46350Lxg2.A05 = p2pPaymentData;
        c46350Lxg2.A07 = n1y;
        c46350Lxg2.A03 = myy;
        c46350Lxg2.A04 = p2pPaymentConfig;
        if (bundle != null) {
            if (bundle.containsKey("KEY_PAYMENT_METHODS")) {
                c46350Lxg2.A0B = ImmutableList.copyOf((Collection) bundle.getSerializable("KEY_PAYMENT_METHODS"));
                c46350Lxg2.A0J = true;
            }
            if (bundle.containsKey("KEY_ERROR_RESULT")) {
                c46350Lxg2.A02 = (C58462jc) NQ3.A02(bundle, "KEY_ERROR_RESULT");
                c46350Lxg2.A0I = true;
            }
            if (bundle.containsKey("KEY_HAS_ERROR_DIALOG")) {
                c46350Lxg2.A0H = AbstractC44810L6p.A1S(bundle, "KEY_HAS_ERROR_DIALOG");
            }
        }
        C46350Lxg.A02(fbUserSession, c46350Lxg2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0H(P2pPaymentData p2pPaymentData) {
        boolean z;
        if (this instanceof C46348Lxe) {
            ((C46348Lxe) this).A03.A0H(p2pPaymentData);
            return;
        }
        if (!(this instanceof C46347Lxd)) {
            if (!(this instanceof C46350Lxg)) {
                if (this instanceof C46349Lxf) {
                    C46349Lxf c46349Lxf = (C46349Lxf) this;
                    c46349Lxf.A07 = p2pPaymentData;
                    C46349Lxf.A00(ECI.A0F(c46349Lxf.A04), c46349Lxf);
                    return;
                }
                return;
            }
            C46350Lxg c46350Lxg = (C46350Lxg) this;
            P2pPaymentData p2pPaymentData2 = c46350Lxg.A05;
            c46350Lxg.A05 = p2pPaymentData;
            PaymentMethod paymentMethod = p2pPaymentData.A04;
            if (paymentMethod != null && !AbstractC29281Ij.A0A(paymentMethod.getId())) {
                String id = c46350Lxg.A05.A04.getId();
                PaymentMethod paymentMethod2 = c46350Lxg.A08;
                if (!id.equals(paymentMethod2 == null ? null : paymentMethod2.getId())) {
                    c46350Lxg.A08 = c46350Lxg.A05.A04;
                    C46350Lxg.A02(AbstractC22358AkJ.A0N(c46350Lxg.A00), c46350Lxg);
                    c46350Lxg.A07.A01();
                }
            }
            P2pPaymentData p2pPaymentData3 = c46350Lxg.A05;
            CurrencyAmount currencyAmountA00 = p2pPaymentData3.A00();
            if (currencyAmountA00 == null || p2pPaymentData3.A04 == null || currencyAmountA00.equals(p2pPaymentData2.A00())) {
                return;
            }
            PaymentMethod paymentMethod3 = c46350Lxg.A05.A04;
            if (paymentMethod3 instanceof PaypalFundingOptionPaymentMethod) {
                c46350Lxg.A03.A01(((PaypalFundingOptionPaymentMethod) paymentMethod3).A01);
                return;
            }
            return;
        }
        C46347Lxd c46347Lxd = (C46347Lxd) this;
        ImmutableList immutableList = p2pPaymentData.A06;
        boolean z2 = false;
        String str = !immutableList.isEmpty() ? ((User) immutableList.get(0)).A0n.f3830id : null;
        PaymentMethod paymentMethod4 = p2pPaymentData.A04;
        String id2 = paymentMethod4 != null ? paymentMethod4.getId() : null;
        if (Objects.equal(c46347Lxd.A03, str)) {
            z = Objects.equal(c46347Lxd.A04, id2) ? false : true;
        }
        if (str != null && id2 != null) {
            z2 = true;
        }
        c46347Lxd.A03 = str;
        c46347Lxd.A04 = id2;
        if (z) {
            if (AbstractC85763z2.A02(c46347Lxd.A02)) {
                c46347Lxd.A02.cancel(true);
            }
            if (!z2) {
                c46347Lxd.A01 = ImmutableList.m410of();
                return;
            }
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c46347Lxd.A00);
            if (c46347Lxd.A03 == null || c46347Lxd.A04 == null) {
                C18960nH.A03(C46347Lxd.class, "Tried to fetch post actions with a null recipient or sender credential");
                return;
            }
            if (AbstractC85763z2.A02(c46347Lxd.A02)) {
                c46347Lxd.A02.cancel(true);
            }
            NjN njN = c46347Lxd.A05;
            C2AH c2ahA01 = C2AA.A01(new KJ7(njN, 10), NjN.A03(fbUserSessionA0N, njN, c46347Lxd.A03, c46347Lxd.A04));
            c46347Lxd.A02 = c2ahA01;
            C1E6.A0E(new C37819Hy1(c46347Lxd, 13), c2ahA01, c46347Lxd.A06);
        }
    }
}
