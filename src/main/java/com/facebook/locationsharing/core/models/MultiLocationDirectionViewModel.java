package com.facebook.locationsharing.core.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes8.dex */
public final class MultiLocationDirectionViewModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(9);
    public double A00;
    public double A01;
    public int A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MultiLocationDirectionViewModel) {
                MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) obj;
                if (!C24750yX.areEqual(this.A03, multiLocationDirectionViewModel.A03) || this.A00 != multiLocationDirectionViewModel.A00 || this.A01 != multiLocationDirectionViewModel.A01 || !C24750yX.areEqual(this.A04, multiLocationDirectionViewModel.A04) || !C24750yX.areEqual(this.A05, multiLocationDirectionViewModel.A05) || this.A02 != multiLocationDirectionViewModel.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A00(this.A01, C2N6.A00(this.A00, C2N6.A03(this.A03))))) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A02);
    }
}
