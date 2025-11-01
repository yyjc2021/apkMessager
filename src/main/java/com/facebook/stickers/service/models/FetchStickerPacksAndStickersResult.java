package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FetchStickerPacksAndStickersResult implements Parcelable {
    public static final FetchStickerPacksAndStickersResult A02;
    public static final Parcelable.Creator CREATOR;
    public ImmutableList A00;
    public ImmutableMap A01;

    static {
        FetchStickerPacksAndStickersResult fetchStickerPacksAndStickersResult = new FetchStickerPacksAndStickersResult();
        fetchStickerPacksAndStickersResult.A00 = ImmutableList.m410of();
        fetchStickerPacksAndStickersResult.A01 = RegularImmutableMap.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = fetchStickerPacksAndStickersResult;
        CREATOR = new C51248OoS(17);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A00);
        parcel.writeMap(this.A01);
    }
}
