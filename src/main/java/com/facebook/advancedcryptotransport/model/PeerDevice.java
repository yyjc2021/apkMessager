package com.facebook.advancedcryptotransport.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PeerDevice implements Parcelable {
    public static volatile Integer A0F;
    public static volatile Integer A0G;
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(87);
    public Double A00;
    public Double A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public Long A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Set A0D;
    public boolean A0E;

    public PeerDevice(Double d, Double d2, Integer num, Integer num2, Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, Set set, boolean z) {
        this.A02 = num;
        this.A07 = str;
        C2N6.A07(l, AbstractC22351AkC.A00(526));
        this.A04 = l;
        C2N6.A07(str2, "instanceId");
        this.A08 = str2;
        this.A09 = str3;
        this.A0E = z;
        C2N6.A07(l2, AbstractC22351AkC.A00(585));
        this.A05 = l2;
        this.A00 = d;
        this.A0A = str4;
        this.A01 = d2;
        this.A0B = str5;
        this.A0C = str6;
        this.A03 = num2;
        C2N6.A07(l3, AbstractC22351AkC.A00(704));
        this.A06 = l3;
        this.A0D = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Integer A00() {
        if (this.A0D.contains(AbstractC22351AkC.A00(515))) {
            return this.A02;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = C0RG.A00;
                }
            }
        }
        return A0F;
    }

    public Integer A01() {
        if (this.A0D.contains("platform")) {
            return this.A03;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = C0RG.A00;
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PeerDevice) {
                PeerDevice peerDevice = (PeerDevice) obj;
                if (A00() != peerDevice.A00() || !C24750yX.areEqual(this.A07, peerDevice.A07) || !C24750yX.areEqual(this.A04, peerDevice.A04) || !C24750yX.areEqual(this.A08, peerDevice.A08) || !C24750yX.areEqual(this.A09, peerDevice.A09) || this.A0E != peerDevice.A0E || !C24750yX.areEqual(this.A05, peerDevice.A05) || !C24750yX.areEqual(this.A00, peerDevice.A00) || !C24750yX.areEqual(this.A0A, peerDevice.A0A) || !C24750yX.areEqual(this.A01, peerDevice.A01) || !C24750yX.areEqual(this.A0B, peerDevice.A0B) || !C24750yX.areEqual(this.A0C, peerDevice.A0C) || A01() != peerDevice.A01() || !C24750yX.areEqual(this.A06, peerDevice.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A01, C2N6.A04(this.A0A, C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A04, C2N6.A04(this.A07, AbstractC165647oU.A09(A00()) + 31)))), this.A0E)))))));
        Integer numA01 = A01();
        return C2N6.A04(this.A06, (iA04 * 31) + (numA01 != null ? numA01.intValue() : -1));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A02);
        C18P.A10(parcel, this.A07);
        parcel.writeLong(this.A04.longValue());
        parcel.writeString(this.A08);
        C18P.A10(parcel, this.A09);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeLong(this.A05.longValue());
        AbstractC44815L6u.A10(parcel, this.A00);
        C18P.A10(parcel, this.A0A);
        AbstractC44815L6u.A10(parcel, this.A01);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A0y(parcel, this.A03);
        parcel.writeLong(this.A06.longValue());
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0D);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
