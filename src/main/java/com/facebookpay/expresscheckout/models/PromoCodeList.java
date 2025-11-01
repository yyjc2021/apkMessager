package com.facebookpay.expresscheckout.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C48761NRv;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PromoCodeList implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(11);

    @SerializedName("promoCodeList")
    public List A00;

    public PromoCodeList() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        this.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A00);
    }
}
