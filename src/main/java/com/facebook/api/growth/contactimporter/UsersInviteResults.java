package com.facebook.api.growth.contactimporter;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import p000X.AnonymousClass001;
import p000X.L85;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class UsersInviteResults implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(1);

    @JsonProperty("result")
    public ArrayList<UsersInviteResult> result = AnonymousClass001.A0t();

    public UsersInviteResults() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.result);
    }
}
