package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C34099G5e;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockPage implements Parcelable {
    public static volatile Integer A0A;
    public static final Parcelable.Creator CREATOR = ELt.A00(58);
    public User A00;
    public Integer A01;
    public String A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public BlockPage(C34099G5e c34099G5e) {
        this.A02 = c34099G5e.A02;
        this.A05 = c34099G5e.A05;
        this.A06 = c34099G5e.A06;
        this.A07 = c34099G5e.A07;
        this.A08 = c34099G5e.A08;
        this.A09 = c34099G5e.A09;
        User user = c34099G5e.A00;
        C2N6.A07(user, "otherUser");
        this.A00 = user;
        this.A01 = c34099G5e.A01;
        String str = c34099G5e.A03;
        C2N6.A07(str, "userName");
        this.A03 = str;
        this.A04 = Collections.unmodifiableSet(c34099G5e.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00() {
        Integer num;
        if (this.A04.contains("pageTitleResId")) {
            num = this.A01;
        } else {
            if (A0A == null) {
                synchronized (this) {
                    if (A0A == null) {
                        A0A = 2132019286;
                    }
                }
            }
            num = A0A;
        }
        return num.intValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BlockPage) {
                BlockPage blockPage = (BlockPage) obj;
                if (!C24750yX.areEqual(this.A02, blockPage.A02) || this.A05 != blockPage.A05 || this.A06 != blockPage.A06 || this.A07 != blockPage.A07 || this.A08 != blockPage.A08 || this.A09 != blockPage.A09 || !C24750yX.areEqual(this.A00, blockPage.A00) || A00() != blockPage.A00() || !C24750yX.areEqual(this.A03, blockPage.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A02), this.A05), this.A06), this.A07), this.A08), this.A09)) * 31) + A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeParcelable(this.A00, i);
        C18P.A0y(parcel, this.A01);
        parcel.writeString(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
