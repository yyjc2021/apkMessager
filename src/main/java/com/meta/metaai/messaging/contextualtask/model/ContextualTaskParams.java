package com.meta.metaai.messaging.contextualtask.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22359AkK;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.InterfaceC44394Kvx;

/* loaded from: classes8.dex */
public final class ContextualTaskParams implements Parcelable, InterfaceC44394Kvx {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(68);
    public int A00;
    public long A01;
    public long A02;
    public Task A03;
    public Integer A04;
    public String A05;
    public List A06;
    public boolean A07;

    @Override // p000X.InterfaceC44394Kvx
    public Integer Azy() {
        return this.A04;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeLong(this.A01);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A06);
        while (itA12.hasNext()) {
            ((Message) itA12.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A05);
    }
}
