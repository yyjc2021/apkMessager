package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.EnumC142416lP;
import p000X.EnumC28211Dd;

/* loaded from: classes9.dex */
public final class FetchStickerPacksAndStickersParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(16);
    public EnumC28211Dd A00;
    public EnumC142416lP A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchStickerPacksAndStickersParams)) {
            return false;
        }
        FetchStickerPacksAndStickersParams fetchStickerPacksAndStickersParams = (FetchStickerPacksAndStickersParams) obj;
        return this.A01 == fetchStickerPacksAndStickersParams.A01 && this.A00 == fetchStickerPacksAndStickersParams.A00;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01.toString());
        parcel.writeString(this.A00.toString());
    }
}
