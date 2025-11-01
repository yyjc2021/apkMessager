package com.facebook.payments.contactinfo.picker;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.payments.contactinfo.model.ContactInfoType;
import com.facebook.payments.contactinfo.model.EmailInfoCheckoutParams;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.PickerScreenConfig;
import com.facebook.payments.picker.model.RowItemLaunchMode;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableSet;
import java.util.EnumSet;
import p000X.C27C;
import p000X.C48759NRt;
import p000X.C51T;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = ContactInfoPickerScreenConfigDeserializer.class)
/* loaded from: classes9.dex */
public class ContactInfoPickerScreenConfig implements PickerScreenConfig {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(0);

    @JsonProperty("picker_screen_common_config")
    public PickerScreenCommonConfig pickerScreenCommonParams = null;
    public ImmutableSet A01 = null;

    @JsonProperty("row_item_launch_mode")
    public RowItemLaunchMode rowItemLaunchMode = null;
    public EmailInfoCheckoutParams A00 = null;

    @JsonIgnore
    public ContactInfoPickerScreenConfig() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.payments.picker.model.PickerScreenConfig
    public PickerScreenCommonConfig B5Y() {
        return this.pickerScreenCommonParams;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonProperty("contact_info_types_to_show")
    public void setContactInfoTypesToShow(EnumSet<ContactInfoType> enumSet) {
        this.A01 = C27C.A01(enumSet);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.pickerScreenCommonParams, i);
        C51T.A0K(parcel, this.A01);
        C51T.A0F(parcel, this.rowItemLaunchMode);
        parcel.writeParcelable(this.A00, i);
    }
}
