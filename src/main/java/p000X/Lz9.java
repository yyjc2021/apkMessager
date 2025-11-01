package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.payments.cart.PaymentsCartActivity;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.model.BillingAddress;
import com.facebook.payments.paymentmethods.model.CreditCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.facebook.payments.picker.model.PickerScreenFetcherParams;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.receipt.components.ReceiptListView;
import com.facebook.payments.shipping.form.ShippingAddressActivity;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Lz9 extends AbstractC48678NGv {

    /* renamed from: $t */
    public final int f2777$t;
    public final Object A00;

    public Lz9(Object obj, int i) {
        this.f2777$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC48678NGv
    public void A02(Intent intent) {
        switch (this.f2777$t) {
            case 2:
                LTD ltd = (LTD) this.A00;
                AbstractC44811L6q.A0t(intent, ltd, (C10E) AbstractC36435HSq.A10(ltd.A0D).A05.get());
                return;
            case 3:
            case 4:
            default:
                super.A02(intent);
                throw C0RU.createAndThrow();
            case 5:
                AbstractC44810L6p.A15(intent, (Fragment) this.A00);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC48678NGv
    public void A03(Intent intent) {
        C0M4 c0m4;
        LTD ltd;
        switch (this.f2777$t) {
            case 2:
                LTD ltd2 = (LTD) this.A00;
                c0m4 = ltd2.A0D;
                ltd = ltd2;
                break;
            case 3:
            case 7:
            default:
                super.A03(intent);
                throw C0RU.createAndThrow();
            case 4:
            case 5:
            case 8:
                AbstractC10200Or.A02(((Fragment) this.A00).getContext(), intent);
                return;
            case 6:
                LTE lte = (LTE) this.A00;
                c0m4 = lte.A0C;
                ltd = lte;
                break;
        }
        AbstractC44811L6q.A0t(intent, ltd, AbstractC36435HSq.A10(c0m4).A02());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC48678NGv
    public void A04(Intent intent, int i) {
        C0M4 c0m4;
        LTD ltd;
        switch (this.f2777$t) {
            case 0:
            case 1:
            case 5:
            case 8:
                AbstractC10200Or.A04(intent, (Fragment) this.A00, i);
                return;
            case 2:
                LTD ltd2 = (LTD) this.A00;
                c0m4 = ltd2.A0D;
                ltd = ltd2;
                break;
            case 3:
            case 4:
            case 7:
            default:
                throw AnonymousClass001.A0q("Not needed in simple callback!");
            case 6:
                LTE lte = (LTE) this.A00;
                c0m4 = lte.A0C;
                ltd = lte;
                break;
        }
        AbstractC44812L6r.A0o(c0m4).A0D(intent, ltd, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:376:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC48678NGv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(C47959MrA c47959MrA) {
        Fragment fragment;
        String strA0p;
        Intent intentBAy;
        Activity activityA07;
        switch (this.f2777$t) {
            case 0:
                C45150LTe c45150LTe = (C45150LTe) this.A00;
                Integer num = c47959MrA.A01;
                if (num.intValue() != 5) {
                    throw AbstractC44814L6t.A0s("Not supported ", AbstractC47327MgF.A00(num));
                }
                Bundle bundle = c47959MrA.A00;
                SimpleCartItem simpleCartItem = (SimpleCartItem) bundle.getParcelable("extra_user_action");
                String string = bundle.getString("view_name", null);
                if (!"edit_item_button_view".equals(string)) {
                    throw AbstractC44814L6t.A0s("Not supported click action on ", string);
                }
                C48273MyQ c48273MyQ = c45150LTe.A0J;
                String str = simpleCartItem.A04;
                String str2 = simpleCartItem.A08;
                CurrencyAmount currencyAmount = simpleCartItem.A03;
                String str3 = simpleCartItem.A07;
                c48273MyQ.A00(new SimpleCartItem(MHQ.CART_ITEM, currencyAmount, str, simpleCartItem.A05, simpleCartItem.A06, str3, str2, simpleCartItem.A00, simpleCartItem.A01));
                C45150LTe.A03(c45150LTe);
                return;
            case 1:
                LTF ltf = (LTF) this.A00;
                Integer num2 = c47959MrA.A01;
                if (num2.intValue() != 5) {
                    throw AbstractC44814L6t.A0s("Not supported ", AbstractC47327MgF.A00(num2));
                }
                Bundle bundle2 = c47959MrA.A00;
                SimpleCartItem simpleCartItem2 = (SimpleCartItem) bundle2.getParcelable("extra_user_action");
                String string2 = bundle2.getString("view_name", null);
                if ("edit_item_button_view".equals(string2)) {
                    ltf.A06.A01(simpleCartItem2, ltf.A08);
                    return;
                }
                if (!"remove_item_button_view".equals(string2)) {
                    throw AbstractC44814L6t.A0s("Not supported click action on ", string2);
                }
                ArrayList arrayList = ltf.A0E.A00;
                arrayList.remove(simpleCartItem2);
                LTF.A03(ltf);
                if (ImmutableList.copyOf((Collection) arrayList).isEmpty()) {
                    PaymentsCartActivity paymentsCartActivity = ltf.A04.A00;
                    C45150LTe c45150LTe2 = paymentsCartActivity.A00;
                    if (c45150LTe2 != null) {
                        C45150LTe.A03(c45150LTe2);
                    }
                    paymentsCartActivity.BH4().A0v();
                    return;
                }
                return;
            case 2:
                LTD ltd = (LTD) this.A00;
                int iIntValue = c47959MrA.A01.intValue();
                if (iIntValue == 0) {
                    LTD.A01(ltd);
                    return;
                }
                if (iIntValue == 4) {
                    ltd.A03 = (ConfirmationData) c47959MrA.A00.getParcelable("extra_reset_data");
                    LTD.A02(ltd);
                    return;
                }
                if (iIntValue == 5) {
                    Serializable serializable = c47959MrA.A00.getSerializable("extra_user_action");
                    C4GG it = ltd.A09.iterator();
                    while (it.hasNext()) {
                        L6M l6m = (L6M) it.next();
                        if (l6m.Afs() == serializable) {
                            InterfaceC50533OXg interfaceC50533OXg = ltd.A05;
                            FbUserSession fbUserSession = ltd.A01;
                            AnonymousClass066.A00(fbUserSession);
                            interfaceC50533OXg.Buq(fbUserSession, ltd.A03, (L6L) l6m);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 3:
                fragment = (Fragment) this.A00;
                if (c47959MrA.A01.intValue() != 0) {
                    throw AnonymousClass001.A0p();
                }
                activityA07 = AbstractC44812L6r.A07(fragment.getContext());
                if (activityA07 == null) {
                    AbstractC21730s9.A00(activityA07, (Intent) c47959MrA.A00.getParcelable("extra_activity_result_data"), -1);
                    activityA07.finish();
                    return;
                }
                return;
            case 4:
                LTH lth = (LTH) this.A00;
                NPb nPb = lth.A0F;
                AnonymousClass066.A00(lth.A09);
                int iIntValue2 = c47959MrA.A01.intValue();
                if (iIntValue2 == 1) {
                    Activity activityA072 = AbstractC44812L6r.A07(nPb.A03.getContext());
                    if (activityA072 != null) {
                        activityA072.onBackPressed();
                        return;
                    }
                    return;
                }
                if (iIntValue2 != 0) {
                    if (iIntValue2 != 2) {
                        if (iIntValue2 == 4) {
                            nPb.A03.A1b();
                            return;
                        }
                        if (iIntValue2 == 6) {
                            c47959MrA.A00.getSerializable("extra_failure");
                            InterfaceC50535OXi interfaceC50535OXi = nPb.A03.A0D;
                            if (interfaceC50535OXi != null) {
                                interfaceC50535OXi.Btl();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C0M4 c0m4 = nPb.A08;
                    if (AbstractC36439HSu.A0b(c0m4).A09("mutate_card_form_data")) {
                        return;
                    }
                    if (!CardFormParams.A01(nPb).cardFormStyleParams.hideLoadingState) {
                        nPb.A03.A1c();
                    }
                    C5LB c5lbA0b = AbstractC36439HSu.A0b(c0m4);
                    InterfaceC50842OfC interfaceC50842OfC = nPb.A01;
                    CardFormCommonParams cardFormCommonParamsA01 = CardFormParams.A01(nPb);
                    CardFormAnalyticsParams cardFormAnalyticsParams = cardFormCommonParamsA01.cardFormAnalyticsParams;
                    CardFormAnalyticsParams cardFormAnalyticsParams2 = new CardFormAnalyticsParams(PaymentsFlowStep.A1p, cardFormAnalyticsParams.paymentsLoggingSessionData, cardFormAnalyticsParams.A00);
                    CardFormStyle cardFormStyle = cardFormCommonParamsA01.cardFormStyle;
                    PaymentItemType paymentItemType = cardFormCommonParamsA01.paymentItemType;
                    new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, null, null, null, null, null, false);
                    Parcelable.Creator creator = Country.CREATOR;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CardFormCommonParams cardFormCommonParamsA012 = CardFormParams.A01(nPb);
                    CardFormStyleParams cardFormStyleParams = cardFormCommonParamsA012.cardFormStyleParams;
                    NewCreditCardOption newCreditCardOption = cardFormCommonParamsA012.newCreditCardOption;
                    Country country = cardFormCommonParamsA012.A00;
                    if (country == null) {
                        country = Country.A01;
                    }
                    c5lbA0b.A03(LWn.A00(nPb, 18), interfaceC50842OfC.Ch6(new CardFormCommonParams(country, paymentItemType, cardFormAnalyticsParams2, cardFormStyle, cardFormStyleParams, cardFormCommonParamsA012.fbPaymentCard, newCreditCardOption, cardFormCommonParamsA012.hideCountrySelector, cardFormCommonParamsA012.shouldNotSubmitFormOnDoneClick, cardFormCommonParamsA012.showOnlyErroredFields), c47959MrA), "mutate_card_form_data");
                    return;
                }
                Intent intent = (Intent) c47959MrA.A00.getParcelable("extra_activity_result_data");
                if (intent != null && !AbstractC29281Ij.A0A(intent.getStringExtra("encoded_credential_id"))) {
                    String stringExtra = intent.getStringExtra("encoded_credential_id");
                    LTH lth2 = nPb.A03;
                    String strA0p2 = AbstractC22356AkH.A0p(lth2.A0L.A02);
                    C24750yX.A0G(strA0p2, 0);
                    String strA15 = AbstractC44812L6r.A15(strA0p2, "[^\\d+]");
                    String[] strArrSplit = AbstractC22356AkH.A0p(lth2.A0O.A02).split("/");
                    PaymentFormEditTextView paymentFormEditTextView = lth2.A0L;
                    FbPaymentCardType fbPaymentCardTypeAo2 = paymentFormEditTextView.A05 ? CardFormParams.A02(lth2.A0F).fbPaymentCard.Ao2() : NMg.A02(AbstractC22356AkH.A0p(paymentFormEditTextView.A02));
                    if (LTH.A07(lth2)) {
                        PaymentFormEditTextView paymentFormEditTextView2 = lth2.A0M;
                        paymentFormEditTextView2.getClass();
                        strA0p = AbstractC22356AkH.A0p(paymentFormEditTextView2.A02);
                    } else {
                        strA0p = null;
                    }
                    String strValueOf = String.valueOf(strArrSplit[0]);
                    String strValueOf2 = String.valueOf(strArrSplit[1]);
                    int length = strA15.length();
                    String strSubstring = strA15.substring(length - 4, length);
                    ImmutableList<VerifyField> immutableListM410of = ImmutableList.m410of();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA0p3 = AbstractC22356AkH.A0p(lth2.A0L.A02);
                    Country country2 = lth2.A0A;
                    BillingAddress billingAddress = new BillingAddress();
                    billingAddress.mZip = strA0p3;
                    billingAddress.A00 = country2;
                    billingAddress.A01 = null;
                    billingAddress.A04 = null;
                    billingAddress.A05 = null;
                    billingAddress.A02 = null;
                    billingAddress.A03 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CreditCard creditCard = new CreditCard();
                    creditCard.mId = stringExtra;
                    creditCard.mExpiryMonth = strValueOf;
                    creditCard.mExpiryYear = strValueOf2;
                    creditCard.mLastFour = strSubstring;
                    creditCard.mCardholderName = strA0p;
                    creditCard.mFbPaymentCardType = fbPaymentCardTypeAo2;
                    creditCard.mCardAssociationImageURL = null;
                    creditCard.mAddress = billingAddress;
                    creditCard.mIsSavedWithAuth = true;
                    creditCard.mVerifyFields = immutableListM410of;
                    creditCard.A01 = null;
                    creditCard.A00 = null;
                    creditCard.A05 = false;
                    creditCard.A03 = false;
                    creditCard.A04 = true;
                    creditCard.A02 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    intent.putExtra("credit_card", creditCard);
                }
                InterfaceC50535OXi interfaceC50535OXi2 = nPb.A03.A0D;
                if (interfaceC50535OXi2 != null) {
                    interfaceC50535OXi2.Btm(intent);
                    return;
                }
                return;
            case 5:
                C45149LTd c45149LTd = (C45149LTd) this.A00;
                int iIntValue3 = c47959MrA.A01.intValue();
                if (iIntValue3 == 4) {
                    Parcelable parcelable = c47959MrA.A00.getParcelable("extra_reset_data");
                    AnonymousClass066.A00(parcelable);
                    if (parcelable instanceof CoreClientData) {
                        AbstractC46957MYb abstractC46957MYb = c45149LTd.A08;
                        SimplePickerRunTimeData simplePickerRunTimeData = (SimplePickerRunTimeData) c45149LTd.A0A;
                        C47818Mol c47818Mol = abstractC46957MYb.A00;
                        PickerRunTimeData pickerRunTimeDataA00 = abstractC46957MYb.A00((CoreClientData) parcelable, simplePickerRunTimeData.A01, simplePickerRunTimeData.A02, simplePickerRunTimeData.A03);
                        C45149LTd c45149LTd2 = c47818Mol.A00;
                        c45149LTd2.A0A = pickerRunTimeDataA00;
                        C45149LTd.A03(c45149LTd2);
                        return;
                    }
                    if (parcelable instanceof PickerScreenFetcherParams) {
                        AbstractC46957MYb abstractC46957MYb2 = c45149LTd.A08;
                        SimplePickerRunTimeData simplePickerRunTimeData2 = (SimplePickerRunTimeData) c45149LTd.A0A;
                        C47818Mol c47818Mol2 = abstractC46957MYb2.A00;
                        PickerRunTimeData pickerRunTimeDataA002 = abstractC46957MYb2.A00(simplePickerRunTimeData2.A00, simplePickerRunTimeData2.A01, (PickerScreenFetcherParams) parcelable, simplePickerRunTimeData2.A03);
                        C45149LTd c45149LTd3 = c47818Mol2.A00;
                        c45149LTd3.A0A = pickerRunTimeDataA002;
                        c45149LTd3.A04.DC6(c45149LTd3.A0J, pickerRunTimeDataA002);
                        return;
                    }
                    return;
                }
                if (iIntValue3 == 0) {
                    intentBAy = (Intent) c47959MrA.A00.getParcelable("extra_activity_result_data");
                } else {
                    if (iIntValue3 == 2 || iIntValue3 != 5) {
                        return;
                    }
                    AbstractC46957MYb abstractC46957MYb3 = c45149LTd.A08;
                    PickerRunTimeData pickerRunTimeData = c45149LTd.A0A;
                    Bundle bundle3 = c47959MrA.A00;
                    Serializable serializable2 = bundle3.getSerializable("extra_section_type");
                    String string3 = bundle3.getString("extra_user_action", null);
                    SimplePickerRunTimeData simplePickerRunTimeData3 = (SimplePickerRunTimeData) pickerRunTimeData;
                    Preconditions.checkNotNull(abstractC46957MYb3.A00);
                    C47818Mol c47818Mol3 = abstractC46957MYb3.A00;
                    PickerScreenConfig pickerScreenConfig = simplePickerRunTimeData3.A01;
                    PickerScreenFetcherParams pickerScreenFetcherParams = simplePickerRunTimeData3.A02;
                    CoreClientData coreClientData = simplePickerRunTimeData3.A00;
                    ImmutableMap immutableMap = simplePickerRunTimeData3.A03;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.putAll(immutableMap);
                    mapA0w.put(serializable2, string3);
                    PickerRunTimeData pickerRunTimeDataA003 = abstractC46957MYb3.A00(coreClientData, pickerScreenConfig, pickerScreenFetcherParams, ImmutableMap.copyOf((Map) mapA0w));
                    C45149LTd c45149LTd4 = c47818Mol3.A00;
                    c45149LTd4.A0A = pickerRunTimeDataA003;
                    C45149LTd.A03(c45149LTd4);
                    intentBAy = c45149LTd.A0A.BAy();
                }
                Activity activity = (Activity) AnonymousClass039.A00(c45149LTd.getContext(), Activity.class);
                if (activity != null) {
                    if (intentBAy != null) {
                        AbstractC21730s9.A00(activity, intentBAy, -1);
                    } else {
                        activity.setResult(0);
                    }
                }
                activityA07 = (Activity) AnonymousClass039.A00(c45149LTd.getContext(), Activity.class);
                if (activityA07 == null) {
                    return;
                }
                activityA07.finish();
                return;
            case 6:
                ((LTE) this.A00).A1Y(c47959MrA);
                return;
            case 7:
                LTG ltg = (LTG) this.A00;
                int iIntValue4 = c47959MrA.A01.intValue();
                if (iIntValue4 == 0) {
                    Intent intent2 = (Intent) c47959MrA.A00.getParcelable("extra_activity_result_data");
                    if (!TextUtils.isEmpty(null)) {
                        InterfaceC50570OZf.A00(ltg, null);
                    }
                    C47820Mon c47820Mon = ltg.A09;
                    if (c47820Mon != null) {
                        ShippingAddressActivity shippingAddressActivity = c47820Mon.A00;
                        if (intent2 != null) {
                            AbstractC21730s9.A00(shippingAddressActivity, intent2, -1);
                        } else {
                            shippingAddressActivity.setResult(-1);
                        }
                        shippingAddressActivity.finish();
                        return;
                    }
                    return;
                }
                if (iIntValue4 == 6) {
                    if (!TextUtils.isEmpty(null)) {
                        InterfaceC50570OZf.A00(ltg, null);
                    }
                    c47959MrA.A00.getSerializable("extra_failure");
                    return;
                }
                if (iIntValue4 != 2) {
                    if (iIntValue4 == 7) {
                        LTG.A03(ltg, ltg.A0A.A1Z());
                        return;
                    }
                    return;
                }
                ltg.A0B.A00(((ShippingCommonParams) ltg.A0D).shippingStyle).A05 = ltg.A0b;
                C48633NDj c48633NDjA00 = ltg.A0B.A00(((ShippingCommonParams) ltg.A0D).shippingStyle);
                FbUserSession fbUserSession2 = ltg.A03;
                AnonymousClass066.A00(fbUserSession2);
                PaymentsLoggingSessionData paymentsLoggingSessionData = ((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData;
                ShippingAddressFormInput shippingAddressFormInputA01 = LTG.A01(ltg, c47959MrA);
                PaymentItemType paymentItemType2 = ((ShippingCommonParams) ltg.A0D).paymentItemType;
                Bundle bundle4 = c47959MrA.A00;
                String string4 = bundle4.getString("extra_mutation", null);
                String string5 = bundle4.getString("shipping_address_id", null);
                if ("make_default_mutation".equals(string4)) {
                    C48633NDj.A00(fbUserSession2, paymentsLoggingSessionData, paymentItemType2, c48633NDjA00, shippingAddressFormInputA01, string5, true);
                    return;
                }
                if ("delete_mutation".equals(string4)) {
                    Preconditions.checkNotNull(c48633NDjA00.A05);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, string5, "mailing_address_id");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, paymentItemType2.toString(), "payment_type");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                    C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C45688LiU.class, "DeleteMailingAddress", null, "input", "fbandroid", 1189036885, 288, 688908837L, 688908837L, false, true));
                    c48633NDjA00.A04.A04(PaymentsFlowStep.A0h, paymentsLoggingSessionData, "payflows_api_init");
                    C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC44813L6s.A0T(fbUserSession2, c99824lLA0C));
                    c48633NDjA00.A05.A07(c2ahA00);
                    C1E6.A0C(c48633NDjA00.A01, new C45190LWk(7, paymentItemType2, paymentsLoggingSessionData, c48633NDjA00), c2ahA00);
                    return;
                }
                return;
            default:
                fragment = (Fragment) this.A00;
                if (c47959MrA.A01.intValue() != 0) {
                    return;
                }
                activityA07 = AbstractC44812L6r.A07(fragment.getContext());
                if (activityA07 == null) {
                }
                break;
        }
    }

    @Override // p000X.AbstractC48678NGv
    public void A06(AbstractC48312Ay abstractC48312Ay) {
        C0A7 c0a7A0F;
        String str;
        switch (this.f2777$t) {
            case 4:
            case 8:
                abstractC48312Ay.A0x(((Fragment) this.A00).getChildFragmentManager(), "payments_component_dialog_fragment");
                return;
            case 5:
            case 6:
                c0a7A0F = ECF.A0F(((Fragment) this.A00).mFragmentManager);
                str = "payments_dialog_fragment";
                break;
            case 7:
                c0a7A0F = AbstractC22358AkJ.A0L((Fragment) this.A00);
                str = "shipping_dialog_fragment_tag";
                break;
            default:
                super.A06(abstractC48312Ay);
                throw C0RU.createAndThrow();
        }
        abstractC48312Ay.A1G(c0a7A0F, str, true);
    }

    @Override // p000X.AbstractC48678NGv
    public void A07(ListenableFuture listenableFuture) {
        ListenableFuture listenableFuture2;
        C45224La8 c45224La8;
        Executor executor;
        switch (this.f2777$t) {
            case 4:
                LTH lth = (LTH) this.A00;
                ImmutableList immutableList = LTH.A0t;
                ListenableFuture listenableFuture3 = lth.A0f;
                if (listenableFuture3 != null) {
                    listenableFuture3.cancel(true);
                }
                lth.A0f = listenableFuture;
                lth.A1c();
                listenableFuture2 = lth.A0f;
                c45224La8 = new C45224La8(lth, 1);
                executor = lth.A0g;
                break;
            case 5:
            default:
                super.A07(listenableFuture);
                throw C0RU.createAndThrow();
            case 6:
                LTE lte = (LTE) this.A00;
                OUV ouv = lte.A01;
                if (ouv != null) {
                    ReceiptListView receiptListView = (ReceiptListView) ouv;
                    receiptListView.A01.setAlpha(0.2f);
                    receiptListView.A03.A0U();
                    C1E6.A0E(LFk.A00(lte, 39), listenableFuture, lte.A07);
                    return;
                }
                return;
            case 7:
                LTG ltg = (LTG) this.A00;
                ListenableFuture listenableFuture4 = ltg.A0T;
                if (listenableFuture4 != null) {
                    listenableFuture4.cancel(true);
                }
                ltg.A0T = listenableFuture;
                LTG.A02(ltg);
                listenableFuture2 = ltg.A0T;
                c45224La8 = new C45224La8(ltg, 3);
                executor = ltg.A0U;
                break;
        }
        C1E6.A0E(c45224La8, listenableFuture2, executor);
    }
}
