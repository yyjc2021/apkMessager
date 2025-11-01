package com.facebook.fbavatar;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes9.dex */
public final class CdsEditorParams implements Parcelable {
    public static volatile String A09;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(80);
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;
    public boolean A08;

    public String A00() {
        if (this.A07.contains("postSaveShareOption")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = "unspecified";
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CdsEditorParams) {
                CdsEditorParams cdsEditorParams = (CdsEditorParams) obj;
                if (!C24750yX.areEqual(this.A01, cdsEditorParams.A01) || !C24750yX.areEqual(this.A02, cdsEditorParams.A02) || this.A08 != cdsEditorParams.A08 || !C24750yX.areEqual(A00(), cdsEditorParams.A00()) || !C24750yX.areEqual(this.A04, cdsEditorParams.A04) || !C24750yX.areEqual(this.A05, cdsEditorParams.A05) || this.A00 != cdsEditorParams.A00 || !C24750yX.areEqual(this.A06, cdsEditorParams.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(A00(), C2N6.A02(C2N6.A04(this.A02, C2N6.A03(this.A01)), this.A08)))) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
