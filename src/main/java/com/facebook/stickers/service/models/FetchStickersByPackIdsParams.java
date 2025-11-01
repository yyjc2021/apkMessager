package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class FetchStickersByPackIdsParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(28);
    public ImmutableList A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof FetchStickersByPackIdsParams) {
            return C24750yX.areEqual(this.A00, ((FetchStickersByPackIdsParams) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A00);
    }
}
