package com.facebook.messaging.encryptedbackups.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.ELt;

/* loaded from: classes6.dex */
public final class DeviceInfo extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(3);
    public final Long A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public DeviceInfo(Long l, String str, String str2, String str3) {
        AbstractC22360AkL.A1N(str, str3);
        this.A02 = str;
        this.A00 = l;
        this.A01 = str2;
        this.A03 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DeviceInfo) {
                DeviceInfo deviceInfo = (DeviceInfo) obj;
                if (!C24750yX.areEqual(this.A02, deviceInfo.A02) || !C24750yX.areEqual(this.A00, deviceInfo.A00) || !C24750yX.areEqual(this.A01, deviceInfo.A01) || !C24750yX.areEqual(this.A03, deviceInfo.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, (((AbstractC93734aB.A03(this.A02) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A01)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DeviceInfo(name=");
        sbA0k.append(this.A02);
        sbA0k.append(", lastTimeSeenMillis=");
        sbA0k.append(this.A00);
        sbA0k.append(", location=");
        sbA0k.append(this.A01);
        sbA0k.append(", deviceId=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        Long l = this.A00;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A03);
    }
}
