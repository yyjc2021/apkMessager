package com.facebook.navigation.tabbar.state;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165597oP;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public abstract class TabTag implements Parcelable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public String A06;
    public String A07;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TabTag)) {
            return false;
        }
        TabTag tabTag = (TabTag) obj;
        if (tabTag.A05 != this.A05) {
            return false;
        }
        Object objA00 = AbstractC165597oP.A00(136);
        objA00.equals(objA00);
        return C24750yX.areEqual(tabTag.A07, this.A07) && tabTag.A00 == this.A00 && C24750yX.areEqual(tabTag.A06, this.A06) && tabTag.A02 == this.A02 && tabTag.A03 == this.A03 && tabTag.A01 == this.A01 && tabTag.A04 == this.A04;
    }

    public int hashCode() {
        return Long.toString(this.A05).hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
