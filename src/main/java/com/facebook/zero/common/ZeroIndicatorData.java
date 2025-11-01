package com.facebook.zero.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.MoreObjects;
import java.util.Arrays;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ZeroIndicatorData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(89);
    public String A03 = null;
    public String A04 = null;
    public String A02 = null;
    public String A00 = null;
    public String A01 = null;

    public ZeroIndicatorData() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ZeroIndicatorData)) {
            return false;
        }
        ZeroIndicatorData zeroIndicatorData = (ZeroIndicatorData) obj;
        return this.A03.equals(zeroIndicatorData.A03) && this.A04.equals(zeroIndicatorData.A04) && this.A02.equals(zeroIndicatorData.A02) && this.A00.equals(zeroIndicatorData.A00) && this.A01.equals(zeroIndicatorData.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, this.A02, this.A00, this.A01});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("title", this.A04);
        stringHelper.add("content", this.A02);
        stringHelper.add("actionTitle", this.A00);
        stringHelper.add("actionUrl", this.A01);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
