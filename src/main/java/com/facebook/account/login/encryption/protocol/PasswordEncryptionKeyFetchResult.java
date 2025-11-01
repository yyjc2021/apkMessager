package com.facebook.account.login.encryption.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PasswordEncryptionKeyFetchResultDeserializer.class)
/* loaded from: classes9.dex */
public class PasswordEncryptionKeyFetchResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(54);

    @JsonProperty("key_id")
    public int mKeyId = -1;

    @JsonProperty(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY)
    public String mPublicKey = "";

    @JsonProperty("seconds_to_live")
    public long mSecondsToLive = -1;

    public PasswordEncryptionKeyFetchResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mKeyId);
        parcel.writeString(this.mPublicKey);
        parcel.writeLong(this.mSecondsToLive);
    }
}
