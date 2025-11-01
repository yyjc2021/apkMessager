package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ELt;
import p000X.EnumC32448FKq;

/* loaded from: classes7.dex */
public final class EvidenceSearchPage implements Parcelable {
    public static volatile Integer A05;
    public static final Parcelable.Creator CREATOR = ELt.A00(61);
    public ImmutableList A00;
    public Integer A01;
    public String A02;
    public String A03;
    public Set A04;

    public int A00() {
        Integer num;
        if (this.A04.contains("pageTitleResId")) {
            num = this.A01;
        } else {
            if (A05 == null) {
                synchronized (this) {
                    if (A05 == null) {
                        A05 = 2132026213;
                    }
                }
            }
            num = A05;
        }
        return num.intValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EvidenceSearchPage) {
                EvidenceSearchPage evidenceSearchPage = (EvidenceSearchPage) obj;
                if (!C24750yX.areEqual(this.A02, evidenceSearchPage.A02) || A00() != evidenceSearchPage.A00() || !C24750yX.areEqual(this.A00, evidenceSearchPage.A00) || !C24750yX.areEqual(this.A03, evidenceSearchPage.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A00, (C2N6.A03(this.A02) * 31) + A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A0y(parcel, this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            AbstractC93734aB.A1J(parcel, (EnumC32448FKq) c4ggA0a.next());
        }
        C18P.A10(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
