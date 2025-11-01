package com.facebook.payments.p2p.service.model.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.common.collect.ImmutableList;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AddPaymentCardResultDeserializer.class)
/* loaded from: classes9.dex */
public class AddPaymentCardResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(64);

    @JsonProperty("credential_id")
    public String credentialId = null;

    @JsonProperty("encoded_credential_id")
    public String encodedCredentialId = null;

    @JsonProperty("follow_up_action_type")
    public String followUpActionType = null;

    @JsonProperty("follow_up_action_text")
    public String followUpActionText = null;

    @JsonProperty("follow_up_action_url")
    public String followUpActionUrl = null;

    @JsonProperty("follow_up_action_button_text")
    public String followUpActionButtonText = null;

    @JsonProperty("is_money_transfer_enabled")
    public boolean isMoneyTransferEnabled = true;

    @JsonProperty("authentication_tickets_ids")
    public ImmutableList<String> authTicketsWithPttKidFilteringIds = null;

    public AddPaymentCardResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.credentialId);
        parcel.writeString(this.encodedCredentialId);
        parcel.writeString(this.followUpActionType);
        parcel.writeString(this.followUpActionText);
        parcel.writeString(this.followUpActionUrl);
        parcel.writeString(this.followUpActionButtonText);
        parcel.writeInt(this.isMoneyTransferEnabled ? 1 : 0);
        ImmutableList<String> immutableList = this.authTicketsWithPttKidFilteringIds;
        parcel.writeArray(immutableList == null ? null : immutableList.toArray());
    }
}
