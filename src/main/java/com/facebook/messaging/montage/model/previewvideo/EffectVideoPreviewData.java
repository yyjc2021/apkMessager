package com.facebook.messaging.montage.model.previewvideo;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class EffectVideoPreviewData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(13);
    public double A00;
    public EffectVideoThumbnailData A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EffectVideoPreviewData{videoId='");
        sbA0k.append(this.A02);
        sbA0k.append("', videoDuration=");
        sbA0k.append(this.A00);
        sbA0k.append(", videoUrl='");
        sbA0k.append(this.A03);
        sbA0k.append("', mEffectVideoThumbnailData=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0g(sbA0k, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeDouble(this.A00);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
    }
}
