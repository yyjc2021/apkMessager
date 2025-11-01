package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC44809L6o;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class FetchStickersParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(92);
    public boolean A00;
    public final ImmutableList A01;
    public final Integer A02;

    public FetchStickersParams(Parcel parcel) {
        Integer num;
        ArrayList arrayListA0p = C18O.A0p(parcel, String.class);
        C24750yX.A0K(arrayListA0p, AbstractC44809L6o.A00(3));
        this.A01 = ImmutableList.copyOf((Collection) arrayListA0p);
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        if (string.equals(AbstractC50862Ofx.A00(59))) {
            num = C0RG.A00;
        } else {
            if (!string.equals("DO_NOT_UPDATE_IF_CACHED")) {
                throw AnonymousClass001.A0L(string);
            }
            num = C0RG.A01;
        }
        this.A02 = num;
        this.A00 = AbstractC93754aD.A1V(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A01);
        parcel.writeString(1 - this.A02.intValue() != 0 ? AbstractC50862Ofx.A00(59) : "DO_NOT_UPDATE_IF_CACHED");
        parcel.writeByte(this.A00 ? (byte) 1 : (byte) 0);
    }

    public FetchStickersParams(Integer num, Collection collection) {
        C24750yX.A0G(collection, 1);
        C24750yX.A0G(num, 2);
        this.A01 = ImmutableList.copyOf(collection);
        this.A02 = num;
    }
}
