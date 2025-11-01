package com.facebook.neko.directinstall.installer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import java.util.Arrays;
import p000X.AbstractC57752iI;
import p000X.L8J;
import p000X.SUG;
import p000X.SUS;

/* loaded from: classes11.dex */
public final class DirectInstallDownloadEvent implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(21);
    public SUG A00;
    public SUS A01;
    public Double A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                DirectInstallDownloadEvent directInstallDownloadEvent = (DirectInstallDownloadEvent) obj;
                if (this.A01 != directInstallDownloadEvent.A01 || this.A00 != directInstallDownloadEvent.A00 || !AbstractC57752iI.A00(this.A02, directInstallDownloadEvent.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00, this.A02});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("statusEvent", this.A01);
        stringHelper.add("downloadProgress", this.A02);
        stringHelper.add("oemErrorType", this.A00);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01.toString());
        parcel.writeValue(this.A02);
    }
}
