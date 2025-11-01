package com.facebook.messaging.rtc.meetups.speakeasy.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C2N6;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class SpeakeasyRoomOptionsModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(65);
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SpeakeasyRoomOptionsModel) {
                SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel = (SpeakeasyRoomOptionsModel) obj;
                if (this.A00 != speakeasyRoomOptionsModel.A00 || this.A01 != speakeasyRoomOptionsModel.A01 || this.A02 != speakeasyRoomOptionsModel.A02 || this.A03 != speakeasyRoomOptionsModel.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A00), this.A01), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
