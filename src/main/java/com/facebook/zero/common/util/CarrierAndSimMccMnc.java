package com.facebook.zero.common.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93744aC;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C18O;

/* loaded from: classes4.dex */
public final class CarrierAndSimMccMnc implements Parcelable {
    public static final CarrierAndSimMccMnc A02 = new CarrierAndSimMccMnc(null, null);
    public static final Parcelable.Creator CREATOR = new C186168pY(36);
    public final MccMncPair A00;
    public final MccMncPair A01;

    public CarrierAndSimMccMnc(String str) {
        MccMncPair mccMncPair;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(str.split(":"));
        if (immutableListCopyOf.size() != 4) {
            mccMncPair = null;
            this.A00 = null;
        } else {
            this.A00 = new MccMncPair((String) C18N.A0p(immutableListCopyOf), C18N.A0w(immutableListCopyOf, 1));
            mccMncPair = new MccMncPair(C18N.A0w(immutableListCopyOf, 2), C18N.A0w(immutableListCopyOf, 3));
        }
        this.A01 = mccMncPair;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NeverInline
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CarrierAndSimMccMnc)) {
            return false;
        }
        CarrierAndSimMccMnc carrierAndSimMccMnc = (CarrierAndSimMccMnc) obj;
        return Objects.equal(this.A00, carrierAndSimMccMnc.A00) && Objects.equal(this.A01, carrierAndSimMccMnc.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @NeverInline
    public String toString() {
        MccMncPair mccMncPair = this.A00;
        String str = mccMncPair.A00;
        String str2 = mccMncPair.A01;
        MccMncPair mccMncPair2 = this.A01;
        return AbstractC10760Rg.A15(str, ":", str2, ":", mccMncPair2.A00, ":", mccMncPair2.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }

    public final class MccMncPair implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186168pY(37);
        public final String A00;
        public final String A01;

        public MccMncPair(Parcel parcel) {
            this.A00 = parcel.readString();
            this.A01 = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof MccMncPair)) {
                return false;
            }
            MccMncPair mccMncPair = (MccMncPair) obj;
            return this.A00.equals(mccMncPair.A00) && this.A01.equals(mccMncPair.A01);
        }

        public int hashCode() {
            return AbstractC93744aC.A03(this.A00, this.A01);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.A00);
            parcel.writeString(this.A01);
        }

        public MccMncPair(String str, String str2) {
            this.A00 = str;
            this.A01 = str2;
        }
    }

    public CarrierAndSimMccMnc(Parcel parcel) {
        this.A00 = (MccMncPair) C18O.A07(parcel, MccMncPair.class);
        this.A01 = (MccMncPair) C18O.A07(parcel, MccMncPair.class);
    }

    public CarrierAndSimMccMnc(MccMncPair mccMncPair, MccMncPair mccMncPair2) {
        this.A00 = mccMncPair;
        this.A01 = mccMncPair2;
    }
}
