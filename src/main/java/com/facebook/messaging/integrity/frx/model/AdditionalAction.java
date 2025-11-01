package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.ECJ;
import p000X.ELt;
import p000X.EnumC34141dR;
import p000X.FLF;
import p000X.GL8;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AdditionalAction implements Parcelable {
    public static volatile EnumC34141dR A0A;
    public static volatile FLF A0B;
    public static final Parcelable.Creator CREATOR = ELt.A00(56);
    public EnumC34141dR A00;
    public FLF A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;
    public boolean A08;
    public boolean A09;

    public AdditionalAction(GL8 gl8) {
        this.A01 = gl8.A01;
        this.A02 = gl8.A02;
        String str = gl8.A03;
        C2N6.A07(str, "completedTitle");
        this.A03 = str;
        this.A08 = gl8.A08;
        this.A09 = gl8.A09;
        this.A00 = gl8.A00;
        this.A04 = gl8.A04;
        String str2 = gl8.A05;
        ECF.A1Y(str2);
        this.A05 = str2;
        this.A06 = gl8.A06;
        this.A07 = Collections.unmodifiableSet(gl8.A07);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC34141dR A00() {
        if (this.A07.contains("m4MIGIconName")) {
            return this.A00;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = EnumC34141dR.A1v;
                }
            }
        }
        return A0A;
    }

    public FLF A01() {
        if (this.A07.contains("actionType")) {
            return this.A01;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = FLF.A0M;
                }
            }
        }
        return A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdditionalAction) {
                AdditionalAction additionalAction = (AdditionalAction) obj;
                if (A01() != additionalAction.A01() || !C24750yX.areEqual(this.A02, additionalAction.A02) || !C24750yX.areEqual(this.A03, additionalAction.A03) || this.A08 != additionalAction.A08 || this.A09 != additionalAction.A09 || A00() != additionalAction.A00() || !C24750yX.areEqual(this.A04, additionalAction.A04) || !C24750yX.areEqual(this.A05, additionalAction.A05) || !C24750yX.areEqual(this.A06, additionalAction.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, (C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, AbstractC165647oU.A08(A01()) + 31)), this.A08), this.A09) * 31) + ECJ.A01(A00()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
