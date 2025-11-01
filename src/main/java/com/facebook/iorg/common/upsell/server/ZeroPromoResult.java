package com.facebook.iorg.common.upsell.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC50865Og0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ZeroPromoResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(10);
    public String A04 = null;
    public String A03 = null;

    @Deprecated
    public Page A01 = null;
    public UpsellPromo A00 = null;
    public ImmutableList A02 = ImmutableList.m410of();

    public final class Page implements Parcelable {
        public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(11);
        public String A03 = null;
        public String A01 = null;
        public String A04 = null;
        public String A02 = null;
        public String A00 = null;

        public Page() {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.A03);
            parcel.writeString(this.A01);
            parcel.writeString(this.A04);
            parcel.writeString(this.A02);
            parcel.writeString(this.A00);
        }
    }

    public ZeroPromoResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeTypedList(this.A02);
    }
}
