package com.facebook.p116ui.media.externalmedia;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.EnumC39774Iuh;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ExternalMediaGraphQLResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(65);
    public Sticker A00;
    public MediaResource A01;
    public EnumC39774Iuh A02;
    public ImmutableList A03;
    public String A04;
    public String A05;

    public ExternalMediaGraphQLResult(Sticker sticker, MediaResource mediaResource, EnumC39774Iuh enumC39774Iuh, ImmutableList immutableList, String str, String str2) {
        this.A02 = enumC39774Iuh;
        this.A04 = str;
        this.A05 = str2;
        this.A00 = sticker;
        this.A01 = mediaResource;
        this.A03 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeList(this.A03);
    }
}
