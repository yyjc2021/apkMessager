package com.facebook.messaging.zombification.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.user.profilepic.PicSquare;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PhoneReconfirmationInfoDeserializer.class)
/* loaded from: classes7.dex */
public class PhoneReconfirmationInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(8);

    @JsonProperty("is_messenger_only_deactivated_user")
    public boolean isDeactivatedUser = false;

    @JsonProperty("viewer_user_id")
    public String viewerUserId = "";

    @JsonProperty("matching_facebook_user_id")
    public String matchingFacebookUserId = null;

    @JsonProperty("matching_facebook_user_display_name")
    public String matchingFacebookUserDisplayName = null;

    @JsonProperty("matching_facebook_user_pic_square_json_string")
    public PicSquare matchingFacebookUserPicSquare = null;

    public PhoneReconfirmationInfo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isDeactivatedUser ? 1 : 0);
        parcel.writeString(this.viewerUserId);
        parcel.writeString(this.matchingFacebookUserId);
        parcel.writeString(this.matchingFacebookUserDisplayName);
        parcel.writeParcelable(this.matchingFacebookUserPicSquare, i);
    }
}
