package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.ELt;
import p000X.FLV;

/* loaded from: classes7.dex */
public final class EvidencePage implements Parcelable {
    public static volatile FLV A0B;
    public static volatile Integer A0C;
    public static final Parcelable.Creator CREATOR = ELt.A00(60);
    public FLV A00;
    public User A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public Set A08;
    public boolean A09;
    public boolean A0A;

    public int A00() {
        Integer num;
        if (this.A08.contains("pageTitleResId")) {
            num = this.A04;
        } else {
            if (A0C == null) {
                synchronized (this) {
                    if (A0C == null) {
                        A0C = 2132026220;
                    }
                }
            }
            num = A0C;
        }
        return num.intValue();
    }

    public FLV A01() {
        if (this.A08.contains("evidenceType")) {
            return this.A00;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = FLV.A05;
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
            if (obj instanceof EvidencePage) {
                EvidencePage evidencePage = (EvidencePage) obj;
                if (!C24750yX.areEqual(this.A05, evidencePage.A05) || A01() != evidencePage.A01() || !C24750yX.areEqual(this.A06, evidencePage.A06) || !C24750yX.areEqual(this.A07, evidencePage.A07) || !C24750yX.areEqual(this.A02, evidencePage.A02) || this.A09 != evidencePage.A09 || this.A0A != evidencePage.A0A || A00() != evidencePage.A00() || !C24750yX.areEqual(this.A01, evidencePage.A01) || !C24750yX.areEqual(this.A03, evidencePage.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A01, (C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A04(this.A06, (C2N6.A03(this.A05) * 31) + AbstractC165647oU.A08(A01())))), this.A09), this.A0A) * 31) + A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A05);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ECK.A1O(parcel, c4ggA16, i);
            }
        }
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A0y(parcel, this.A04);
        C18P.A0w(parcel, this.A01, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            ECK.A1O(parcel, c4ggA0a, i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
