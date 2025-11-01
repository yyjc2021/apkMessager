package com.facebook.workshared.auth.community;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes9.dex */
public final class WorkCommunity extends C0JW implements Parcelable {
    public static final C36455HTq CREATOR = new C36455HTq(20);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WorkCommunity) {
                WorkCommunity workCommunity = (WorkCommunity) obj;
                if (!C24750yX.areEqual(this.A03, workCommunity.A03) || !C24750yX.areEqual(this.A00, workCommunity.A00) || !C24750yX.areEqual(this.A02, workCommunity.A02) || !C24750yX.areEqual(this.A01, workCommunity.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A03) * 31) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
    }
}
