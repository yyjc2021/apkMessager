package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class FetchStickerTagsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(25);
    public ImmutableList A00;
    public String A01;

    public FetchStickerTagsResult(String str, List list) {
        C18P.A1I(list, str);
        this.A00 = ImmutableList.copyOf((Collection) list);
        this.A01 = str;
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
        parcel.writeString(this.A01);
    }
}
