package com.facebook.payments.decorator;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Absent;
import com.google.common.base.MoreObjects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import p000X.C48759NRt;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentsDecoratorParamsDeserializer.class)
/* loaded from: classes9.dex */
public class PaymentsDecoratorParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(5);
    public Optional A00;

    @JsonProperty("is_full_screen_modal")
    public boolean isFullScreenModal;

    @JsonProperty("payments_decorator_animation")
    public PaymentsDecoratorAnimation paymentsDecoratorAnimation;

    @JsonProperty("payments_pay_button_text")
    public String paymentsPayBarButtonText;

    @JsonProperty("payments_title_bar_button_text")
    public String paymentsTitleBarButtonText;

    @JsonProperty("payments_title_bar_style")
    public PaymentsTitleBarStyle paymentsTitleBarStyle;

    @JsonProperty("payments_title_bar_title_style")
    public PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle;

    public PaymentsDecoratorParams(PaymentsDecoratorAnimation paymentsDecoratorAnimation) {
        this.paymentsDecoratorAnimation = paymentsDecoratorAnimation;
        this.paymentsTitleBarStyle = PaymentsTitleBarStyle.A03;
        this.paymentsTitleBarTitleStyle = PaymentsTitleBarTitleStyle.A04;
        this.paymentsTitleBarButtonText = null;
        this.paymentsPayBarButtonText = null;
        this.A00 = (Optional) MoreObjects.firstNonNull(null, Absent.INSTANCE);
        this.isFullScreenModal = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PaymentsDecoratorParams(PaymentsDecoratorAnimation paymentsDecoratorAnimation, PaymentsTitleBarStyle paymentsTitleBarStyle, PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle, Optional optional, String str, String str2, boolean z) {
        Preconditions.checkNotNull(paymentsDecoratorAnimation);
        this.paymentsDecoratorAnimation = paymentsDecoratorAnimation;
        this.paymentsTitleBarStyle = paymentsTitleBarStyle == null ? PaymentsTitleBarStyle.A03 : paymentsTitleBarStyle;
        this.paymentsTitleBarTitleStyle = paymentsTitleBarTitleStyle == null ? PaymentsTitleBarTitleStyle.A04 : paymentsTitleBarTitleStyle;
        this.paymentsTitleBarButtonText = str2;
        this.paymentsPayBarButtonText = str;
        this.A00 = (Optional) MoreObjects.firstNonNull(optional, Absent.INSTANCE);
        this.isFullScreenModal = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static PaymentsDecoratorParams A00() {
        return new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, PaymentsTitleBarStyle.A05, PaymentsTitleBarTitleStyle.A03, null, null, null, false);
    }

    public static PaymentsDecoratorParams A01() {
        return new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A03, null, null, null, null, null, false);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        C51T.A0F(parcel, this.paymentsDecoratorAnimation);
        C51T.A0F(parcel, this.paymentsTitleBarStyle);
        C51T.A0F(parcel, this.paymentsTitleBarTitleStyle);
        parcel.writeString(this.paymentsTitleBarButtonText);
        parcel.writeString(this.paymentsPayBarButtonText);
        Optional optional = this.A00;
        if (optional != null) {
            i2 = 1;
            if (optional.isPresent()) {
                parcel.writeInt(2);
                C51T.A0G(parcel, (Integer) optional.get());
            }
            parcel.writeInt(this.isFullScreenModal ? 1 : 0);
        }
        i2 = 0;
        parcel.writeInt(i2);
        parcel.writeInt(this.isFullScreenModal ? 1 : 0);
    }

    @JsonIgnore
    public PaymentsDecoratorParams() {
        this.paymentsDecoratorAnimation = null;
        this.paymentsTitleBarStyle = PaymentsTitleBarStyle.A03;
        this.paymentsTitleBarTitleStyle = PaymentsTitleBarTitleStyle.A04;
        this.paymentsTitleBarButtonText = null;
        this.paymentsPayBarButtonText = null;
        this.A00 = Absent.INSTANCE;
        this.isFullScreenModal = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
