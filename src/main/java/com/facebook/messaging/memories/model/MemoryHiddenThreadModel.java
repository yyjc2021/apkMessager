package com.facebook.messaging.memories.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2TI;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class MemoryHiddenThreadModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(10);
    public C2TI A00;
    public ImmutableList A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18P.A0z(parcel, this.A03);
        C18P.A0z(parcel, this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        C2TI c2ti = this.A00;
        if (c2ti == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, c2ti);
        }
        parcel.writeString(this.A05);
        parcel.writeSerializable(this.A01);
    }
}
