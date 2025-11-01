package com.facebook.messaging.communitymessaging.memberlist.extradata;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class RequestToJoinChatInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(29);
    public final RequestToJoinVersion A00;

    public RequestToJoinChatInfo(RequestToJoinVersion requestToJoinVersion) {
        C24750yX.A0G(requestToJoinVersion, 1);
        this.A00 = requestToJoinVersion;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
    }
}
