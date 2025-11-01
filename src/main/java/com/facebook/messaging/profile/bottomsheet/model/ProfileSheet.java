package com.facebook.messaging.profile.bottomsheet.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class ProfileSheet implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(22);
    public long A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProfileSheet) {
                ProfileSheet profileSheet = (ProfileSheet) obj;
                if (!C24750yX.areEqual(this.A02, profileSheet.A02) || !C24750yX.areEqual(this.A03, profileSheet.A03) || !C24750yX.areEqual(this.A04, profileSheet.A04) || !C24750yX.areEqual(this.A01, profileSheet.A01) || !C24750yX.areEqual(this.A05, profileSheet.A05) || !C24750yX.areEqual(this.A06, profileSheet.A06) || !C24750yX.areEqual(this.A07, profileSheet.A07) || !C24750yX.areEqual(this.A08, profileSheet.A08) || !C24750yX.areEqual(this.A09, profileSheet.A09) || !C24750yX.areEqual(this.A0A, profileSheet.A0A) || !C24750yX.areEqual(this.A0B, profileSheet.A0B) || !C24750yX.areEqual(this.A0C, profileSheet.A0C) || !C24750yX.areEqual(this.A0D, profileSheet.A0D) || this.A00 != profileSheet.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A03(this.A02))))))))))))), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProfileSheet{bio=");
        sbA0k.append(this.A02);
        sbA0k.append(", contextualProfilePhotoUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", coverPhotoUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", friendshipStatus=");
        sbA0k.append(this.A01);
        sbA0k.append(", name=");
        sbA0k.append(this.A05);
        sbA0k.append(", profilePhotoUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", section1Icon1=");
        sbA0k.append(this.A07);
        sbA0k.append(", section1Icon2=");
        sbA0k.append(this.A08);
        sbA0k.append(", section1Icon3=");
        sbA0k.append(this.A09);
        sbA0k.append(", section1SubText3=");
        sbA0k.append(this.A0A);
        sbA0k.append(", section1Text1=");
        sbA0k.append(this.A0B);
        sbA0k.append(", section1Text2=");
        sbA0k.append(this.A0C);
        sbA0k.append(", section1Text3=");
        sbA0k.append(this.A0D);
        sbA0k.append(", userId=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("}", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        C18P.A0y(parcel, this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeLong(this.A00);
    }
}
