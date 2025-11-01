package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18P;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzn extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(82);
    public byte A00;
    public byte A01;
    public byte A02;
    public byte A03;
    public int A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            zzn zznVar = (zzn) obj;
            if (this.A04 != zznVar.A04 || this.A00 != zznVar.A00 || this.A01 != zznVar.A01 || this.A02 != zznVar.A02 || this.A03 != zznVar.A03 || !this.A05.equals(zznVar.A05)) {
                return false;
            }
            String str = this.A06;
            String str2 = zznVar.A06;
            if (str != null) {
                if (!str.equals(str2)) {
                    return false;
                }
            } else if (str2 != null) {
                return false;
            }
            if (!this.A07.equals(zznVar.A07) || !this.A08.equals(zznVar.A08) || !this.A09.equals(zznVar.A09)) {
                return false;
            }
            String str3 = this.A0A;
            String str4 = zznVar.A0A;
            if (str3 != null) {
                if (!str3.equals(str4)) {
                    return false;
                }
            } else if (str4 != null) {
                return false;
            }
            String str5 = this.A0B;
            String str6 = zznVar.A0B;
            if (str5 != null) {
                return str5.equals(str6);
            }
            if (str6 != null) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iA04 = (((((((((AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A07, (((((this.A04 + 31) * 31) + this.A05.hashCode()) * 31) + C18P.A06(this.A06)) * 31))) + C18P.A06(this.A0A)) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31;
        String str = this.A0B;
        return iA04 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        int i = this.A04;
        String str = this.A05;
        String str2 = this.A06;
        byte b = this.A00;
        byte b2 = this.A01;
        byte b3 = this.A02;
        byte b4 = this.A03;
        String str3 = this.A0B;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AncsNotificationParcelable{, id=");
        sbA0k.append(i);
        sbA0k.append(", appId='");
        sbA0k.append(str);
        sbA0k.append("', dateTime='");
        sbA0k.append(str2);
        sbA0k.append("', eventId=");
        sbA0k.append((int) b);
        sbA0k.append(", eventFlags=");
        sbA0k.append((int) b2);
        sbA0k.append(C18M.A00(642));
        sbA0k.append((int) b3);
        sbA0k.append(", categoryCount=");
        sbA0k.append((int) b4);
        sbA0k.append(", packageName='");
        sbA0k.append(str3);
        return AnonymousClass001.A0e("'}", sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 2, this.A04);
        String str = this.A05;
        AbstractC48712Cu.A0A(parcel, str, 3);
        AbstractC48712Cu.A0A(parcel, this.A06, 4);
        AbstractC48712Cu.A0A(parcel, this.A07, 5);
        AbstractC48712Cu.A0A(parcel, this.A08, 6);
        AbstractC48712Cu.A0A(parcel, this.A09, 7);
        String str2 = this.A0A;
        if (str2 == null) {
            str2 = str;
        }
        AbstractC48712Cu.A0A(parcel, str2, 8);
        byte b = this.A00;
        parcel.writeInt(262153);
        parcel.writeInt(b);
        byte b2 = this.A01;
        parcel.writeInt(262154);
        parcel.writeInt(b2);
        byte b3 = this.A02;
        parcel.writeInt(262155);
        parcel.writeInt(b3);
        byte b4 = this.A03;
        parcel.writeInt(262156);
        parcel.writeInt(b4);
        AbstractC48712Cu.A0A(parcel, this.A0B, 13);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
