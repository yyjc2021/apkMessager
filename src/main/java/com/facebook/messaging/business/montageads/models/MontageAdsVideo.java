package com.facebook.messaging.business.montageads.models;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class MontageAdsVideo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(91);
    public int A00;
    public int A01;
    public int A02;
    public Uri A03;
    public String A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageAdsVideo) {
                MontageAdsVideo montageAdsVideo = (MontageAdsVideo) obj;
                if (!C24750yX.areEqual(this.A04, montageAdsVideo.A04) || this.A00 != montageAdsVideo.A00 || this.A01 != montageAdsVideo.A01 || !C24750yX.areEqual(this.A05, montageAdsVideo.A05) || !C24750yX.areEqual(this.A03, montageAdsVideo.A03) || this.A02 != montageAdsVideo.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A04(this.A05, (((C2N6.A03(this.A04) * 31) + this.A00) * 31) + this.A01)) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A05);
        C18P.A0w(parcel, this.A03, i);
        parcel.writeInt(this.A02);
    }
}
