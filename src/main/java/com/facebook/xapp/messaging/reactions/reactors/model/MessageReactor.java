package com.facebook.xapp.messaging.reactions.reactors.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class MessageReactor implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(56);
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageReactor) {
                MessageReactor messageReactor = (MessageReactor) obj;
                if (!C24750yX.areEqual(this.A04, messageReactor.A04) || !C24750yX.areEqual(this.A05, messageReactor.A05) || !C24750yX.areEqual(this.A06, messageReactor.A06) || this.A00 != messageReactor.A00 || !C24750yX.areEqual(this.A07, messageReactor.A07) || this.A01 != messageReactor.A01 || this.A02 != messageReactor.A02 || this.A03 != messageReactor.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A04(this.A07, C2N6.A01(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A03(this.A04))), this.A00)), this.A01), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A03);
    }
}
