package com.facebook.payments.invoice.creation.p087v2.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.MediaItem;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;

/* loaded from: classes9.dex */
public final class ImageData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(15);
    public MediaItem A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ImageData) {
                ImageData imageData = (ImageData) obj;
                if (!C24750yX.areEqual(this.A01, imageData.A01) || !C24750yX.areEqual(this.A02, imageData.A02) || this.A04 != imageData.A04 || !C24750yX.areEqual(this.A00, imageData.A00) || !C24750yX.areEqual(this.A03, imageData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A02(C2N6.A04(this.A02, C2N6.A03(this.A01)), this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A04 ? 1 : 0);
        MediaItem mediaItem = this.A00;
        if (mediaItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaItem.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A03);
    }
}
