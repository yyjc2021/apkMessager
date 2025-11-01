package com.facebook.xapp.messaging.threadview.model.botresponse;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class PSIQueryPlan extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(66);
    public Double A00;
    public Integer A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public Long A08;
    public Long A09;
    public String A0A;
    public List A0B;
    public List A0C;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PSIQueryPlan) {
                PSIQueryPlan pSIQueryPlan = (PSIQueryPlan) obj;
                if (!C24750yX.areEqual(this.A0B, pSIQueryPlan.A0B) || !C24750yX.areEqual(this.A0C, pSIQueryPlan.A0C) || !C24750yX.areEqual(this.A09, pSIQueryPlan.A09) || !C24750yX.areEqual(this.A08, pSIQueryPlan.A08) || !C24750yX.areEqual(this.A04, pSIQueryPlan.A04) || !C24750yX.areEqual(this.A05, pSIQueryPlan.A05) || !C24750yX.areEqual(this.A07, pSIQueryPlan.A07) || !C24750yX.areEqual(this.A00, pSIQueryPlan.A00) || !C24750yX.areEqual(this.A01, pSIQueryPlan.A01) || !C24750yX.areEqual(this.A02, pSIQueryPlan.A02) || !C24750yX.areEqual(this.A03, pSIQueryPlan.A03) || !C24750yX.areEqual(this.A06, pSIQueryPlan.A06) || !C24750yX.areEqual(this.A0A, pSIQueryPlan.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A0A, (((((((((((((((((((AnonymousClass002.A03(this.A0C, C18N.A06(this.A0B)) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A06)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A0B);
        parcel.writeStringList(this.A0C);
        C18P.A0z(parcel, this.A09);
        C18P.A0z(parcel, this.A08);
        C18P.A0y(parcel, this.A04);
        C18P.A0y(parcel, this.A05);
        C18P.A0y(parcel, this.A07);
        Double d = this.A00;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
        C18P.A0y(parcel, this.A01);
        C18P.A0y(parcel, this.A02);
        C18P.A0y(parcel, this.A03);
        C18P.A0y(parcel, this.A06);
        parcel.writeString(this.A0A);
    }
}
