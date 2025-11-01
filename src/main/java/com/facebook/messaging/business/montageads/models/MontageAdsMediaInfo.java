package com.facebook.messaging.business.montageads.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class MontageAdsMediaInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(90);
    public int A00;
    public int A01;
    public int A02;
    public AdCallToAction A03;
    public MontageAdsImage A04;
    public MontageAdsVideo A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageAdsMediaInfo) {
                MontageAdsMediaInfo montageAdsMediaInfo = (MontageAdsMediaInfo) obj;
                if (this.A00 != montageAdsMediaInfo.A00 || !C24750yX.areEqual(this.A03, montageAdsMediaInfo.A03) || this.A01 != montageAdsMediaInfo.A01 || !C24750yX.areEqual(this.A04, montageAdsMediaInfo.A04) || !C24750yX.areEqual(this.A06, montageAdsMediaInfo.A06) || !C24750yX.areEqual(this.A07, montageAdsMediaInfo.A07) || this.A02 != montageAdsMediaInfo.A02 || !C24750yX.areEqual(this.A05, montageAdsMediaInfo.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, (C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A04, (C2N6.A04(this.A03, this.A00 + 31) * 31) + this.A01))) * 31) + this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        AdCallToAction adCallToAction = this.A03;
        if (adCallToAction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            adCallToAction.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A01);
        C18P.A0w(parcel, this.A04, i);
        parcel.writeString(this.A06);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A02);
        MontageAdsVideo montageAdsVideo = this.A05;
        if (montageAdsVideo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(montageAdsVideo, i);
        }
    }
}
