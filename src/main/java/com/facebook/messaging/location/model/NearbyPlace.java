package com.facebook.messaging.location.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.ELt;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes7.dex */
public final class NearbyPlace implements Parcelable {
    public Double A00;
    public Double A01;
    public Double A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public static final Parcelable.Creator CREATOR = ELt.A00(78);
    public static final NearbyPlace A0D = new NearbyPlace(null, null, null, null, null, null, null, "nearby_place_title", null, false, false, true);
    public static final NearbyPlace A0E = new NearbyPlace(null, null, null, null, null, null, null, "recent_searche_title", null, false, false, true);

    public NearbyPlace() {
        this.A06 = null;
        this.A07 = null;
        this.A08 = null;
        this.A01 = null;
        this.A02 = null;
        this.A04 = null;
        this.A05 = null;
        this.A0A = false;
        this.A09 = false;
        this.A0B = false;
        this.A0C = false;
        this.A03 = null;
        this.A00 = null;
    }

    public NearbyPlace(Double d, Double d2, Double d3, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3) {
        this();
        this.A06 = str4;
        this.A07 = str5;
        this.A08 = str6;
        this.A01 = d2;
        this.A02 = d3;
        this.A04 = str2;
        this.A05 = str3;
        this.A03 = str;
        this.A0A = z2;
        this.A09 = z;
        this.A0B = false;
        this.A0C = z3;
        this.A00 = d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof NearbyPlace)) {
            return false;
        }
        NearbyPlace nearbyPlace = (NearbyPlace) obj;
        if (!C24750yX.areEqual(this.A06, nearbyPlace.A06) || !C24750yX.areEqual(this.A07, nearbyPlace.A07) || !C24750yX.areEqual(this.A08, nearbyPlace.A08) || !C24750yX.areEqual(this.A04, nearbyPlace.A04) || !C24750yX.areEqual(this.A05, nearbyPlace.A05) || !C24750yX.areEqual(this.A03, nearbyPlace.A03) || this.A0A != nearbyPlace.A0A || this.A09 != nearbyPlace.A09 || this.A0B != nearbyPlace.A0B || this.A0C != nearbyPlace.A0C) {
            return false;
        }
        Double d = this.A01;
        Double d2 = nearbyPlace.A01;
        if (d == null) {
            if (d2 != null) {
                return false;
            }
        } else if (d2 == null || d.doubleValue() != d2.doubleValue()) {
            return false;
        }
        Double d3 = this.A02;
        Double d4 = nearbyPlace.A02;
        if (d3 == null) {
            if (d4 != null) {
                return false;
            }
        } else if (d4 == null || d3.doubleValue() != d4.doubleValue()) {
            return false;
        }
        Double d5 = this.A00;
        Double d6 = nearbyPlace.A00;
        if (d5 == null) {
            if (d6 != null) {
                return false;
            }
        } else if (d6 == null || d5.doubleValue() != d6.doubleValue()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A06, this.A07, this.A08, this.A04, this.A05, this.A03, Boolean.valueOf(this.A0A), Boolean.valueOf(this.A09), Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A01, this.A02, this.A00});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        Double d = this.A01;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
        Double d2 = this.A02;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d2.doubleValue());
        }
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeString(this.A03);
        Double d3 = this.A00;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d3.doubleValue());
        }
    }
}
