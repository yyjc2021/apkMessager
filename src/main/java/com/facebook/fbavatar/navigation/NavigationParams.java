package com.facebook.fbavatar.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC44810L6p;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48182MvS;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NavigationParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(82);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public NavigationParams(C48182MvS c48182MvS) {
        String str = c48182MvS.A00;
        C2N6.A07(str, "initialCategoryId");
        this.A00 = str;
        this.A05 = c48182MvS.A05;
        String str2 = c48182MvS.A01;
        C2N6.A07(str2, "onLaunchNavigateTo");
        this.A01 = str2;
        String str3 = c48182MvS.A02;
        C2N6.A07(str3, "onLaunchNavigationData");
        this.A02 = str3;
        String str4 = c48182MvS.A03;
        C2N6.A07(str4, "postSaveShareOption");
        this.A03 = str4;
        this.A04 = c48182MvS.A04;
        this.A06 = c48182MvS.A06;
        this.A07 = c48182MvS.A07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NavigationParams) {
                NavigationParams navigationParams = (NavigationParams) obj;
                if (!C24750yX.areEqual(this.A00, navigationParams.A00) || this.A05 != navigationParams.A05 || !C24750yX.areEqual(this.A01, navigationParams.A01) || !C24750yX.areEqual(this.A02, navigationParams.A02) || !C24750yX.areEqual(this.A03, navigationParams.A03) || !C24750yX.areEqual(this.A04, navigationParams.A04) || this.A06 != navigationParams.A06 || this.A07 != navigationParams.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A05))))), this.A06), this.A07);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        ECK.A1N(parcel, this.A04);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
    }
}
