package com.facebook.xapp.messaging.threadview.renderer.photo.components;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class FullScreenPhotoParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(84);
    public Bundle A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FullScreenPhotoParams) {
                FullScreenPhotoParams fullScreenPhotoParams = (FullScreenPhotoParams) obj;
                if (this.A05 != fullScreenPhotoParams.A05 || this.A06 != fullScreenPhotoParams.A06 || !C24750yX.areEqual(this.A00, fullScreenPhotoParams.A00) || !C24750yX.areEqual(this.A01, fullScreenPhotoParams.A01) || !C24750yX.areEqual(this.A02, fullScreenPhotoParams.A02) || !C24750yX.areEqual(this.A03, fullScreenPhotoParams.A03) || this.A07 != fullScreenPhotoParams.A07 || !C24750yX.areEqual(this.A04, fullScreenPhotoParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A02(C2N6.A05(this.A05), this.A06))))), this.A07));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        Bundle bundle = this.A00;
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A07 ? 1 : 0);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
