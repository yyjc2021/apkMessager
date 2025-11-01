package com.facebook.payments.p2p.service.model.eligibility;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FetchP2PSendEligibilityResultDeserializer.class)
/* loaded from: classes9.dex */
public class FetchP2PSendEligibilityResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(70);

    @JsonProperty("can_viewer_send_money")
    public boolean mCanSend = false;

    public FetchP2PSendEligibilityResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mCanSend ? 1 : 0);
    }
}
