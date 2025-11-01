package com.meta.metaai.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class ImagineFeature extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ImagineFeature[] A01;
    public static final ImagineFeature A02;
    public static final ImagineFeature A03;
    public static final ImagineFeature A04;
    public static final ImagineFeature A05;
    public static final ImagineFeature A06;
    public static final ImagineFeature A07;
    public static final Parcelable.Creator CREATOR;

    static {
        ImagineFeature imagineFeature = new ImagineFeature("CREATION", 0);
        A02 = imagineFeature;
        ImagineFeature imagineFeature2 = new ImagineFeature("EDIT", 1);
        A03 = imagineFeature2;
        ImagineFeature imagineFeature3 = new ImagineFeature("STICKER_CREATION", 2);
        A07 = imagineFeature3;
        ImagineFeature imagineFeature4 = new ImagineFeature("EDIT_BACKDROP", 3);
        A05 = imagineFeature4;
        ImagineFeature imagineFeature5 = new ImagineFeature("EDIT_BACKGROUND", 4);
        A06 = imagineFeature5;
        ImagineFeature imagineFeature6 = new ImagineFeature("EDIT_ANIMATE", 5);
        A04 = imagineFeature6;
        ImagineFeature[] imagineFeatureArr = {imagineFeature, imagineFeature2, imagineFeature3, imagineFeature4, imagineFeature5, imagineFeature6};
        A01 = imagineFeatureArr;
        A00 = AbstractC269016z.A00(imagineFeatureArr);
        CREATOR = C42123Jvq.A00(37);
    }

    public ImagineFeature(String str, int i) {
        super(str, i);
    }

    public static ImagineFeature valueOf(String str) {
        return (ImagineFeature) Enum.valueOf(ImagineFeature.class, str);
    }

    public static ImagineFeature[] values() {
        return (ImagineFeature[]) A01.clone();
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
