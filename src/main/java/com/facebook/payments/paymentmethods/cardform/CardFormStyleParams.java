package com.facebook.payments.paymentmethods.cardform;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CardFormStyleParamsDeserializer.class)
/* loaded from: classes9.dex */
public class CardFormStyleParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(3);

    @JsonProperty("enable_hub_title")
    public boolean enableHubTitleBar;

    @JsonProperty("show_card_icon")
    public boolean hideCardIcon;

    @JsonProperty("hide_loading_state")
    public boolean hideLoadingState;

    @JsonProperty("hide_payments_form_footer_view")
    public boolean hidePaymentsFormFooterView;

    @JsonProperty("payments_decorator_params")
    public PaymentsDecoratorParams paymentsDecoratorParams;

    @JsonProperty("save_button_text")
    public String saveButtonText;

    @JsonProperty("should_strip_padding")
    public boolean shouldStripPadding;

    @JsonProperty("show_cardholder_name")
    public boolean showCardholderNameField;

    @JsonProperty("show_delete_button")
    public boolean showDeleteButton;

    @JsonProperty("show_submit_button")
    public boolean showSubmitButton;

    @JsonProperty("title")
    public String title;

    @JsonIgnore
    public CardFormStyleParams() {
        this.title = null;
        this.saveButtonText = null;
        this.paymentsDecoratorParams = null;
        this.showDeleteButton = false;
        this.showSubmitButton = false;
        this.hidePaymentsFormFooterView = false;
        this.hideLoadingState = false;
        this.hideCardIcon = false;
        this.enableHubTitleBar = false;
        this.shouldStripPadding = false;
        this.showCardholderNameField = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public CardFormStyleParams(PaymentsDecoratorParams paymentsDecoratorParams, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.title = str2;
        this.saveButtonText = str;
        this.paymentsDecoratorParams = paymentsDecoratorParams;
        this.showDeleteButton = false;
        this.showSubmitButton = z5;
        this.hidePaymentsFormFooterView = z2;
        this.hideLoadingState = false;
        this.hideCardIcon = z;
        this.enableHubTitleBar = false;
        this.shouldStripPadding = z3;
        this.showCardholderNameField = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.saveButtonText);
        parcel.writeParcelable(this.paymentsDecoratorParams, i);
        parcel.writeInt(this.showDeleteButton ? 1 : 0);
        parcel.writeInt(this.showSubmitButton ? 1 : 0);
        parcel.writeInt(this.hidePaymentsFormFooterView ? 1 : 0);
        parcel.writeInt(this.hideLoadingState ? 1 : 0);
        parcel.writeInt(this.hideCardIcon ? 1 : 0);
        parcel.writeInt(this.enableHubTitleBar ? 1 : 0);
        parcel.writeInt(this.shouldStripPadding ? 1 : 0);
        parcel.writeInt(this.showCardholderNameField ? 1 : 0);
    }
}
