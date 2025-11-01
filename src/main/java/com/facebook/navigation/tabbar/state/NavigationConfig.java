package com.facebook.navigation.tabbar.state;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.L8J;

/* loaded from: classes7.dex */
public final class NavigationConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(20);
    public int A00;
    public ImmutableList A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NavigationConfig)) {
            return false;
        }
        NavigationConfig navigationConfig = (NavigationConfig) obj;
        return Objects.equal(this.A01, navigationConfig.A01) && this.A00 == navigationConfig.A00;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, Integer.valueOf(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A01);
        parcel.writeInt(this.A00);
    }
}
