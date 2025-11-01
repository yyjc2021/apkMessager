package com.facebook.payments.shipping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.locale.Country;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.form.model.PaymentsFormDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.model.PaymentItemType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.C44888LAh;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ShippingCommonParamsDeserializer.class)
/* loaded from: classes9.dex */
public class ShippingCommonParams implements ShippingParams {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(44);
    public Country A00;
    public AddressFormConfig A01;

    @JsonProperty("mailing_address")
    public MailingAddress mailingAddress;

    @JsonProperty("mailing_addresses")
    public ImmutableList<MailingAddress> mailingAddresses;

    @JsonProperty("num_of_mailing_addresses")
    public int numOfMailingAddresses;

    @JsonProperty("payment_item_type")
    public PaymentItemType paymentItemType;

    @JsonProperty("payments_decorator_params")
    public PaymentsDecoratorParams paymentsDecoratorParams;

    @JsonProperty("payment_flow_step")
    public PaymentsFlowStep paymentsFlowStep;

    @JsonProperty("payments_form_decorator_params")
    public PaymentsFormDecoratorParams paymentsFormDecoratorParams;

    @JsonProperty("payments_logging_session_data")
    public PaymentsLoggingSessionData paymentsLoggingSessionData;

    @JsonProperty("selected_mailing_address")
    public MailingAddress selectedMailingAddress;

    @JsonProperty("shipping_source")
    public ShippingSource shippingSource;

    @JsonProperty("shipping_style")
    public ShippingStyle shippingStyle;

    @JsonProperty("form_field_property")
    public FormFieldProperty zipFieldProperty;

    public ShippingCommonParams(Country country, PaymentsDecoratorParams paymentsDecoratorParams, PaymentsFlowStep paymentsFlowStep, PaymentsLoggingSessionData paymentsLoggingSessionData, FormFieldProperty formFieldProperty, PaymentItemType paymentItemType, AddressFormConfig addressFormConfig, MailingAddress mailingAddress, MailingAddress mailingAddress2, ShippingSource shippingSource, ShippingStyle shippingStyle, ImmutableList immutableList, int i) {
        Preconditions.checkNotNull(shippingStyle);
        this.shippingStyle = shippingStyle;
        this.A00 = country;
        this.zipFieldProperty = formFieldProperty == null ? FormFieldProperty.REQUIRED : formFieldProperty;
        this.mailingAddress = mailingAddress;
        Preconditions.checkNotNull(shippingSource);
        this.shippingSource = shippingSource;
        new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, null, null, null, null, null, false);
        this.paymentsDecoratorParams = paymentsDecoratorParams;
        PaymentsFormDecoratorParams paymentsFormDecoratorParams = new PaymentsFormDecoratorParams();
        paymentsFormDecoratorParams.shouldHideFooter = false;
        paymentsFormDecoratorParams.shouldHideProgressSpinner = false;
        paymentsFormDecoratorParams.shouldHideTitleBar = false;
        paymentsFormDecoratorParams.shouldStripPadding = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.paymentsFormDecoratorParams = paymentsFormDecoratorParams;
        this.numOfMailingAddresses = i;
        Preconditions.checkNotNull(paymentsLoggingSessionData);
        this.paymentsLoggingSessionData = paymentsLoggingSessionData;
        Preconditions.checkNotNull(paymentItemType);
        this.paymentItemType = paymentItemType;
        this.paymentsFlowStep = paymentsFlowStep;
        this.mailingAddresses = immutableList;
        this.selectedMailingAddress = mailingAddress2;
        this.A01 = addressFormConfig;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.shippingStyle);
        parcel.writeParcelable(this.A00, i);
        C51T.A0F(parcel, this.zipFieldProperty);
        parcel.writeParcelable(this.mailingAddress, i);
        C51T.A0F(parcel, this.shippingSource);
        parcel.writeParcelable(this.paymentsDecoratorParams, i);
        parcel.writeParcelable(this.paymentsFormDecoratorParams, i);
        parcel.writeInt(this.numOfMailingAddresses);
        parcel.writeParcelable(this.paymentsLoggingSessionData, i);
        C51T.A0F(parcel, this.paymentItemType);
        C51T.A0F(parcel, this.paymentsFlowStep);
        parcel.writeList(this.mailingAddresses);
        parcel.writeParcelable(this.selectedMailingAddress, i);
        parcel.writeParcelable(this.A01, i);
    }

    @JsonIgnore
    public ShippingCommonParams() {
        this.shippingStyle = null;
        this.A00 = null;
        this.zipFieldProperty = FormFieldProperty.REQUIRED;
        this.mailingAddress = null;
        this.shippingSource = null;
        this.paymentsDecoratorParams = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, null, null, null, null, null, false);
        PaymentsFormDecoratorParams paymentsFormDecoratorParams = new PaymentsFormDecoratorParams();
        paymentsFormDecoratorParams.shouldHideFooter = false;
        paymentsFormDecoratorParams.shouldHideProgressSpinner = false;
        paymentsFormDecoratorParams.shouldHideTitleBar = false;
        paymentsFormDecoratorParams.shouldStripPadding = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.paymentsFormDecoratorParams = paymentsFormDecoratorParams;
        this.numOfMailingAddresses = 0;
        this.paymentsLoggingSessionData = null;
        this.paymentItemType = null;
        this.paymentsFlowStep = PaymentsFlowStep.A2Q;
        this.mailingAddresses = null;
        this.selectedMailingAddress = null;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
