package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class IGCrossPostEligibleContent extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(79);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public IGCrossPostEligibleContent(String str, String str2, String str3, String str4, String str5, String str6) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        this.A05 = str6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IGCrossPostEligibleContent) {
                IGCrossPostEligibleContent iGCrossPostEligibleContent = (IGCrossPostEligibleContent) obj;
                if (!C24750yX.areEqual(this.A00, iGCrossPostEligibleContent.A00) || !C24750yX.areEqual(this.A01, iGCrossPostEligibleContent.A01) || !C24750yX.areEqual(this.A02, iGCrossPostEligibleContent.A02) || !C24750yX.areEqual(this.A03, iGCrossPostEligibleContent.A03) || !C24750yX.areEqual(this.A04, iGCrossPostEligibleContent.A04) || !C24750yX.areEqual(this.A05, iGCrossPostEligibleContent.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A05);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
