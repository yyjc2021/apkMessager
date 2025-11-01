package com.facebook.zero.protocol.results;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.C18O;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FetchZeroInterstitialEligibilityResultDeserializer.class)
/* loaded from: classes8.dex */
public class FetchZeroInterstitialEligibilityResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(98);

    @JsonProperty("id")
    public String mCampaignId = null;

    @JsonProperty("type")
    public String mType = null;

    @JsonProperty("ttl")
    public int mTtl = 0;

    @JsonProperty("delay_interval")
    public int mDelayInterval = 0;

    public FetchZeroInterstitialEligibilityResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchZeroInterstitialEligibilityResult)) {
            return false;
        }
        FetchZeroInterstitialEligibilityResult fetchZeroInterstitialEligibilityResult = (FetchZeroInterstitialEligibilityResult) obj;
        return Objects.equal(this.mCampaignId, fetchZeroInterstitialEligibilityResult.mCampaignId) && Objects.equal(this.mType, fetchZeroInterstitialEligibilityResult.mType) && Objects.equal(Integer.valueOf(this.mTtl), Integer.valueOf(fetchZeroInterstitialEligibilityResult.mTtl)) && Objects.equal(Integer.valueOf(this.mDelayInterval), Integer.valueOf(fetchZeroInterstitialEligibilityResult.mDelayInterval));
    }

    public int hashCode() {
        return Arrays.hashCode(C18O.A1a(this.mCampaignId, this.mType, this.mTtl));
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("campaignId", this.mCampaignId);
        stringHelper.add("type", this.mType);
        stringHelper.add("ttl", this.mTtl);
        stringHelper.add("delayInterval", this.mDelayInterval);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mCampaignId);
        parcel.writeString(this.mType);
        parcel.writeInt(this.mTtl);
        parcel.writeInt(this.mDelayInterval);
    }
}
