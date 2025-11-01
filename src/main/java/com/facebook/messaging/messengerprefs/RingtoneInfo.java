package com.facebook.messaging.messengerprefs;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class RingtoneInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(19);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RingtoneInfo) {
                RingtoneInfo ringtoneInfo = (RingtoneInfo) obj;
                if (!C24750yX.areEqual(this.A00, ringtoneInfo.A00) || !C24750yX.areEqual(this.A01, ringtoneInfo.A01) || !C24750yX.areEqual(this.A02, ringtoneInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
