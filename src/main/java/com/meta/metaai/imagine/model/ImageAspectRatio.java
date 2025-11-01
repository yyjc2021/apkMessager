package com.meta.metaai.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class ImageAspectRatio extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ImageAspectRatio[] A01;
    public static final ImageAspectRatio A02;
    public static final ImageAspectRatio A03;
    public static final Parcelable.Creator CREATOR;
    public final float value;

    static {
        ImageAspectRatio imageAspectRatio = new ImageAspectRatio("PORTRAIT", 0, 0.5625f);
        A02 = imageAspectRatio;
        ImageAspectRatio imageAspectRatio2 = new ImageAspectRatio("SQUARE", 1, 1.0f);
        A03 = imageAspectRatio2;
        ImageAspectRatio[] imageAspectRatioArr = {imageAspectRatio, imageAspectRatio2};
        A01 = imageAspectRatioArr;
        A00 = AbstractC269016z.A00(imageAspectRatioArr);
        CREATOR = C42123Jvq.A00(35);
    }

    public ImageAspectRatio(String str, int i, float f) {
        super(str, i);
        this.value = f;
    }

    public static ImageAspectRatio valueOf(String str) {
        return (ImageAspectRatio) Enum.valueOf(ImageAspectRatio.class, str);
    }

    public static ImageAspectRatio[] values() {
        return (ImageAspectRatio[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0z(parcel, this);
    }
}
