package com.facebook.account.recovery.common.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.account.simplerecovery.flashcall.model.FlashCallCliFilter;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AccountRecoverySendConfirmationCodeMethod_ResultDeserializer.class)
/* loaded from: classes9.dex */
public class AccountRecoverySendConfirmationCodeMethod$Result implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(69);

    @JsonProperty("success")
    public Boolean mSuccess = C18N.A0g();

    @JsonProperty("flash_call_cli_filter_map")
    public List<FlashCallCliFilter> mFlashCallCliFilters = AnonymousClass001.A0t();

    @JsonProperty("auto_conf_contactpoint")
    public String mAutoConfVerifiedContactPoint = "";

    @JsonProperty("auto_conf_auth_challenge")
    public String mAutoConfAuthChallenge = "";

    @JsonProperty("auto_conf_flow_type")
    public String mAutoConfFlowType = "";

    @JsonProperty("has_other_sessions")
    public Boolean mHasOtherSessions = AnonymousClass001.A0K();

    @JsonProperty("redesign_logout_view_group")
    public String mRedesignLogoutViewGroup = "";

    @JsonProperty("auto_conf_auth_server_start_message")
    public String mAutoConfAuthServerStartMessage = "";

    @JsonProperty("auto_conf_metadata")
    public String mAutoConfMetadata = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44814L6t.A15(parcel, this.mSuccess);
        parcel.writeList(this.mFlashCallCliFilters);
        parcel.writeString(this.mAutoConfVerifiedContactPoint);
        parcel.writeString(this.mAutoConfAuthChallenge);
        parcel.writeString(this.mAutoConfFlowType);
        parcel.writeString(this.mAutoConfAuthServerStartMessage);
        parcel.writeString(this.mAutoConfMetadata);
    }
}
