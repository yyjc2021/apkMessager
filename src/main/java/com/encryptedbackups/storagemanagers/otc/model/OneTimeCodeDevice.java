package com.encryptedbackups.storagemanagers.otc.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C48760NRu;

/* loaded from: classes6.dex */
public final class OneTimeCodeDevice implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C48760NRu(46);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OneTimeCodeDevice) {
                OneTimeCodeDevice oneTimeCodeDevice = (OneTimeCodeDevice) obj;
                if (!C24750yX.areEqual(this.A00, oneTimeCodeDevice.A00) || !C24750yX.areEqual(this.A01, oneTimeCodeDevice.A01) || !C24750yX.areEqual(this.A02, oneTimeCodeDevice.A02) || !C24750yX.areEqual(this.A04, oneTimeCodeDevice.A04) || !C24750yX.areEqual(this.A03, oneTimeCodeDevice.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OneTimeCodeDevice(deviceId=");
        sbA0k.append(this.A00);
        sbA0k.append(", deviceManufacturer=");
        sbA0k.append(this.A01);
        sbA0k.append(", deviceModel=");
        sbA0k.append(this.A02);
        sbA0k.append(", lastLoginLocation=");
        sbA0k.append(this.A04);
        sbA0k.append(", lastLoginDate=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
    }
}
