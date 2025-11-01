package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC50862Ofx;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class FetchStickersResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(93);
    public final ImmutableList A00;

    public FetchStickersResult(Parcel parcel) {
        ArrayList arrayListA0p = C18O.A0p(parcel, Sticker.class);
        C24750yX.A0K(arrayListA0p, AbstractC50862Ofx.A00(257));
        this.A00 = ImmutableList.copyOf((Collection) arrayListA0p);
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

    public FetchStickersResult(List list) {
        ImmutableList immutableListM410of;
        if (list != null) {
            immutableListM410of = ImmutableList.copyOf((Collection) list);
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        this.A00 = immutableListM410of;
    }
}
