package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.C18N;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class MontageBucketKey implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(47);
    public final long A00;

    public MontageBucketKey(long j) {
        this.A00 = j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && this.A00 == ((MontageBucketKey) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(C18N.A1a(this.A00));
    }

    public String toString() {
        return AbstractC10760Rg.A0W("MONTAGE:", this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
    }
}
