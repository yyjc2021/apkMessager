package com.facebook.auth.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.L85;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = CBLFacebookCredentialsDeserializer.class)
/* loaded from: classes9.dex */
public class CBLFacebookCredentials implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(13);

    @JsonProperty("uid")
    public String mUserId = null;

    @JsonProperty("time")
    public int mTime = 0;

    @JsonProperty("name")
    public String mName = null;

    @JsonProperty("full_name")
    public String mFullName = null;

    @JsonProperty("username")
    public String mUsername = null;

    @JsonProperty("pic_url")
    public String mPicUrl = null;

    @JsonProperty("nonce")
    public String mNonce = null;

    @JsonProperty("is_pin_set")
    public Boolean mIsPinSet = false;

    @JsonProperty("alternative_access_token")
    public String mAlternativeAccessToken = null;

    @JsonProperty("lop_nonce")
    public String mLopNonce = null;

    @JsonProperty("is_primary_test_user")
    public Boolean mIsPrimaryTestUser = false;

    public CBLFacebookCredentials() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CBLFacebookCredentials{mUserId='");
        char cA00 = AbstractC44814L6t.A00(this.mUserId, sbA0k);
        sbA0k.append(", mTime=");
        sbA0k.append(this.mTime);
        sbA0k.append(", mName='");
        sbA0k.append(this.mName);
        sbA0k.append(cA00);
        sbA0k.append(", mFullName='");
        sbA0k.append(this.mFullName);
        sbA0k.append(cA00);
        sbA0k.append(", mUsername='");
        sbA0k.append(this.mUsername);
        sbA0k.append(cA00);
        sbA0k.append(", mPicUrl='");
        sbA0k.append(this.mPicUrl);
        sbA0k.append(cA00);
        sbA0k.append(", mNonce='");
        sbA0k.append(this.mNonce);
        sbA0k.append(cA00);
        sbA0k.append(", mIsPinSet=");
        sbA0k.append(this.mIsPinSet);
        sbA0k.append(", mAlternativeAccessToken='");
        sbA0k.append(this.mAlternativeAccessToken);
        sbA0k.append(cA00);
        sbA0k.append(", mLopNonce='");
        sbA0k.append(this.mLopNonce);
        sbA0k.append(cA00);
        sbA0k.append(", mIsPrimaryTestUser=");
        sbA0k.append(this.mIsPrimaryTestUser);
        sbA0k.append(cA00);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mUserId);
        parcel.writeInt(this.mTime);
        parcel.writeString(this.mName);
        parcel.writeString(this.mFullName);
        parcel.writeString(this.mUsername);
        parcel.writeString(this.mPicUrl);
        parcel.writeString(this.mNonce);
        AbstractC44814L6t.A15(parcel, this.mIsPinSet);
        parcel.writeString(this.mAlternativeAccessToken);
        parcel.writeString(this.mLopNonce);
        AbstractC44814L6t.A15(parcel, this.mIsPrimaryTestUser);
    }
}
