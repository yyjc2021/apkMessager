package com.facebook.advancedcryptotransport.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48760NRu;

/* loaded from: classes6.dex */
public final class SecurityAlert implements Parcelable {
    public static volatile Integer A08;
    public static volatile Integer A09;
    public static volatile Integer A0A;
    public static final Parcelable.Creator CREATOR = new C48760NRu(88);
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public Set A07;

    public Integer A00() {
        if (this.A07.contains("deviceChangeType")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = C0RG.A00;
                }
            }
        }
        return A08;
    }

    public Integer A01() {
        if (this.A07.contains("deviceEndpointType")) {
            return this.A01;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = C0RG.A00;
                }
            }
        }
        return A09;
    }

    public Integer A02() {
        if (this.A07.contains("platform")) {
            return this.A03;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = C0RG.A00;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SecurityAlert) {
                SecurityAlert securityAlert = (SecurityAlert) obj;
                if (!C24750yX.areEqual(this.A04, securityAlert.A04) || A00() != securityAlert.A00() || A01() != securityAlert.A01() || !C24750yX.areEqual(this.A02, securityAlert.A02) || !C24750yX.areEqual(this.A05, securityAlert.A05) || !C24750yX.areEqual(this.A06, securityAlert.A06) || A02() != securityAlert.A02()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A02, (((C2N6.A03(this.A04) * 31) + AbstractC165647oU.A09(A00())) * 31) + AbstractC165647oU.A09(A01()))));
        Integer numA02 = A02();
        return (iA04 * 31) + (numA02 != null ? numA02.intValue() : -1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A04.longValue());
        C18P.A0y(parcel, this.A00);
        C18P.A0y(parcel, this.A01);
        parcel.writeInt(this.A02.intValue());
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A0y(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
