package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FetchStickerPacksByIdParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C51248OoS(19);
    public ImmutableList A00;

    public FetchStickerPacksByIdParams(Collection collection) {
        C24750yX.A0G(collection, 1);
        this.A00 = ImmutableList.copyOf(collection);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A00);
    }
}
