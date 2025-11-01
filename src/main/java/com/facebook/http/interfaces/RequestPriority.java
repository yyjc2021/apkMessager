package com.facebook.http.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public enum RequestPriority implements Parcelable {
    INTERACTIVE(0),
    NON_INTERACTIVE(1),
    CAN_WAIT(2),
    UNNECESSARY(3),
    /* JADX INFO: Fake field, exist only in values array */
    UNUSED_REQUEST_PRIORITY(999);

    public final int requestPriority;
    public static final RequestPriority A00 = NON_INTERACTIVE;
    public static final Parcelable.Creator CREATOR = new C61592qo(11);

    RequestPriority(int i) {
        this.requestPriority = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18N.A1D(parcel, this);
    }
}
