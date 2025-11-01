package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.bottomtray.model.BottomTrayInspirationActionReason;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C53924Qiz;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.EnumC52254Piz;
import p000X.EnumC52257PjC;
import p000X.EnumC52258PjD;
import p000X.Pg7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class InspirationBottomTrayState implements Parcelable {
    public static volatile EnumC52254Piz A0B;
    public static volatile EnumC52257PjC A0C;
    public static volatile Pg7 A0D;
    public static volatile Pg7 A0E;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(61);
    public int A00;
    public EnumC52254Piz A01;
    public EnumC52257PjC A02;
    public BottomTrayInspirationActionReason A03;
    public EnumC52258PjD A04;
    public Pg7 A05;
    public Pg7 A06;
    public Pg7 A07;
    public String A08;
    public String A09;
    public Set A0A;

    public InspirationBottomTrayState(C53924Qiz c53924Qiz) {
        this.A00 = c53924Qiz.A00;
        this.A05 = c53924Qiz.A05;
        this.A01 = c53924Qiz.A01;
        this.A08 = c53924Qiz.A08;
        this.A06 = c53924Qiz.A06;
        this.A07 = c53924Qiz.A07;
        String str = c53924Qiz.A09;
        C2N6.A07(str, "trayCategoryName");
        this.A09 = str;
        this.A02 = c53924Qiz.A02;
        this.A03 = c53924Qiz.A03;
        this.A04 = c53924Qiz.A04;
        this.A0A = Collections.unmodifiableSet(c53924Qiz.A0A);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52254Piz A00() {
        if (this.A0A.contains("effectSurface")) {
            return this.A01;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = EnumC52254Piz.UNSPECIFIED;
                }
            }
        }
        return A0B;
    }

    public EnumC52257PjC A01() {
        if (this.A0A.contains("trayCloseReason")) {
            return this.A02;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = EnumC52257PjC.A0S;
                }
            }
        }
        return A0C;
    }

    public Pg7 A02() {
        if (this.A0A.contains("openTrayType")) {
            return this.A06;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = Pg7.A0H;
                }
            }
        }
        return A0D;
    }

    public Pg7 A03() {
        if (this.A0A.contains("transitioningTrayType")) {
            return this.A07;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = Pg7.A0H;
                }
            }
        }
        return A0E;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationBottomTrayState) {
                InspirationBottomTrayState inspirationBottomTrayState = (InspirationBottomTrayState) obj;
                if (this.A00 != inspirationBottomTrayState.A00 || this.A05 != inspirationBottomTrayState.A05 || A00() != inspirationBottomTrayState.A00() || !C24750yX.areEqual(this.A08, inspirationBottomTrayState.A08) || A02() != inspirationBottomTrayState.A02() || A03() != inspirationBottomTrayState.A03() || !C24750yX.areEqual(this.A09, inspirationBottomTrayState.A09) || A01() != inspirationBottomTrayState.A01() || !C24750yX.areEqual(this.A03, inspirationBottomTrayState.A03) || this.A04 != inspirationBottomTrayState.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, (C2N6.A04(this.A09, (((C2N6.A04(this.A08, ((((this.A00 + 31) * 31) + AbstractC165647oU.A08(this.A05)) * 31) + AbstractC165647oU.A08(A00())) * 31) + AbstractC165647oU.A08(A02())) * 31) + AbstractC165647oU.A08(A03())) * 31) + AbstractC165647oU.A08(A01()));
        return (iA04 * 31) + ECJ.A01(this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A0x(parcel, this.A05);
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A08);
        C18P.A0x(parcel, this.A06);
        C18P.A0x(parcel, this.A07);
        parcel.writeString(this.A09);
        C18P.A0x(parcel, this.A02);
        BottomTrayInspirationActionReason bottomTrayInspirationActionReason = this.A03;
        if (bottomTrayInspirationActionReason == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bottomTrayInspirationActionReason.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0A);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
