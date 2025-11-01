package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC44814L6t;
import p000X.C18N;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AccountRecoveryShortUrlHandlerMethodResultDeserializer.class)
/* loaded from: classes9.dex */
public class AccountRecoveryShortUrlHandlerMethodResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(70);

    @JsonProperty("data")
    public ImmutableList<UrlHandlerResult> mUrlHandlerResultList = null;

    @AutoGenJsonDeserializer
    public class UrlHandlerResult implements Parcelable {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(71);

        @JsonProperty("long_url")
        public String mLongUrl = new String();

        @JsonProperty("is_code_valid")
        public Boolean mIsCodeValid = C18N.A0g();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mLongUrl);
            AbstractC44814L6t.A15(parcel, this.mIsCodeValid);
        }
    }

    public AccountRecoveryShortUrlHandlerMethodResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.mUrlHandlerResultList);
    }
}
