package com.facebook.payments.paymentmethods.cardform;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.locale.Country;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C44888LAh;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CardFormCommonParamsDeserializer.class)
/* loaded from: classes9.dex */
public final class CardFormCommonParams implements CardFormParams, Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(2);
    public Country A00;

    @JsonProperty("card_form_analytics_params")
    public CardFormAnalyticsParams cardFormAnalyticsParams;

    @JsonProperty("card_form_style")
    public CardFormStyle cardFormStyle;

    @JsonProperty("card_form_style_params")
    public CardFormStyleParams cardFormStyleParams;

    @JsonProperty("fb_payment_card")
    public FbPaymentCard fbPaymentCard;

    @JsonProperty("hide_country_selector")
    public boolean hideCountrySelector;

    @JsonProperty("new_credit_card_option")
    public NewCreditCardOption newCreditCardOption;

    @JsonProperty("payment_item_type")
    public PaymentItemType paymentItemType;

    @JsonProperty("should_not_submit_form_on_done_click")
    public boolean shouldNotSubmitFormOnDoneClick;

    @JsonProperty("show_only_errored_field_in_edit_mode")
    public boolean showOnlyErroredFields;

    @JsonIgnore
    public CardFormCommonParams() {
        this.cardFormStyle = null;
        this.cardFormAnalyticsParams = null;
        this.paymentItemType = null;
        this.cardFormStyleParams = new CardFormStyleParams(new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01), null, null, false, false, false, false, false);
        this.fbPaymentCard = null;
        this.hideCountrySelector = false;
        this.showOnlyErroredFields = false;
        this.shouldNotSubmitFormOnDoneClick = false;
        this.A00 = Country.A01;
        this.newCreditCardOption = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CardFormCommonParams(Country country, PaymentItemType paymentItemType, CardFormAnalyticsParams cardFormAnalyticsParams, CardFormStyle cardFormStyle, CardFormStyleParams cardFormStyleParams, FbPaymentCard fbPaymentCard, NewCreditCardOption newCreditCardOption, boolean z, boolean z2, boolean z3) {
        this.cardFormStyle = cardFormStyle;
        this.cardFormAnalyticsParams = cardFormAnalyticsParams;
        this.paymentItemType = paymentItemType;
        this.cardFormStyleParams = cardFormStyleParams;
        this.fbPaymentCard = fbPaymentCard;
        this.hideCountrySelector = z;
        this.showOnlyErroredFields = z3;
        this.shouldNotSubmitFormOnDoneClick = z2;
        this.A00 = country;
        this.newCreditCardOption = newCreditCardOption;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @JsonProperty("billing_country")
    private void setBillingCountry(String str) {
        if (str != null) {
            this.A00 = Country.A00(null, str);
        }
    }

    @Override // com.facebook.payments.paymentmethods.cardform.CardFormParams
    public CardFormCommonParams AeC() {
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.cardFormStyle);
        parcel.writeParcelable(this.cardFormAnalyticsParams, i);
        parcel.writeParcelable(this.cardFormStyleParams, i);
        parcel.writeParcelable(this.fbPaymentCard, i);
        C51T.A0F(parcel, this.paymentItemType);
        parcel.writeInt(this.hideCountrySelector ? 1 : 0);
        parcel.writeInt(this.showOnlyErroredFields ? 1 : 0);
        parcel.writeInt(this.shouldNotSubmitFormOnDoneClick ? 1 : 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.newCreditCardOption, i);
    }
}
