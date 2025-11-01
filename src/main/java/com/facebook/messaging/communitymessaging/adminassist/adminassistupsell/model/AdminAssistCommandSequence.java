package com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class AdminAssistCommandSequence implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(3);
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdminAssistCommandSequence) {
                AdminAssistCommandSequence adminAssistCommandSequence = (AdminAssistCommandSequence) obj;
                if (this.A00 != adminAssistCommandSequence.A00 || !C24750yX.areEqual(this.A02, adminAssistCommandSequence.A02) || !C24750yX.areEqual(this.A03, adminAssistCommandSequence.A03) || !C24750yX.areEqual(this.A04, adminAssistCommandSequence.A04) || this.A01 != adminAssistCommandSequence.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, this.A00 + 31))) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A01);
    }
}
