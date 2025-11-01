package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes7.dex */
public final class FetchStickersByPackIdsResult extends C0JW implements Parcelable {
    public static final FetchStickersByPackIdsResult A02;
    public static final Parcelable.Creator CREATOR = new C51248OoS(29);
    public final ImmutableList A00;
    public final ImmutableMap A01;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0F(immutableListM410of);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0F(immutableMap);
        A02 = new FetchStickersByPackIdsResult(immutableListM410of, immutableMap);
    }

    public FetchStickersByPackIdsResult(ImmutableList immutableList, ImmutableMap immutableMap) {
        C18P.A1I(immutableList, immutableMap);
        this.A00 = immutableList;
        this.A01 = immutableMap;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FetchStickersByPackIdsResult) {
                FetchStickersByPackIdsResult fetchStickersByPackIdsResult = (FetchStickersByPackIdsResult) obj;
                if (!C24750yX.areEqual(this.A00, fetchStickersByPackIdsResult.A00) || !C24750yX.areEqual(this.A01, fetchStickersByPackIdsResult.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A00);
        parcel.writeSerializable(this.A01);
    }
}
