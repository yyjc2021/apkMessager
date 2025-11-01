package com.facebook.zero.protocol.results;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import p000X.AbstractC93734aB;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FetchZeroOptinContentRequestResultDeserializer.class)
/* loaded from: classes8.dex */
public class FetchZeroOptinContentRequestResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(99);

    @JsonProperty("title")
    public String mTitle = null;

    @JsonProperty("description_text")
    public String mDescriptionText = null;

    @JsonProperty("logo_url")
    public Uri mLogoUrl = AbstractC93734aB.A0H("");

    @JsonProperty("friends_text")
    public String mFriendsText = null;

    @JsonProperty("friends_profile_picture_urls")
    public ImmutableList<String> mProfilePictureUrls = ImmutableList.m410of();

    @JsonProperty("legal_disclaimer_text")
    public String mLegalDisclaimerText = null;

    @JsonProperty("learn_more_text")
    public String mLearnMoreText = null;

    @JsonProperty("learn_more_url")
    public Uri mLearnMoreUrl = Uri.parse("");

    @JsonProperty("optin_decline_title")
    public String mOptinDeclineTitle = null;

    @JsonProperty("optin_decline_confirm_text")
    public String mOptinDeclineConfirmText = null;

    @JsonProperty("optin_decline_button_confirm_text")
    public String mOptinDeclineButtonConfirmText = null;

    @JsonProperty("optin_decline_button_cancel_text")
    public String mOptinDeclineButtonCancelText = null;

    @JsonProperty("optin_confirm_button_text")
    public String mOptinConfirmButtonText = null;

    @JsonProperty("optin_decline_button_text")
    public String mOptinDeclineButtonText = null;

    public FetchZeroOptinContentRequestResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroOptinContentRequestResult)) {
            return false;
        }
        FetchZeroOptinContentRequestResult fetchZeroOptinContentRequestResult = (FetchZeroOptinContentRequestResult) obj;
        return Objects.equal(this.mTitle, fetchZeroOptinContentRequestResult.mTitle) && Objects.equal(this.mDescriptionText, fetchZeroOptinContentRequestResult.mDescriptionText) && Objects.equal(this.mLogoUrl, fetchZeroOptinContentRequestResult.mLogoUrl) && Objects.equal(this.mFriendsText, fetchZeroOptinContentRequestResult.mFriendsText) && Objects.equal(this.mProfilePictureUrls, fetchZeroOptinContentRequestResult.mProfilePictureUrls) && Objects.equal(this.mLegalDisclaimerText, fetchZeroOptinContentRequestResult.mLegalDisclaimerText) && Objects.equal(this.mLearnMoreText, fetchZeroOptinContentRequestResult.mLearnMoreText) && Objects.equal(this.mLearnMoreUrl, fetchZeroOptinContentRequestResult.mLearnMoreUrl) && Objects.equal(this.mOptinDeclineTitle, fetchZeroOptinContentRequestResult.mOptinDeclineTitle) && Objects.equal(this.mOptinDeclineConfirmText, fetchZeroOptinContentRequestResult.mOptinDeclineConfirmText) && Objects.equal(this.mOptinDeclineButtonConfirmText, fetchZeroOptinContentRequestResult.mOptinDeclineButtonConfirmText) && Objects.equal(this.mOptinDeclineButtonCancelText, fetchZeroOptinContentRequestResult.mOptinDeclineButtonCancelText) && Objects.equal(this.mOptinConfirmButtonText, fetchZeroOptinContentRequestResult.mOptinConfirmButtonText) && Objects.equal(this.mOptinDeclineButtonText, fetchZeroOptinContentRequestResult.mOptinDeclineButtonText);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mTitle, this.mDescriptionText, this.mLogoUrl, this.mFriendsText, this.mProfilePictureUrls, this.mLegalDisclaimerText, this.mLearnMoreText, this.mLearnMoreUrl, this.mOptinDeclineTitle, this.mOptinDeclineConfirmText, this.mOptinDeclineButtonConfirmText, this.mOptinDeclineButtonCancelText, this.mOptinConfirmButtonText, this.mOptinDeclineButtonText});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("title", this.mTitle);
        stringHelper.add("description_text", this.mDescriptionText);
        stringHelper.add("logo_url", this.mLogoUrl);
        stringHelper.add("friends_text", this.mFriendsText);
        stringHelper.add("friends_profile_picture_urls", this.mProfilePictureUrls);
        stringHelper.add("legal_disclaimer_text", this.mLegalDisclaimerText);
        stringHelper.add("learn_more_text", this.mLearnMoreText);
        stringHelper.add("learn_more_url", this.mLearnMoreUrl);
        stringHelper.add("optin_decline_title", this.mOptinDeclineTitle);
        stringHelper.add("optin_decline_confirm_text", this.mOptinDeclineConfirmText);
        stringHelper.add("optin_decline_button_confirm_text", this.mOptinDeclineButtonConfirmText);
        stringHelper.add("optin_decline_button_cancel_text", this.mOptinDeclineButtonCancelText);
        stringHelper.add("optin_confirm_button_text", this.mOptinConfirmButtonText);
        stringHelper.add("optin_decline_button_text", this.mOptinDeclineButtonText);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mDescriptionText);
        parcel.writeString(this.mLogoUrl.toString());
        parcel.writeString(this.mFriendsText);
        parcel.writeStringList(this.mProfilePictureUrls);
        parcel.writeString(this.mLegalDisclaimerText);
        parcel.writeString(this.mLearnMoreText);
        parcel.writeString(this.mLearnMoreUrl.toString());
        parcel.writeString(this.mOptinDeclineTitle);
        parcel.writeString(this.mOptinDeclineConfirmText);
        parcel.writeString(this.mOptinDeclineButtonConfirmText);
        parcel.writeString(this.mOptinDeclineButtonCancelText);
        parcel.writeString(this.mOptinConfirmButtonText);
        parcel.writeString(this.mOptinDeclineButtonText);
    }
}
