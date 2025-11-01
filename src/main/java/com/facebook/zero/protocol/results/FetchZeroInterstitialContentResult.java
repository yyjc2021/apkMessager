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
import p000X.AbstractC44809L6o;
import p000X.AbstractC93734aB;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FetchZeroInterstitialContentResultDeserializer.class)
/* loaded from: classes8.dex */
public class FetchZeroInterstitialContentResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(97);

    @JsonProperty("title")
    public String mTitle = null;

    @JsonProperty("subtitle")
    public String mSubTitle = null;

    @JsonProperty("description_text")
    public String mDescriptionText = null;

    @JsonProperty("image_url")
    public Uri mImageUrl = AbstractC93734aB.A0H("");

    @JsonProperty("should_use_default_image")
    public boolean mShouldUseDefaultImage = false;

    @JsonProperty("facepile_text")
    public String mFacepileText = null;

    @JsonProperty("facepile_profile_picture_urls")
    public ImmutableList<String> mProfilePictureUrls = ImmutableList.m410of();

    @JsonProperty("detail_text")
    public String mDetailText = null;

    @JsonProperty("clickable_link_text")
    public String mClickableLinkText = null;

    @JsonProperty("clickable_link_url")
    public Uri mClickableLinkUrl = Uri.parse("");

    @JsonProperty("primary_button_text")
    public String mPrimaryButtonText = null;

    @JsonProperty("primary_button_intent_url")
    public String mPrimaryButtonIntentUrl = null;

    @JsonProperty("primary_button_step")
    public String mPrimaryButtonStep = null;

    @JsonProperty("primary_button_action")
    public String mPrimaryButtonAction = null;

    @JsonProperty("secondary_button_text")
    public String mSecondaryButtonText = null;

    @JsonProperty("secondary_button_intent_url")
    public String mSecondaryButtonIntentUrl = null;

    @JsonProperty("secondary_button_step")
    public String mSecondaryButtonStep = null;

    @JsonProperty("secondary_button_action")
    public String mSecondaryButtonAction = null;

    @JsonProperty("secondary_button_override_back_only")
    public boolean mSecondaryButtonOverrideBackOnly = false;

    @JsonProperty("campaign_token_to_refresh_type")
    public String mCampaignTokenToRefreshType = null;

    public FetchZeroInterstitialContentResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroInterstitialContentResult)) {
            return false;
        }
        FetchZeroInterstitialContentResult fetchZeroInterstitialContentResult = (FetchZeroInterstitialContentResult) obj;
        return Objects.equal(this.mTitle, fetchZeroInterstitialContentResult.mTitle) && Objects.equal(this.mSubTitle, fetchZeroInterstitialContentResult.mSubTitle) && Objects.equal(this.mDescriptionText, fetchZeroInterstitialContentResult.mDescriptionText) && Objects.equal(this.mImageUrl, fetchZeroInterstitialContentResult.mImageUrl) && this.mShouldUseDefaultImage == fetchZeroInterstitialContentResult.mShouldUseDefaultImage && Objects.equal(this.mFacepileText, fetchZeroInterstitialContentResult.mFacepileText) && Objects.equal(this.mProfilePictureUrls, fetchZeroInterstitialContentResult.mProfilePictureUrls) && Objects.equal(this.mDetailText, fetchZeroInterstitialContentResult.mDetailText) && Objects.equal(this.mClickableLinkText, fetchZeroInterstitialContentResult.mClickableLinkText) && Objects.equal(this.mClickableLinkUrl, fetchZeroInterstitialContentResult.mClickableLinkUrl) && Objects.equal(this.mPrimaryButtonText, fetchZeroInterstitialContentResult.mPrimaryButtonText) && Objects.equal(this.mPrimaryButtonIntentUrl, fetchZeroInterstitialContentResult.mPrimaryButtonIntentUrl) && Objects.equal(this.mPrimaryButtonStep, fetchZeroInterstitialContentResult.mPrimaryButtonStep) && Objects.equal(this.mPrimaryButtonAction, fetchZeroInterstitialContentResult.mPrimaryButtonAction) && Objects.equal(this.mSecondaryButtonText, fetchZeroInterstitialContentResult.mSecondaryButtonText) && Objects.equal(this.mSecondaryButtonIntentUrl, fetchZeroInterstitialContentResult.mSecondaryButtonIntentUrl) && Objects.equal(this.mSecondaryButtonStep, fetchZeroInterstitialContentResult.mSecondaryButtonStep) && Objects.equal(this.mSecondaryButtonAction, fetchZeroInterstitialContentResult.mSecondaryButtonAction) && this.mSecondaryButtonOverrideBackOnly == fetchZeroInterstitialContentResult.mSecondaryButtonOverrideBackOnly && Objects.equal(this.mCampaignTokenToRefreshType, fetchZeroInterstitialContentResult.mCampaignTokenToRefreshType);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.mTitle, this.mDescriptionText, this.mImageUrl, Boolean.valueOf(this.mShouldUseDefaultImage), this.mFacepileText, this.mProfilePictureUrls, this.mDetailText, this.mClickableLinkText, this.mClickableLinkUrl, this.mPrimaryButtonText, this.mPrimaryButtonIntentUrl, this.mPrimaryButtonStep, this.mPrimaryButtonAction, this.mSecondaryButtonText, this.mSecondaryButtonIntentUrl, this.mSecondaryButtonStep, this.mSecondaryButtonAction, Boolean.valueOf(this.mSecondaryButtonOverrideBackOnly), this.mCampaignTokenToRefreshType});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("title", this.mTitle);
        stringHelper.add("subTitle", this.mSubTitle);
        stringHelper.add("description_text", this.mDescriptionText);
        stringHelper.add("image_url", this.mImageUrl);
        stringHelper.add("should_use_default_image", this.mShouldUseDefaultImage);
        stringHelper.add("facepile_text", this.mFacepileText);
        stringHelper.add(AbstractC44809L6o.A00(525), this.mProfilePictureUrls);
        stringHelper.add("detail_text", this.mDetailText);
        stringHelper.add("clickable_link_text", this.mClickableLinkText);
        stringHelper.add("clickable_link_url", this.mClickableLinkUrl);
        stringHelper.add("primary_button_text", this.mPrimaryButtonText);
        stringHelper.add("primary_button_intent_url", this.mPrimaryButtonIntentUrl);
        stringHelper.add("primary_button_step", this.mPrimaryButtonStep);
        stringHelper.add("primary_button_action", this.mPrimaryButtonAction);
        stringHelper.add("secondary_button_text", this.mSecondaryButtonText);
        stringHelper.add("secondary_button_intent_url", this.mSecondaryButtonIntentUrl);
        stringHelper.add("secondary_button_step", this.mSecondaryButtonStep);
        stringHelper.add("secondary_button_action", this.mSecondaryButtonAction);
        stringHelper.add("secondary_button_override_back_only", this.mSecondaryButtonOverrideBackOnly);
        stringHelper.add("campaign_token_to_refresh_type", this.mCampaignTokenToRefreshType);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mSubTitle);
        parcel.writeString(this.mDescriptionText);
        parcel.writeString(this.mImageUrl.toString());
        parcel.writeByte(this.mShouldUseDefaultImage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mFacepileText);
        parcel.writeStringList(this.mProfilePictureUrls);
        parcel.writeString(this.mDetailText);
        parcel.writeString(this.mClickableLinkText);
        parcel.writeString(this.mClickableLinkUrl.toString());
        parcel.writeString(this.mPrimaryButtonText);
        parcel.writeString(this.mPrimaryButtonIntentUrl);
        parcel.writeString(this.mPrimaryButtonStep);
        parcel.writeString(this.mPrimaryButtonAction);
        parcel.writeString(this.mSecondaryButtonText);
        parcel.writeString(this.mSecondaryButtonIntentUrl);
        parcel.writeString(this.mSecondaryButtonStep);
        parcel.writeString(this.mSecondaryButtonAction);
        parcel.writeByte(this.mSecondaryButtonOverrideBackOnly ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mCampaignTokenToRefreshType);
    }
}
