package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.EnumC142416lP;

/* loaded from: classes10.dex */
public final class FetchStickerPackIdsParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(14);
    public long A00;
    public EnumC142416lP A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchStickerPackIdsParams)) {
            return false;
        }
        FetchStickerPackIdsParams fetchStickerPackIdsParams = (FetchStickerPackIdsParams) obj;
        return this.A01 == fetchStickerPackIdsParams.A01 && this.A00 == fetchStickerPackIdsParams.A00 && this.A02 == fetchStickerPackIdsParams.A02;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, C18N.A06(this.A01)) + (this.A02 ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01.toString());
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
