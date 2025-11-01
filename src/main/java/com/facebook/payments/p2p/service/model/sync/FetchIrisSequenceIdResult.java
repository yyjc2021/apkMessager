package com.facebook.payments.p2p.service.model.sync;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.C48759NRt;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@JsonDeserialize(using = FetchIrisSequenceIdResultDeserializer.class)
/* loaded from: classes8.dex */
public class FetchIrisSequenceIdResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48759NRt(81);

    @JsonProperty("iris_sequence_id")
    public String mIrisSequenceId = null;

    public FetchIrisSequenceIdResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mIrisSequenceId);
    }
}
