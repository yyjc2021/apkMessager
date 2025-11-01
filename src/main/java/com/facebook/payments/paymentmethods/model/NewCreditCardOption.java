package com.facebook.payments.paymentmethods.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.locale.Country;
import com.facebook.payments.checkout.configuration.model.bubble.BubbleComponent;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.EnumSet;
import java.util.Iterator;
import p000X.AbstractC38141kx;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93734aB;
import p000X.C0FA;
import p000X.C18O;
import p000X.C27C;
import p000X.C44888LAh;
import p000X.C51T;
import p000X.C77173i9;
import p000X.MHR;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = NewCreditCardOptionDeserializer.class)
/* loaded from: classes9.dex */
public class NewCreditCardOption extends NewPaymentOption {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(15);
    public BubbleComponent A00;
    public AdditionalFields A01;
    public ImmutableSet A02;
    public String A03;

    @JsonProperty("available_card_types")
    public ImmutableList<FbPaymentCardType> mAvailableFbPaymentCardTypes;

    @JsonProperty("country_code")
    public String mCountryCode;

    @JsonProperty("header")
    public CardFormHeaderParams mHeader;

    @JsonProperty("provider")
    public String mProvider;

    @JsonProperty("title")
    public String mTitle;

    @JsonIgnore
    public NewCreditCardOption() {
        this.mProvider = "";
        this.A02 = RegularImmutableSet.A05;
        this.mAvailableFbPaymentCardTypes = ImmutableList.m410of();
        this.mTitle = "";
        this.mCountryCode = "";
        ImmutableMap.Builder builderA0O = C18O.A0O();
        AdditionalFields additionalFields = new AdditionalFields();
        additionalFields.A00 = builderA0O.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = additionalFields;
        this.mHeader = null;
        this.A00 = null;
        this.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public NewCreditCardOption(AdditionalFields additionalFields, CardFormHeaderParams cardFormHeaderParams, ImmutableList immutableList, ImmutableSet immutableSet, String str, String str2) {
        this.mProvider = str;
        this.A02 = immutableSet;
        Preconditions.checkNotNull(immutableList);
        this.mAvailableFbPaymentCardTypes = immutableList;
        this.A01 = additionalFields;
        this.mTitle = str2;
        this.mCountryCode = null;
        this.mHeader = cardFormHeaderParams;
        this.A00 = null;
        this.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static AdditionalFields A00(C77173i9 c77173i9) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator it = c77173i9.iterator();
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
            String strA0J = C0FA.A0J(abstractC38141kxA0V.A0G("country"), null);
            Preconditions.checkNotNull(strA0J);
            Country countryA00 = Country.A00(null, strA0J);
            C77173i9 c77173i9A09 = C0FA.A09(abstractC38141kxA0V, "fields");
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator it2 = c77173i9A09.iterator();
            while (it2.hasNext()) {
                builderA0x.add((Object) VerifyField.forValue(C0FA.A0J(AbstractC44810L6p.A0V(it2), null)));
            }
            builderA0O.put(countryA00, builderA0x.build());
        }
        AdditionalFields additionalFields = new AdditionalFields();
        additionalFields.A00 = builderA0O.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return additionalFields;
    }

    @JsonProperty("additional_fields")
    private void setAdditionalFields(C77173i9 c77173i9) {
        this.A01 = A00(c77173i9);
    }

    @JsonProperty("available_card_categories")
    private void setAvailableCreditCardCategories(EnumSet<MHR> enumSet) {
        this.A02 = C27C.A01(enumSet);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mProvider);
        C51T.A0K(parcel, this.A02);
        C51T.A09(parcel, this.mAvailableFbPaymentCardTypes);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mCountryCode);
        parcel.writeParcelable(this.mHeader, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A03);
    }
}
