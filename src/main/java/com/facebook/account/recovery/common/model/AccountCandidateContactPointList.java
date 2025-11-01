package com.facebook.account.recovery.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C48760NRu;

@AutoGenJsonDeserializer
@JsonDeserialize(using = AccountCandidateContactPointListDeserializer.class)
/* loaded from: classes9.dex */
public class AccountCandidateContactPointList implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(57);

    @JsonProperty("data")
    public List<AccountCandidateContactPoint> candidateContactPoints = AnonymousClass001.A0t();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.candidateContactPoints);
    }
}
