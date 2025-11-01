package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class DisclaimerBodyUrlRanges extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(5);
    public int A00;
    public int A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DisclaimerBodyUrlRanges) {
                DisclaimerBodyUrlRanges disclaimerBodyUrlRanges = (DisclaimerBodyUrlRanges) obj;
                if (this.A01 != disclaimerBodyUrlRanges.A01 || this.A00 != disclaimerBodyUrlRanges.A00 || !C24750yX.areEqual(this.A02, disclaimerBodyUrlRanges.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A01 * 31) + this.A00) * 31) + C18P.A05(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A02);
    }
}
