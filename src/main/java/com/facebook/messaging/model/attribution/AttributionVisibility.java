package com.facebook.messaging.model.attribution;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AttributionVisibility implements Parcelable {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public static final AttributionVisibility A06 = new AttributionVisibility(false, false, false, false, false);
    public static final AttributionVisibility A05 = new AttributionVisibility(true, true, true, true, true);
    public static final Parcelable.Creator CREATOR = EDQ.A00(22);

    public AttributionVisibility(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A01 = z2;
        this.A02 = z3;
        this.A03 = z4;
        this.A04 = z5;
        this.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
