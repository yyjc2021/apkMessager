package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class PointOfInterestViewModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(12);
    public double A00;
    public double A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PointOfInterestViewModel) {
                PointOfInterestViewModel pointOfInterestViewModel = (PointOfInterestViewModel) obj;
                if (this.A02 != pointOfInterestViewModel.A02 || !C24750yX.areEqual(this.A03, pointOfInterestViewModel.A03) || this.A00 != pointOfInterestViewModel.A00 || this.A01 != pointOfInterestViewModel.A01 || !C24750yX.areEqual(this.A04, pointOfInterestViewModel.A04) || !C24750yX.areEqual(this.A05, pointOfInterestViewModel.A05) || !C24750yX.areEqual(this.A06, pointOfInterestViewModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A00(this.A01, C2N6.A00(this.A00, C2N6.A04(this.A03, C18O.A00(this.A02) + 31))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A02);
        parcel.writeString(this.A03);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
