package com.facebook.fbavatar.logging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44814L6t;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class AvatarScubaLoggerParams implements Parcelable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public AvatarScubaLoggerParams(String str, String str2, String str3, String str4) {
        this.A01 = str2;
        this.A00 = str;
        this.A03 = str4;
        this.A02 = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                AvatarScubaLoggerParams avatarScubaLoggerParams = (AvatarScubaLoggerParams) obj;
                if (!C24750yX.areEqual(this.A01, avatarScubaLoggerParams.A01) || !C24750yX.areEqual(this.A00, avatarScubaLoggerParams.A00) || !C24750yX.areEqual(this.A03, avatarScubaLoggerParams.A03) || !C24750yX.areEqual(this.A02, avatarScubaLoggerParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A01, this.A00, this.A03, this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
    }
}
