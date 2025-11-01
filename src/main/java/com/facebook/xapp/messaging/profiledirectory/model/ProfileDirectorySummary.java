package com.facebook.xapp.messaging.profiledirectory.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes8.dex */
public final class ProfileDirectorySummary extends C0JW implements Parcelable {
    public static final C36455HTq CREATOR = C36455HTq.A00(52);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProfileDirectorySummary) {
                ProfileDirectorySummary profileDirectorySummary = (ProfileDirectorySummary) obj;
                if (!C24750yX.areEqual(this.A03, profileDirectorySummary.A03) || !C24750yX.areEqual(this.A02, profileDirectorySummary.A02) || !C24750yX.areEqual(this.A01, profileDirectorySummary.A01) || !C24750yX.areEqual(this.A07, profileDirectorySummary.A07) || !C24750yX.areEqual(this.A06, profileDirectorySummary.A06) || !C24750yX.areEqual(this.A04, profileDirectorySummary.A04) || !C24750yX.areEqual(this.A00, profileDirectorySummary.A00) || !C24750yX.areEqual(this.A05, profileDirectorySummary.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A05, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeString(this.A07);
        parcel.writeString(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A00);
        parcel.writeString(this.A05);
    }
}
