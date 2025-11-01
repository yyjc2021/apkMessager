package com.facebook.payments.p2m.attachreceipt.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes8.dex */
public final class PhotoUploadComponent implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48759NRt(26);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PhotoUploadComponent) {
                PhotoUploadComponent photoUploadComponent = (PhotoUploadComponent) obj;
                if (!C24750yX.areEqual(this.A00, photoUploadComponent.A00) || !C24750yX.areEqual(this.A01, photoUploadComponent.A01)) {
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
