package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ELt;
import p000X.EnumC32448FKq;
import p000X.FLV;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FRXEvidencePrompt implements Parcelable {
    public static volatile FLV A05;
    public static final Parcelable.Creator CREATOR = ELt.A00(62);
    public FLV A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public Set A04;

    public FRXEvidencePrompt(FLV flv, ImmutableList immutableList, String str, String str2, Set set) {
        this.A00 = flv;
        C2N6.A07(immutableList, AbstractC93724aA.A00(1566));
        this.A01 = immutableList;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public FLV A00() {
        if (this.A04.contains("fRXEvidenceType")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = FLV.A05;
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FRXEvidencePrompt) {
                FRXEvidencePrompt fRXEvidencePrompt = (FRXEvidencePrompt) obj;
                if (A00() != fRXEvidencePrompt.A00() || !C24750yX.areEqual(this.A01, fRXEvidencePrompt.A01) || !C24750yX.areEqual(this.A02, fRXEvidencePrompt.A02) || !C24750yX.areEqual(this.A03, fRXEvidencePrompt.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, AbstractC165647oU.A08(A00()) + 31)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            AbstractC93734aB.A1J(parcel, (EnumC32448FKq) c4ggA0a.next());
        }
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
