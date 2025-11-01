package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
@JsonDeserialize(using = OpenIDConnectAccountRecoveryMethodResultDeserializer.class)
/* loaded from: classes9.dex */
public class OpenIDConnectAccountRecoveryMethodResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(77);

    @JsonProperty("id")
    public String mId = "";

    @JsonProperty("nonce")
    public String mNonce = "";

    @JsonProperty("smartlock_save_after_pw_reset")
    public String mSmartLockSaveAfterPwResetGroup = "";

    @JsonProperty("has_other_sessions")
    public boolean mHasOtherSessions = false;

    @JsonProperty("redesign_logout_view")
    public boolean mRedesignLogoutView = false;

    @JsonProperty("redesign_logout_view_group")
    public String mRedesignLogoutViewGroup = "";

    @JsonProperty("smartlock_save_cp")
    public String mSmartLockSaveCp = "";

    @JsonProperty("oauth_skip_pw_reset_after_incorrect_cp")
    public boolean mOauthSkipPwResetAfterIncorrectCp = false;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeString(this.mNonce);
        parcel.writeString(this.mSmartLockSaveAfterPwResetGroup);
        parcel.writeInt(this.mHasOtherSessions ? 1 : 0);
        parcel.writeInt(this.mRedesignLogoutView ? 1 : 0);
        parcel.writeString(this.mRedesignLogoutViewGroup);
        parcel.writeString(this.mSmartLockSaveCp);
        parcel.writeInt(this.mOauthSkipPwResetAfterIncorrectCp ? 1 : 0);
    }
}
