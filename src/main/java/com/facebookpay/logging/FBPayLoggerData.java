package com.facebookpay.logging;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC104534v3;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48761NRv;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FBPayLoggerData implements Parcelable {
    public static volatile String A09;
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(20);
    public String A01;
    public String A02;
    public String A06;
    public String A07;
    public Set A08;
    public String A00 = null;
    public String A03 = null;
    public String A04 = null;
    public String A05 = null;

    public FBPayLoggerData(String str, String str2, String str3, String str4, Set set) {
        this.A01 = str;
        this.A02 = str2;
        this.A06 = str3;
        this.A07 = str4;
        this.A08 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A00() {
        if (this.A08.contains("sessionId")) {
            return this.A06;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = AbstractC104534v3.A01();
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
            if (obj instanceof FBPayLoggerData) {
                FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) obj;
                if (!C24750yX.areEqual(this.A00, fBPayLoggerData.A00) || !C24750yX.areEqual(this.A01, fBPayLoggerData.A01) || !C24750yX.areEqual(this.A02, fBPayLoggerData.A02) || !C24750yX.areEqual(this.A03, fBPayLoggerData.A03) || !C24750yX.areEqual(this.A04, fBPayLoggerData.A04) || !C24750yX.areEqual(this.A05, fBPayLoggerData.A05) || !C24750yX.areEqual(A00(), fBPayLoggerData.A00()) || !C24750yX.areEqual(this.A07, fBPayLoggerData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(A00(), C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
