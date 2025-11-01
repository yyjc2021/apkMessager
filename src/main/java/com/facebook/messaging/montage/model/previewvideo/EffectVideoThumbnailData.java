package com.facebook.messaging.montage.model.previewvideo;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class EffectVideoThumbnailData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(14);
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return AbstractC10760Rg.A12("EffectVideoThumbnailData{imageId='", this.A00, "', imageUrl='", this.A01, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
