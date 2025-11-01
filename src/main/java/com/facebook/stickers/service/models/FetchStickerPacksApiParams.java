package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class FetchStickerPacksApiParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(18);
    public int A00;
    public long A01;
    public FetchStickerPacksParams A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchStickerPacksApiParams)) {
            return false;
        }
        FetchStickerPacksApiParams fetchStickerPacksApiParams = (FetchStickerPacksApiParams) obj;
        return C24750yX.areEqual(this.A02, fetchStickerPacksApiParams.A02) && this.A00 == fetchStickerPacksApiParams.A00 && C24750yX.areEqual(this.A03, fetchStickerPacksApiParams.A03) && this.A01 == fetchStickerPacksApiParams.A01;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A02) + this.A00) * 31) + C18P.A06(this.A03)) * 31) + C18O.A00(this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A01);
    }
}
