package com.facebook.messaging.memories.share;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C0JW;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MemoryShareMetadata extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(18);
    public final long A00;
    public final long A01;
    public final Integer A02;
    public final Long A03;
    public final String A04;
    public final List A05;
    public final String A06;

    public MemoryShareMetadata(Integer num, Long l, String str, String str2, List list, long j, long j2) {
        C18O.A1N(str, 3, str2);
        C24750yX.A0G(list, 7);
        this.A03 = l;
        this.A01 = j;
        this.A04 = str;
        this.A00 = j2;
        this.A06 = str2;
        this.A02 = num;
        this.A05 = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18P.A0z(parcel, this.A03);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A04);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A06);
        C18P.A0y(parcel, this.A02);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A05);
        while (itA12.hasNext()) {
            parcel.writeParcelable((Parcelable) itA12.next(), i);
        }
    }
}
