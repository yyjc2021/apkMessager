package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC165647oU;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzhg extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(79);
    public int A00;
    public String A01;
    public String A02;
    public boolean A03;

    public final boolean equals(Object obj) {
        if (obj instanceof zzhg) {
            return ((zzhg) obj).A01.equals(this.A01);
        }
        return false;
    }

    public final int hashCode() {
        return this.A01.hashCode();
    }

    public final String toString() {
        String str = this.A02;
        String str2 = this.A01;
        int i = this.A00;
        boolean z = this.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Node{");
        sbA0k.append(str);
        sbA0k.append(", id=");
        sbA0k.append(str2);
        sbA0k.append(", hops=");
        sbA0k.append(i);
        sbA0k.append(", isNearby=");
        return AbstractC165647oU.A0c(sbA0k, z);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A01, 2);
        AbstractC48712Cu.A0A(parcel, this.A02, 3);
        AbstractC48712Cu.A06(parcel, 4, this.A00);
        AbstractC48712Cu.A08(parcel, 5, this.A03);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
