package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class UvmEntry extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(3);
    public int A00;
    public short A01;
    public short A02;

    public boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.A00 == uvmEntry.A00 && this.A01 == uvmEntry.A01 && this.A02 == uvmEntry.A02;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Integer.valueOf(this.A00), Short.valueOf(this.A01), Short.valueOf(this.A02));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        short s = this.A01;
        parcel.writeInt(262146);
        parcel.writeInt(s);
        short s2 = this.A02;
        parcel.writeInt(262147);
        parcel.writeInt(s2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
