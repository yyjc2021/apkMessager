package com.facebook.xapp.messaging.activation.messagepostauthor.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class MessageFetchedXMAData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(22);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageFetchedXMAData) {
                MessageFetchedXMAData messageFetchedXMAData = (MessageFetchedXMAData) obj;
                if (!C24750yX.areEqual(this.A00, messageFetchedXMAData.A00) || !C24750yX.areEqual(this.A01, messageFetchedXMAData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
