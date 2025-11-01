package com.facebook.payments.picker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.countdowntimer.model.PaymentsCountdownTimerParams;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.C44888LAh;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PickerScreenCommonConfigDeserializer.class)
/* loaded from: classes9.dex */
public final class PickerScreenCommonConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(30);
    public PaymentsCountdownTimerParams A00;
    public boolean A01;
    public boolean A02;

    @JsonProperty("analytics_params")
    public PickerScreenAnalyticsParams analyticsParams;

    @JsonProperty("payment_item_type")
    public PaymentItemType paymentItemType;

    @JsonProperty("picker_screen_fetcher_params")
    public PickerScreenFetcherParams pickerScreenFetcherParams;

    @JsonProperty("picker_screen_style")
    public PickerScreenStyle pickerScreenStyle;

    @JsonProperty("style_params")
    public PickerScreenStyleParams styleParams;

    @JsonProperty("title")
    public String title;

    @JsonIgnore
    public PickerScreenCommonConfig() {
        PaymentsDecoratorParams paymentsDecoratorParamsA01 = PaymentsDecoratorParams.A01();
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        PickerScreenStyleParams pickerScreenStyleParams = new PickerScreenStyleParams();
        pickerScreenStyleParams.paymentsDecoratorParams = paymentsDecoratorParamsA01;
        pickerScreenStyleParams.A00 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.styleParams = pickerScreenStyleParams;
        this.analyticsParams = null;
        this.pickerScreenStyle = null;
        this.paymentItemType = null;
        this.title = null;
        SimplePickerScreenFetcherParams simplePickerScreenFetcherParams = new SimplePickerScreenFetcherParams();
        simplePickerScreenFetcherParams.forceFetchData = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.pickerScreenFetcherParams = simplePickerScreenFetcherParams;
        this.A00 = null;
        this.A02 = false;
        this.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBooleanValue;
        parcel.writeParcelable(this.styleParams, i);
        parcel.writeParcelable(this.analyticsParams, i);
        C51T.A0F(parcel, this.pickerScreenStyle);
        C51T.A0F(parcel, this.paymentItemType);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.pickerScreenFetcherParams, i);
        parcel.writeParcelable(null, i);
        parcel.writeParcelable(this.A00, i);
        Boolean boolValueOf = Boolean.valueOf(this.A02);
        if (boolValueOf == null) {
            iBooleanValue = 0;
        } else {
            parcel.writeInt(1);
            iBooleanValue = boolValueOf.booleanValue();
        }
        parcel.writeInt(iBooleanValue);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
